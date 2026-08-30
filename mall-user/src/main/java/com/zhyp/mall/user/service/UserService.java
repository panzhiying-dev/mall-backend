package com.zhyp.mall.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zhyp.mall.user.dto.UserCreateDTO;
import com.zhyp.mall.user.entity.User;
import com.zhyp.mall.user.vo.UserVO;


public interface UserService extends IService<User> {

    Boolean create(UserCreateDTO dto);


    UserVO getUserInfo(Long id);
}
