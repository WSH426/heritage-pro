package org.aysf.service;

import org.aysf.entity.ResourceEntity;

import java.util.List;

public interface ResourceService {

    ResourceEntity getResourceById(Long id);

    List<ResourceEntity> listResources(
            String userId,
            Long heritageId,
            String resourceType,
            Integer auditStatus,
            Integer shareStatus,
            Integer pageNum,
            Integer pageSize
    );

    long countResources(
            String userId,
            Long heritageId,
            String resourceType,
            Integer auditStatus,
            Integer shareStatus
    );

    boolean createResource(ResourceEntity resource);

    boolean updateResource(ResourceEntity resource);

    boolean updateAuditStatus(Long id, Integer auditStatus);

    boolean updateShareStatus(Long id, Integer shareStatus);

    boolean incrementViewCount(Long id);

    boolean incrementDownloadCount(Long id);

    boolean deleteResource(Long id);
}