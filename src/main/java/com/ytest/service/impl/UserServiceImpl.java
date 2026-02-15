package com.ytest.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ytest.entity.User;
import com.ytest.mapper.UserMapper;
import com.ytest.service.UserService;
import org.springframework.stereotype.Service;

/**
 * 用户Service实现类
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public User getUserByUsername(String username) {
        // 这里可以使用Lambda查询
        return lambdaQuery()
                .eq(User::getUsername, username)
                .one();
    }
}
