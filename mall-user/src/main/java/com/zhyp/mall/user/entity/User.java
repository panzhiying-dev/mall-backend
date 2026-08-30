package com.zhyp.mall.user.entity;
import com.zhyp.mall.common.entity.BaseEntity;
import lombok.Data;

import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("sys_user")
public class User extends BaseEntity {
    private String username;
    private String password;
    private String phone;
    private String email;
    private String avatar;
    private Integer status; //0:禁用 1: 正常
    private  Integer gender; //性别
    private  LocalDateTime lastLoginTime;
}
