package org.aysf.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.aysf.dao.ResourceDao;
import org.aysf.entity.ResourceEntity;
import org.aysf.service.ResourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Slf4j
@Service
public class ResourceServiceImpl implements ResourceService {

    @Autowired
    private ResourceDao resourceDao;

    @Override
    public ResourceEntity getResourceById(Long id) {
        return resourceDao.selectById(id);
    }

    @Override
    public List<ResourceEntity> listResources(String userId, Long heritageId, String resourceType,
                                              Integer auditStatus, Integer shareStatus,
                                              Integer pageNum, Integer pageSize) {
        int offset = (pageNum - 1) * pageSize;
        return resourceDao.selectByConditions(userId, heritageId, resourceType, auditStatus, shareStatus, offset, pageSize);
    }

    @Override
    public long countResources(String userId, Long heritageId, String resourceType,
                               Integer auditStatus, Integer shareStatus) {
        return resourceDao.countByConditions(userId, heritageId, resourceType, auditStatus, shareStatus);
    }

    @Transactional
    @Override
    public boolean createResource(ResourceEntity resource) {
        if (resource == null) return false;
        resource.setAuditStatus(0); // 默认待审核
        resource.setShareStatus(1); // 默认共享
        resource.setViewCount(0);
        resource.setDownloadCount(0);
        resource.setIsDelete(0);
        resource.setCreateTime(new Date());
        resource.setUpdateTime(new Date());
        int result = resourceDao.insert(resource);
        return result > 0;
    }

    @Transactional
    @Override
    public boolean updateResource(ResourceEntity resource) {
        if (resource.getResourceId() == null) return false;
        int result = resourceDao.update(resource);
        return result > 0;
    }

    @Transactional
    @Override
    public boolean updateAuditStatus(Long id, Integer auditStatus) {
        if (auditStatus == null || auditStatus < 0 || auditStatus > 2) return false;
        int result = resourceDao.updateAuditStatus(id, auditStatus);
        return result > 0;
    }

    @Transactional
    @Override
    public boolean updateShareStatus(Long id, Integer shareStatus) {
        if (shareStatus == null || (shareStatus != 0 && shareStatus != 1)) return false;
        int result = resourceDao.updateShareStatus(id, shareStatus);
        return result > 0;
    }

    @Override
    public boolean incrementViewCount(Long id) {
        int result = resourceDao.incrementViewCount(id);
        return result > 0;
    }

    @Override
    public boolean incrementDownloadCount(Long id) {
        int result = resourceDao.incrementDownloadCount(id);
        return result > 0;
    }

    @Transactional
    @Override
    public boolean deleteResource(Long id) {
        int result = resourceDao.delete(id);
        return result > 0;
    }
}