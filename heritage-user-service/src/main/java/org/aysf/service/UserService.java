package org.aysf.service;

import org.aysf.entity.UserEntity;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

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

    List<UserEntity> listAllUsers();

    Map<String, Object> listUsersWithPagination(Integer page, Integer size, String username, String phone, Integer roleType);

}
