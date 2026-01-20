package org.aysf.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.aysf.entity.UserEntity;

import java.util.List;

@Mapper
public interface UserDao extends BaseMapper<UserEntity> {

    // MyBatis-Plus 已提供 selectById(id)，但注意：你的 id 是 String 类型！
    // 所以调用时传 String 即可，无需重写

//    UserEntity selectById(@Param("id") String id);
    UserEntity selectByUserId(@Param("userId") String userId);

    UserEntity selectByUsername(@Param("username") String username);

    UserEntity selectByPhone(@Param("phone") String phone);

    List<UserEntity> selectByRoleType(@Param("roleType") Integer roleType);

    // 注意：MP 的 updateById 要求实体有 @TableId 标记主键
    // 所以你需要在 UserEntity 的 id 字段上加 @TableId

    int updatePassword(
            @Param("id") Long id,
            @Param("newPassword") String newPassword
    );

    /**
     * 逻辑删除用户（通过 id）
     */
    int logicalDeleteById(@Param("id") Long id);

    /**
     * 根据 userId 更新用户信息（除密码外）
     */
    int updateByUserId(UserEntity user);

    // 如果需要全量列表（不推荐生产用）
    List<UserEntity> listAll();

    int update(UserEntity user);

    int updateRoleType(@Param("id") Long id, @Param("roleType") Integer roleType);

    long countAll();

}