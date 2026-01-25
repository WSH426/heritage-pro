package org.aysf.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.aysf.entity.ResourceEntity;
import org.aysf.service.ResourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/resources")
@Tag(name = "资源管理", description = "非遗资源上传与管理接口")
public class ResourceController {

    @Autowired
    private ResourceService resourceService;

    @Operation(summary = "创建资源")
    @PostMapping
    public ResponseEntity<?> createResource(@Valid @RequestBody ResourceEntity resource) {
        try {
            boolean success = resourceService.createResource(resource);
            if (success) {
                return ResponseEntity.ok(Map.of("code", 200, "message", "资源创建成功，等待审核"));
            } else {
                return ResponseEntity.badRequest().body(Map.of("code", 400, "message", "创建失败"));
            }
        } catch (Exception e) {
            log.error("创建资源异常: ", e);
            return ResponseEntity.status(500).body(Map.of("code", 500, "message", "系统异常"));
        }
    }

    @Operation(summary = "根据ID获取资源详情")
    @GetMapping("/{id}")
    public ResponseEntity<?> getResourceById(@PathVariable Long id) {
        ResourceEntity resource = resourceService.getResourceById(id);
        if (resource != null && resource.getIsDelete() == 0) {
            return ResponseEntity.ok(Map.of("code", 200, "data", resource));
        } else {
            return ResponseEntity.status(404).body(Map.of("code", 404, "message", "资源不存在或已删除"));
        }
    }

    @Operation(summary = "分页查询资源列表（支持多条件筛选）")
    @GetMapping
    public ResponseEntity<?> listResources(
            @RequestParam(required = false) String userId,
            @RequestParam(required = false) Long heritageId,
            @RequestParam(required = false) String resourceType,
            @RequestParam(required = false) Integer auditStatus,
            @RequestParam(required = false) Integer shareStatus,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {

        List<ResourceEntity> list = resourceService.listResources(userId, heritageId, resourceType, auditStatus, shareStatus, pageNum, pageSize);
        long total = resourceService.countResources(userId, heritageId, resourceType, auditStatus, shareStatus);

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

    @Operation(summary = "更新资源信息")
    @PutMapping("/{id}")
    public ResponseEntity<?> updateResource(@PathVariable Long id, @RequestBody ResourceEntity resource) {
        resource.setResourceId(id);
        boolean success = resourceService.updateResource(resource);
        if (success) {
            return ResponseEntity.ok(Map.of("code", 200, "message", "更新成功"));
        } else {
            return ResponseEntity.badRequest().body(Map.of("code", 400, "message", "更新失败，资源可能不存在"));
        }
    }
    @Operation(summary = "审核资源（0:待审核, 1:通过, 2:不通过）")
    @PatchMapping("/{id}/audit")
    public ResponseEntity<?> updateAuditStatus(
            @PathVariable Long id,
            @RequestParam Integer auditStatus) {

        if (auditStatus == null || auditStatus < 0 || auditStatus > 2) {
            return ResponseEntity.badRequest().body(Map.of(
                    "code", 400,
                    "message", "审核状态必须为 0、1 或 2"
            ));
        }

        boolean success = resourceService.updateAuditStatus(id, auditStatus);
        if (success) {
            return ResponseEntity.ok(Map.of("code", 200, "message", "审核状态更新成功"));
        } else {
            return ResponseEntity.status(404).body(Map.of("code", 404, "message", "资源不存在"));
        }
    }

//
//    @Operation(summary = "审核资源（0:待审核, 1:通过, 2:不通过）")
//    @PatchMapping("/{id}/audit")
//    public ResponseEntity<?> updateAuditStatus(@PathVariable Long id, @RequestParam Integer auditStatus) {
//        boolean success = resourceService.updateAuditStatus(id, auditStatus);
//        if (success) {
//            return ResponseEntity.ok(Map.of("code", 200, "message", "审核状态更新成功"));
//        } else {
//            return ResponseEntity.badRequest().body(Map.of("code", 400, "message", "审核状态无效或资源不存在"));
//        }
//    }

    @Operation(summary = "设置资源共享状态（0:私有, 1:共享）")
    @PatchMapping("/{id}/share")
    public ResponseEntity<?> updateShareStatus(@PathVariable Long id, @RequestParam Integer shareStatus) {
        boolean success = resourceService.updateShareStatus(id, shareStatus);
        if (success) {
            return ResponseEntity.ok(Map.of("code", 200, "message", "共享状态更新成功"));
        } else {
            return ResponseEntity.badRequest().body(Map.of("code", 400, "message", "共享状态无效或资源不存在"));
        }
    }

    @Operation(summary = "增加资源浏览次数")
    @PostMapping("/{id}/view")
    public ResponseEntity<?> incrementViewCount(@PathVariable Long id) {
        boolean success = resourceService.incrementViewCount(id);
        if (success) {
            return ResponseEntity.ok(Map.of("code", 200, "message", "浏览次数+1"));
        } else {
            return ResponseEntity.status(404).body(Map.of("code", 404, "message", "资源不存在"));
        }
    }

    @Operation(summary = "增加资源下载次数")
    @PostMapping("/{id}/download")
    public ResponseEntity<?> incrementDownloadCount(@PathVariable Long id) {
        boolean success = resourceService.incrementDownloadCount(id);
        if (success) {
            return ResponseEntity.ok(Map.of("code", 200, "message", "下载次数+1"));
        } else {
            return ResponseEntity.status(404).body(Map.of("code", 404, "message", "资源不存在"));
        }
    }

    @Operation(summary = "逻辑删除资源")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteResource(@PathVariable Long id) {
        boolean success = resourceService.deleteResource(id);
        if (success) {
            return ResponseEntity.ok(Map.of("code", 200, "message", "删除成功"));
        } else {
            return ResponseEntity.status(404).body(Map.of("code", 404, "message", "资源不存在"));
        }
    }
}