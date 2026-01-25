package org.aysf.dao;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.aysf.entity.HeritageEntity;

import java.util.List;

@Mapper
public interface HeritageDao {

    // 根据 heritageId 查询（排除已删除）
    HeritageEntity selectById(@Param("heritageId") Long heritageId);

    // 条件分页查询（支持类型、省份模糊匹配）
    List<HeritageEntity> selectByConditions(
            @Param("heritageType") String heritageType,
            @Param("province") String province,
            @Param("offset") int offset,
            @Param("limit") int limit);

    // 条件计数
    long countByConditions(@Param("heritageType") String heritageType, @Param("province") String province);

    // 插入
    int insert(HeritageEntity heritage);

    // 更新（只更新可变字段）
    int update(HeritageEntity heritage);

    // 更新状态
    int updateStatus(@Param("heritageId") Long heritageId, @Param("status") Integer status);

    // 逻辑删除（设置 is_delete = 1）
    int delete(@Param("heritageId") Long heritageId);
}