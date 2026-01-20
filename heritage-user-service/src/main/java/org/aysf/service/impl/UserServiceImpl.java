package org.aysf.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.apache.skywalking.apm.toolkit.trace.Trace;
import org.aysf.dao.UserDao;
import org.aysf.entity.UserEntity;
import org.aysf.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    public UserDao userDao;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    /*
     * 注册用户
     */
    @Override
    @Trace
    @Transactional(rollbackFor = Exception.class)
    public boolean register(UserEntity user) {
        // 校验用户名是否已存在
        if (getUserByUsername(user.getUsername()) != null) {
            log.error("用户名已存在: {}", user.getUsername());
            return false;
        }

        // 设置业务唯一 ID
        user.setUserId(UUID.randomUUID().toString().replace("-", ""));

        // 密码加密
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // 设置基础状态
        Date now = new Date();
        user.setCreateTime(now);
        user.setUpdateTime(now);
        user.setStatus(1);        // 正常状态
        user.setRoleType(1);      // 默认普通用户角色
        user.setIsDelete(0);      // 未删除

        // 执行插入（id 由数据库自增）
        int result = userDao.insert(user);

        log.info("用户注册成功: username={}, userId={}", user.getUsername(), user.getUserId());

        return result > 0;
    }

    @Override
    public UserEntity getUserById(Long id) {
        return userDao.selectById(id);
    }

    @Override
    public UserEntity getUserByUserId(String userId) {
        return userDao.selectByUserId(userId);
    }

    @Override
    public UserEntity getUserByUsername(String username) {
        return userDao.selectByUsername(username);
    }

    @Override
    public UserEntity getUserByPhone(String phone) {
        return userDao.selectByPhone(phone);
    }

    @Override
    public List<UserEntity> getUsersByRoleType(Integer type) {
        return userDao.selectByRoleType(type);
    }

    /*
    *用户登录
     */
    @Override
    public UserEntity login(String username, String password) {
        UserEntity user = getUserByUsername(username);
        if (user != null && passwordEncoder.matches(password, user.getPassword())) {
            return user;
        }
        return null;
    }

    /**
     * 更新用户信息
     */
    @Override
    public boolean updateUser(UserEntity user) {
        try {
            return userDao.update(user) > 0;
        } catch (Exception e) {
            log.error("更新用户信息失败: {}", e.getMessage());
            return false;
        }
    }

    /**
     * 更新用户密码
     */

    @Override
    public boolean updatePassword(Long id, String oldPassword, String newPassword) {
        UserEntity user = getUserById(id);
        if (user == null) {
            return false;
        }

        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            return false;
        }

        String encodedNewPassword = passwordEncoder.encode(newPassword);
        return userDao.updatePassword(id, encodedNewPassword) > 0;
    }

    /**
     * 更新用户角色
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateRoleType(Long id, Integer roleType) {
        UserEntity user = getUserById(id);
        if (user == null) {
            return false;
        }
        return userDao.updateRoleType(id, roleType) > 0;
    }

    /**
     * 删除用户
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteUser(Long id) {
        // 先检查用户是否存在且未被删除
        UserEntity user = getUserById(id);
        if (user == null) {
            return false; // 用户不存在或已被删除
        }

        // 执行逻辑删除（使用你自定义的方法）
        int rows = userDao.logicalDeleteById(id);
        return rows > 0;
    }
//    @Override
//    @Transactional(rollbackFor = Exception.class)
//    public boolean deleteUser(Long id) {
//        // 可选：检查用户是否存在
//        UserEntity user = getUserById(id);
//        if (user == null) {
//            return false;
//        }
//        // 物理删除（或逻辑删除：update status = deleted）
//        return userDao.deleteById(id) > 0;
//    }

    /**
     * 获取用户数量
     */
    @Override
    public long getUserCount() {
        return userDao.countAll();
    }

    /**
     * 根据用户ID更新用户信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateUserByUserId(UserEntity user) {
        // 可选：先校验用户是否存在
        UserEntity existing = userDao.selectByUserId(user.getUserId());
        if (existing == null) {
            return false;
        }
        return userDao.updateByUserId(user) > 0;
    }
}
