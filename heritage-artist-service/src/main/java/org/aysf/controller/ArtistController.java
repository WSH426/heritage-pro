package org.aysf.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.aysf.entity.ArtistEntity;
import org.aysf.service.ArtistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/artists")
@Tag(name = "传承人管理", description = "非遗传承人相关接口")
public class ArtistController {

    @Autowired
    private ArtistService artistService;

    /**
     * 创建传承人
     */
    @Operation(summary = "创建传承人")
    @PostMapping
    public ResponseEntity<?> createArtist(@Valid @RequestBody ArtistEntity artist) {
        try {
            boolean success = artistService.createArtist(artist);
            if (success) {
                return ResponseEntity.ok(Map.of("code", 200, "message", "传承人创建成功"));
            } else {
                return ResponseEntity.badRequest().body(Map.of("code", 400, "message", "创建失败，可能用户或非遗项目不存在"));
            }
        } catch (Exception e) {
            log.error("创建传承人异常: ", e);
            return ResponseEntity.status(500).body(Map.of("code", 500, "message", "系统异常"));
        }
    }

    /**
     * 根据 ID 获取传承人
     */
    @Operation(summary = "根据ID获取传承人")
    @GetMapping("/{id}")
    public ResponseEntity<?> getArtistById(@PathVariable Long id) {
        ArtistEntity artist = artistService.getArtistById(id);
        if (artist != null && artist.getIsDelete() == 0) {
            return ResponseEntity.ok(Map.of("code", 200, "data", artist));
        } else {
            return ResponseEntity.status(404).body(Map.of("code", 404, "message", "传承人不存在或已删除"));
        }
    }

    /**
     * 分页/条件查询传承人列表
     */
    @Operation(summary = "查询传承人列表（支持条件筛选）")
    @GetMapping
    public ResponseEntity<?> listArtists(
            @RequestParam(required = false) Long heritageId,
            @RequestParam(required = false) String userId,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {

        List<ArtistEntity> list = artistService.listArtists(heritageId, userId, pageNum, pageSize);
        long total = artistService.countArtists(heritageId, userId);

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
     * 更新传承人信息
     */
    @Operation(summary = "更新传承人信息")
    @PutMapping("/{id}")
    public ResponseEntity<?> updateArtist(@PathVariable Long id, @RequestBody ArtistEntity artist) {
        artist.setArtistId(id);
        boolean success = artistService.updateArtist(artist);
        if (success) {
            return ResponseEntity.ok(Map.of("code", 200, "message", "更新成功"));
        } else {
            return ResponseEntity.badRequest().body(Map.of("code", 400, "message", "更新失败，传承人可能不存在"));
        }
    }
    /**
     * 切换传承人状态（启用 ↔ 禁用）
     */
    @Operation(summary = "切换传承人状态")
    @PatchMapping("/{id}/status")
    public ResponseEntity<?> toggleStatus(@PathVariable Long id) {
        try {
            boolean success = artistService.toggleStatus(id); // 改为 toggleStatus
            if (success) {
                return ResponseEntity.ok(Map.of("code", 200, "message", "状态切换成功"));
            } else {
                return ResponseEntity.status(404).body(Map.of("code", 404, "message", "传承人不存在或已删除"));
            }
        } catch (Exception e) {
            log.error("切换传承人状态异常", e);
            return ResponseEntity.status(500).body(Map.of("code", 500, "message", "系统异常"));
        }
    }

    /**
     * 逻辑删除传承人
     */
    @Operation(summary = "删除传承人（逻辑删除）")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteArtist(@PathVariable Long id) {
        boolean success = artistService.deleteArtist(id);
        if (success) {
            return ResponseEntity.ok(Map.of("code", 200, "message", "删除成功"));
        } else {
            return ResponseEntity.status(404).body(Map.of("code", 404, "message", "传承人不存在"));
        }
    }
}