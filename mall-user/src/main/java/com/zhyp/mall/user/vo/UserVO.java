package com.zhyp.mall.user.vo;

import lombok.Data;

@Data
public class UserVO {
    private Long id;
    private String username;
    private String phone;
    private String email;
    private String avatar;
    private Integer gender;
}