package org.aysf.dao;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.aysf.entity.ResourceEntity;

import java.util.List;

@Mapper
public interface ResourceDao {

    ResourceEntity selectById(@Param("resourceId") Long resourceId);

    List<ResourceEntity> selectByConditions(
            @Param("userId") String userId,
            @Param("heritageId") Long heritageId,
            @Param("resourceType") String resourceType,
            @Param("auditStatus") Integer auditStatus,
            @Param("shareStatus") Integer shareStatus,
            @Param("offset") int offset,
            @Param("limit") int limit
    );

    long countByConditions(
            @Param("userId") String userId,
            @Param("heritageId") Long heritageId,
            @Param("resourceType") String resourceType,
            @Param("auditStatus") Integer auditStatus,
            @Param("shareStatus") Integer shareStatus
    );

    int insert(ResourceEntity resource);

    int update(ResourceEntity resource);

    int updateAuditStatus(@Param("resourceId") Long resourceId, @Param("auditStatus") Integer auditStatus);

    int updateShareStatus(@Param("resourceId") Long resourceId, @Param("shareStatus") Integer shareStatus);

    int incrementViewCount(@Param("resourceId") Long resourceId);

    int incrementDownloadCount(@Param("resourceId") Long resourceId);

    int delete(@Param("resourceId") Long resourceId);
}