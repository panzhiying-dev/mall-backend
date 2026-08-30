package com.zhyp.mall.user.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zhyp.mall.user.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}