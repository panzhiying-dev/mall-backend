package com.zhyp.mall.user.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginDTO {

    @NotBlank(message = "用户名不能为空")
    private String phone;

    @NotBlank(message = "密码不能为空")
    private String password;
}