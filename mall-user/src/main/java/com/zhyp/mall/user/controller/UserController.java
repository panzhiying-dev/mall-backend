package com.zhyp.mall.user.controller;

import com.zhyp.mall.common.response.Result;
import com.zhyp.mall.user.dto.LoginDTO;
import com.zhyp.mall.user.dto.UserCreateDTO;
import com.zhyp.mall.user.entity.User;
import com.zhyp.mall.user.service.UserService;
import com.zhyp.mall.user.vo.UserVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * 用户注册
     */
    @PostMapping
    public String create(@Valid @RequestBody UserCreateDTO dto) {
        userService.create(dto);
        return "success";
    }

    @GetMapping("/me")
    public UserVO getMe() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Long userId = (Long) authentication.getPrincipal();
        return userService.getUserInfo(userId);
    }

}