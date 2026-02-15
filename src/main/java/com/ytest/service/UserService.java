package com.ytest.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ytest.entity.User;

/**
 * 用户Service接口
 */
public interface UserService extends IService<User> {

    /**
     * 根据用户名查询用户
     *
     * @param username 用户名
     * @return 用户信息
     */
    User getUserByUsername(String username);
}
