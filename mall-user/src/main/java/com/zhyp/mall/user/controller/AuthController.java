package com.zhyp.mall.user.controller;

import com.zhyp.mall.user.dto.LoginDTO;
import com.zhyp.mall.user.dto.RefreshTokenDTO;
import com.zhyp.mall.user.service.AuthService;
import com.zhyp.mall.user.vo.LoginVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RequestMapping("/api/auth")
@RestController
public class AuthController {
    private final AuthService authService;

    @PostMapping("login")
    public LoginVO login(@RequestBody LoginDTO dto) {
        return authService.login(dto);
    }

    @PostMapping("refresh")
    public LoginVO refresh(@Valid @RequestBody RefreshTokenDTO dto) {
        return authService.refreshToken(dto.getRefreshToken());
    }
}
