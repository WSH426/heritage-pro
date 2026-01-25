package org.aysf.dao;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.aysf.entity.ArtistEntity;

import java.util.List;

@Mapper
public interface ArtistDao {

    // 根据 artistId 查询（排除已删除）
    ArtistEntity selectById(@Param("artistId") Long artistId);

    // 条件分页查询
    List<ArtistEntity> selectByConditions(
            @Param("heritageId") Long heritageId,
            @Param("userId") String userId,
            @Param("offset") int offset,
            @Param("limit") int limit);

    // 条件计数
    long countByConditions(@Param("heritageId") Long heritageId, @Param("userId") String userId);

    // 插入
    int insert(ArtistEntity artist);

    // 更新（只更新可变字段）
    int update(ArtistEntity artist);

    // 更新状态
    int updateStatus(@Param("artistId") Long artistId, @Param("status") Integer status);

    int toggleStatus(@Param("artistId") Long artistId);

    // 逻辑删除
    int delete(@Param("artistId") Long artistId);
}