package com.zhyp.mall.user.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhyp.mall.common.exception.BusinessException;
import com.zhyp.mall.common.security.JwtTokenProvider;
import com.zhyp.mall.user.dto.LoginDTO;
import com.zhyp.mall.user.entity.User;
import com.zhyp.mall.user.mapper.UserMapper;
import com.zhyp.mall.user.service.AuthService;
import com.zhyp.mall.user.vo.LoginVO;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl extends ServiceImpl<UserMapper, User> implements AuthService {

    private final JwtTokenProvider jwtTokenProvider;
    private final PasswordEncoder passwordEncoder;

    @Override
    public LoginVO login(LoginDTO dto) {
        User user = lambdaQuery().eq(User::getPhone, dto.getPhone()).one();
        if (user == null) {
            throw new BusinessException("手机号未注册");
        }
        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new BusinessException("密码错误");
        }

        LoginVO loginVO = new LoginVO();
        loginVO.setAccessToken(jwtTokenProvider.generateAccessToken(user.getId()));
        loginVO.setRefreshToken(jwtTokenProvider.generateRefreshToken(user.getId()));
        return loginVO;
    }

    @Override
    public LoginVO refreshToken(String refreshToken) {
        if (!jwtTokenProvider.validateToken(refreshToken) || !jwtTokenProvider.isRefreshToken(refreshToken)) {
            throw new BusinessException("RefreshToken 无效");
        }
        Long userId = jwtTokenProvider.getUserId(refreshToken);
        LoginVO loginVO = new LoginVO();
        loginVO.setAccessToken(jwtTokenProvider.generateAccessToken(userId));
        loginVO.setRefreshToken(jwtTokenProvider.generateRefreshToken(userId));
        return loginVO;
    }

}
