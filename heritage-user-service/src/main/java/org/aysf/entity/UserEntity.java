package org.aysf.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Data
@TableName("users") //  关键修复：指定真实表名
public class UserEntity {
    @Schema(description = "User ID")
    private Long id;
    @Schema(description = "用户唯一标识(UUID)")
    @TableField("user_id")
    private String userId;
    @Schema(description = "用户名")
    private String username;
    @Schema(description = "密码")
    private String password;
    @Schema(description = "手机号")
    private String phone;
    @Schema(description = "邮箱")
    private String email;
    @Schema(description = "真实姓名")
    private String realName;
    @Schema(description = "身份证号")
    private String idCard;
    @Schema(description = "用户状态 状态(0:禁用 1:正常)")
    private Integer status;
    @Schema(description = "用户角色  0:传承人 1:普通用户 2:管理员")
    private Integer roleType;
    @Schema(description = "用户头像")
    private String avatar;
    @Schema(description = "用户创建时间")
    private Date createTime;
    @Schema(description = "用户更新时间")
    private Date updateTime;
    @Schema(description = "用户删除标记 0:未删除 1:已删除")
    private Integer isDelete;     // 删除标记

}
