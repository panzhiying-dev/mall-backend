package com.zhyp.mall.user.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zhyp.mall.common.exception.BusinessException;
import com.zhyp.mall.user.dto.UserCreateDTO;
import com.zhyp.mall.user.entity.User;
import com.zhyp.mall.user.mapper.UserMapper;
import com.zhyp.mall.user.service.UserService;
import com.zhyp.mall.user.vo.UserVO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    private final PasswordEncoder passwordEncoder;


    @Override
    public Boolean create(UserCreateDTO dto) {
        User existUser = lambdaQuery()
                .eq(User::getPhone, dto.getPhone()).or().eq(User::getUsername, dto.getUsername()).or().eq(User::getEmail, dto.getEmail()).one();

        if (existUser != null) {
            throw new BusinessException("手机号已注册或者用户名已存在或邮箱已存在");
        }

        User user = new User();

        BeanUtils.copyProperties(dto, user);

        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        user.setStatus(1);

        return save(user);
    }


    @Override
    public UserVO getUserInfo(Long id) {
        User user = getById(id);
        UserVO userVO = new UserVO();
        BeanUtils.copyProperties(user, userVO);
        return userVO;
    }
}
