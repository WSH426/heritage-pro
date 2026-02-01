package org.aysf.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.extern.slf4j.Slf4j;
import org.aysf.entity.UserEntity;
import org.aysf.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import org.aysf.util.JwtUtil;

import java.util.List;
import java.util.Map;

/**
 * 用户控制器（响应式版本）
 */
@Slf4j
@RestController
@RequestMapping("/api/users")
@Tag(name = "用户管理", description = "用户相关接口")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    // 注入 WebClient.Builder（由 Spring Boot 自动配置）
    private final WebClient.Builder webClientBuilder;

    public UserController(WebClient.Builder webClientBuilder) {
        this.webClientBuilder = webClientBuilder;
    }

    /**
     * 用户注册接口（响应式非阻塞）
     */
    @Operation(summary = "用户注册", description = "新用户注册接口")
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserEntity user) {
        try {
            log.info("开始用户注册: {}", user.getUsername());

            if (userService.register(user)) {
                // 异步调用 account-service（非阻塞）
                callAccountServiceAsync(user.getUserId());

                return ResponseEntity.ok(Map.of(
                        "code", 200,
                        "message", "注册成功",
                        "data", Map.of("userId", user.getUserId())
                ));
            }

            return ResponseEntity.badRequest().body(Map.of(
                    "code", 400,
                    "message", "注册失败，用户名或手机号可能已存在"
            ));

        } catch (Exception e) {
            log.error("用户注册异常: ", e);
            return ResponseEntity.status(500).body(Map.of(
                    "code", 500,
                    "message", "系统异常: " + e.getMessage()
            ));
        }
    }

    /**
     * 异步调用 account-service 创建账户（不阻塞主线程）
     */
    private void callAccountServiceAsync(String userId) {
        try {
            log.info("尝试异步创建账户: userId={}", userId);

            webClientBuilder.build()
                    .post()
                    .uri("lb://account-service/account/register") // lb:// 启用 Spring Cloud LoadBalancer
                    .bodyValue(Map.of("userId", userId))
                    .retrieve()
                    .toBodilessEntity()
                    .subscribe(
                            success -> log.info("账户创建成功: userId={}", userId),
                            error -> log.warn("账户创建失败: userId={}, error={}", userId, error.getMessage())
                    );

        } catch (Exception e) {
            log.error("异步调用 account-service 异常: userId={}", userId, e);
        }
    }

    // ========== 以下为其他接口（保持不变） ==========

    @Operation(summary = "用户登录", description = "用户登录接口")
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, Object> map) {
        if (!map.containsKey("username") || !map.containsKey("password")) {
            return ResponseEntity.badRequest().body(Map.of(
                    "code", 400,
                    "message", "缺少用户名或密码参数"
            ));
        }

        try {
            String username = map.getOrDefault("username", "").toString().trim();
            String password = map.getOrDefault("password", "").toString();

            UserEntity user = userService.login(username, password);

            if (user == null) {
                return ResponseEntity.status(401).body(Map.of(
                        "code", 401,
                        "message", "用户名或密码错误"
                ));
            }

            String token = jwtUtil.generateToken(user.getUserId());
            String roleName;
            switch (user.getRoleType()) {
                case 0:
                    roleName = "heir";
                    break;
                case 2:
                    roleName = "admin";
                    break;
                case 1:
                default:
                    roleName = "user";
            }

            return ResponseEntity.ok(Map.of(
                    "code", 200,
                    "message", "登录成功",
                    "data", Map.of(
                            "token", token,
                            "userId", user.getUserId(),
                            "username", user.getUsername(),
                            "roleType", user.getRoleType(),
                            "roles", List.of(roleName)
                    )
            ));
        } catch (Exception e) {
            log.error("登录失败: {}", e.getMessage(), e);
            return ResponseEntity.status(500).body(Map.of(
                    "code", 500,
                    "message", "服务器错误，请稍后重试"
            ));
        }
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<UserEntity> getUser(@PathVariable @Min(1) Long id) {
        UserEntity user = userService.getUserById(id);
        return user != null ? ResponseEntity.ok(user) : ResponseEntity.notFound().build();
    }

    @GetMapping("/userId/{userId}")
    public ResponseEntity<?> getUser(@PathVariable String userId) {
        UserEntity user = userService.getUserByUserId(userId);
        return user != null ? ResponseEntity.ok(user) : ResponseEntity.notFound().build();
    }

    @Operation(summary = "更新用户基本信息", description = "根据用户ID更新用户信息，密码不会被修改")
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateUser(
            @PathVariable Long id,
            @RequestBody UserEntity user) {

        if (user == null) {
            return ResponseEntity.badRequest().body(Map.of("code", 400, "message", "用户信息不能为空"));
        }

        user.setId(id);
        user.setPassword(null);

        if (userService.updateUser(user)) {
            return ResponseEntity.ok(Map.of("code", 200, "message", "更新成功"));
        } else {
            return ResponseEntity.badRequest().body(Map.of("code", 400, "message", "更新失败，用户可能不存在"));
        }
    }

    @Operation(summary = "修改用户密码", description = "需提供正确的旧密码")
    @PutMapping("/{id}/password")
    public ResponseEntity<?> updatePassword(
            @PathVariable Long id,
            @RequestParam String oldPassword,
            @RequestParam String newPassword) {

        if (oldPassword == null || oldPassword.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("旧密码不能为空");
        }
        if (newPassword == null || newPassword.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("新密码不能为空");
        }
        if (newPassword.length() < 6) {
            return ResponseEntity.badRequest().body("新密码长度至少6位");
        }

        boolean success = userService.updatePassword(id, oldPassword, newPassword);
        if (success) {
            return ResponseEntity.ok(Map.of("message", "密码修改成功"));
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("旧密码错误或用户不存在");
        }
    }

    @Operation(summary = "更新用户角色类型", description = "0: 传承人, 1: 普通用户, 2: 管理员")
    @PutMapping("/{id}/role-type")
    public ResponseEntity<?> updateRoleType(
            @PathVariable Long id,
            @RequestParam @Schema(description = "角色类型: 0-传承人, 1-普通用户, 2-管理员") Integer roleType) {

        if (roleType == null || roleType < 0 || roleType > 2) {
            return ResponseEntity.badRequest()
                    .body("角色类型无效，请传入 0（传承人）、1（普通用户）或 2（管理员）");
        }

        boolean success = userService.updateRoleType(id, roleType);
        if (success) {
            return ResponseEntity.ok(Map.of("message", "用户角色更新成功"));
        } else {
            return ResponseEntity.badRequest().body("更新失败，用户可能不存在");
        }
    }

    @Operation(summary = "删除用户", description = "根据用户ID逻辑删除")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        if (id == null || id <= 0) {
            return ResponseEntity.badRequest().body("用户ID无效");
        }

        boolean success = userService.deleteUser(id);
        if (success) {
            return ResponseEntity.ok(Map.of("message", "用户删除成功"));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("用户不存在或已删除");
        }
    }

    @Operation(summary = "获取用户总数", description = "返回系统中所有用户的数量")
    @GetMapping("/count")
    public ResponseEntity<Map<String, Long>> getUserCount() {
        long count = userService.getUserCount();
        return ResponseEntity.ok(Map.of("userCount", count));
    }

    @Operation(summary = "根据 userId 更新用户", description = "使用业务唯一标识 userId 更新用户信息，不更新密码")
    @PutMapping("/userId/{userId}")
    public ResponseEntity<?> updateUserByUserId(
            @PathVariable @NotBlank String userId,
            @RequestBody UserEntity user) {

        if (user == null) {
            return ResponseEntity.badRequest().body("用户信息不能为空");
        }

        user.setUserId(userId);
        user.setPassword(null);

        boolean success = userService.updateUserByUserId(user);
        if (success) {
            return ResponseEntity.ok(Map.of("message", "更新成功"));
        } else {
            return ResponseEntity.badRequest().body("更新失败，用户可能不存在");
        }
    }

    @Operation(summary = "分页获取用户列表（支持搜索）", description = "管理员查看用户列表，支持按用户名、手机号、角色类型搜索")
    @GetMapping("/list")
    public ResponseEntity<?> listUsers(
            @RequestParam(defaultValue = "1") @Min(1) Integer page,
            @RequestParam(defaultValue = "10") @Min(1) Integer size,
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) Integer roleType) {

        try {
            Map<String, Object> result = userService.listUsersWithPagination(page, size, username, phone, roleType);
            return ResponseEntity.ok(Map.of(
                    "code", 200,
                    "message", "success",
                    "data", result
            ));
        } catch (Exception e) {
            log.error("查询用户列表失败", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "code", 500,
                    "message", "查询失败: " + e.getMessage()
            ));
        }
    }

}