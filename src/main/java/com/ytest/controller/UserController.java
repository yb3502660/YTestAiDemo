package com.ytest.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ytest.entity.User;
import com.ytest.service.UserService;
import io.swagger.annotations.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户Controller
 */
@RestController
@RequestMapping("/api/user")
@Api(tags = "用户管理")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 分页查询用户列表
     *
     * @param page 当前页
     * @param size 每页大小
     * @return 分页用户列表
     */
    @GetMapping("/page")
    @ApiOperation(value = "分页查询用户列表", notes = "根据页码和每页大小查询用户列表")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "当前页码", dataType = "Integer", required = true),
            @ApiImplicitParam(name = "size", value = "每页大小", dataType = "Integer", required = true)
    })
    public Page<User> pageList(@RequestParam Integer page, @RequestParam Integer size) {
        Page<User> userPage = new Page<>(page, size);
        return userService.page(userPage);
    }

    /**
     * 查询所有用户
     *
     * @return 用户列表
     */
    @GetMapping("/list")
    @ApiOperation(value = "查询所有用户", notes = "查询所有用户列表")
    public List<User> list() {
        return userService.list();
    }

    /**
     * 根据ID查询用户
     *
     * @param id 用户ID
     * @return 用户信息
     */
    @GetMapping("/{id}")
    @ApiOperation(value = "根据ID查询用户", notes = "根据用户ID查询用户详细信息")
    @ApiImplicitParam(name = "id", value = "用户ID", dataType = "Long", required = true)
    public User getById(@PathVariable Long id) {
        return userService.getById(id);
    }

    /**
     * 新增用户
     *
     * @param user 用户信息
     * @return 是否成功
     */
    @PostMapping("/")
    @ApiOperation(value = "新增用户", notes = "新增用户信息")
    public boolean save(@RequestBody User user) {
        return userService.save(user);
    }

    /**
     * 更新用户
     *
     * @param user 用户信息
     * @return 是否成功
     */
    @PutMapping("/")
    @ApiOperation(value = "更新用户", notes = "更新用户信息")
    public boolean update(@RequestBody User user) {
        return userService.updateById(user);
    }

    /**
     * 删除用户
     *
     * @param id 用户ID
     * @return 是否成功
     */
    @DeleteMapping("/{id}")
    @ApiOperation(value = "删除用户", notes = "根据用户ID删除用户")
    @ApiImplicitParam(name = "id", value = "用户ID", dataType = "Long", required = true)
    public boolean delete(@PathVariable Long id) {
        return userService.removeById(id);
    }

    /**
     * 根据用户名查询用户
     *
     * @param username 用户名
     * @return 用户信息
     */
    @GetMapping("/username/{username}")
    @ApiOperation(value = "根据用户名查询用户", notes = "根据用户名查询用户信息")
    @ApiImplicitParam(name = "username", value = "用户名", dataType = "String", required = true)
    public User getByUsername(@PathVariable String username) {
        return userService.getUserByUsername(username);
    }
}
