package com.zhyp.mall.user.service;

import com.zhyp.mall.user.dto.LoginDTO;
import com.zhyp.mall.user.vo.LoginVO;
import org.springframework.stereotype.Service;


public interface AuthService {

    /**
     * 用户登录
     */
    LoginVO login(LoginDTO dto);
    /**
     * 刷新 Token
     */
    LoginVO refreshToken(String refreshToken);

}
