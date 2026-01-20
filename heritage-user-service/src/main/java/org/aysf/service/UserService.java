package org.aysf.service;

import org.aysf.entity.UserEntity;

import java.util.List;

public interface UserService {
    boolean register(UserEntity user);
    UserEntity getUserById(Long id);
    UserEntity getUserByUserId(String userId);
    UserEntity getUserByUsername(String username);
    UserEntity getUserByPhone(String phone);
    List<UserEntity> getUsersByRoleType(Integer type);

    UserEntity login(String username, String password);

    boolean updateUser(UserEntity user);

    boolean updatePassword(Long id, String oldPassword, String newPassword);

    boolean updateRoleType(Long id, Integer roleType);

    boolean deleteUser(Long id);

    long getUserCount();

    boolean updateUserByUserId(UserEntity user);
}
