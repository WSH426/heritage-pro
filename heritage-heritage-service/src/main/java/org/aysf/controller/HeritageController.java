package org.aysf.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.aysf.entity.HeritageEntity;
import org.aysf.service.HeritageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/heritages")
@Tag(name = "非遗项目管理", description = "非遗项目相关接口")
public class HeritageController {

    @Autowired
    private HeritageService heritageService;

    /**
     * 创建非遗项目
     */
    @Operation(summary = "创建非遗项目")
    @PostMapping
    public ResponseEntity<?> createHeritage(@Valid @RequestBody HeritageEntity heritage) {
        try {
            boolean success = heritageService.createHeritage(heritage);
            if (success) {
                return ResponseEntity.ok(Map.of("code", 200, "message", "非遗项目创建成功"));
            } else {
                return ResponseEntity.badRequest().body(Map.of("code", 400, "message", "创建失败"));
            }
        } catch (Exception e) {
            log.error("创建非遗项目异常: ", e);
            return ResponseEntity.status(500).body(Map.of("code", 500, "message", "系统异常"));
        }
    }

    /**
     * 根据 ID 获取非遗项目
     */
    @Operation(summary = "根据ID获取非遗项目")
    @GetMapping("/{id}")
    public ResponseEntity<?> getHeritageById(@PathVariable Long id) {
        HeritageEntity heritage = heritageService.getHeritageById(id);
        if (heritage != null && heritage.getIsDelete() == 0) {
            return ResponseEntity.ok(Map.of("code", 200, "data", heritage));
        } else {
            return ResponseEntity.status(404).body(Map.of("code", 404, "message", "非遗项目不存在或已删除"));
        }
    }

    /**
     * 分页/条件查询非遗项目列表
     */
    @Operation(summary = "查询非遗项目列表（支持条件筛选）")
    @GetMapping
    public ResponseEntity<?> listHeritages(
            @RequestParam(required = false) String heritageType,
            @RequestParam(required = false) String province,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {

        List<HeritageEntity> list = heritageService.listHeritages(heritageType, province, pageNum, pageSize);
        long total = heritageService.countHeritages(heritageType, province);

        return ResponseEntity.ok(Map.of(
                "code", 200,
                "data", Map.of(
                        "list", list,
                        "total", total,
                        "pageNum", pageNum,
                        "pageSize", pageSize
                )
        ));
    }

    /**
     * 更新非遗项目信息
     */
    @Operation(summary = "更新非遗项目信息")
    @PutMapping("/{id}")
    public ResponseEntity<?> updateHeritage(@PathVariable Long id, @RequestBody HeritageEntity heritage) {
        heritage.setHeritageId(id);
        boolean success = heritageService.updateHeritage(heritage);
        if (success) {
            return ResponseEntity.ok(Map.of("code", 200, "message", "更新成功"));
        } else {
            return ResponseEntity.badRequest().body(Map.of("code", 400, "message", "更新失败，非遗项目可能不存在"));
        }
    }

    /**
     * 启用/禁用非遗项目
     */
//    @Operation(summary = "启用或禁用非遗项目")
//    @PatchMapping("/{id}/status")
//    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestParam Integer status) {
//        if (status == null || (status != 0 && status != 1)) {
//            return ResponseEntity.badRequest().body(Map.of("code", 400, "message", "状态值必须为 0（禁用）或 1（启用）"));
//        }
//        boolean success = heritageService.updateStatus(id, status);
//        if (success) {
//            return ResponseEntity.ok(Map.of("code", 200, "message", "状态更新成功"));
//        } else {
//            return ResponseEntity.status(404).body(Map.of("code", 404, "message", "非遗项目不存在"));
//        }
//    }
    @Operation(summary = "切换非遗项目启用/禁用状态")
    @PatchMapping("/{id}/toggle")
    public ResponseEntity<?> toggleStatus(@PathVariable Long id) {
        // 1. 查询当前状态
        HeritageEntity current = heritageService.getHeritageById(id);
        if (current == null || current.getIsDelete() != 0) {
            return ResponseEntity.status(404).body(Map.of("code", 404, "message", "非遗项目不存在"));
        }

        // 2. 切换状态：0 → 1，1 → 0
        Integer newStatus = (current.getStatus() == 0) ? 1 : 0;

        // 3. 更新
        boolean success = heritageService.updateStatus(id, newStatus);
        if (success) {
            String msg = (newStatus == 1) ? "已启用" : "已禁用";
            return ResponseEntity.ok(Map.of("code", 200, "message", "非遗项目" + msg));
        } else {
            return ResponseEntity.status(500).body(Map.of("code", 500, "message", "切换状态失败"));
        }
    }


    /**
     * 逻辑删除非遗项目
     */
    @Operation(summary = "删除非遗项目（逻辑删除）")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteHeritage(@PathVariable Long id) {
        boolean success = heritageService.deleteHeritage(id);
        if (success) {
            return ResponseEntity.ok(Map.of("code", 200, "message", "删除成功"));
        } else {
            return ResponseEntity.status(404).body(Map.of("code", 404, "message", "非遗项目不存在"));
        }
    }
}