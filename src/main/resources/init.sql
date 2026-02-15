-- 创建数据库
CREATE DATABASE IF NOT EXISTS ytest DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE ytest;

-- 创建用户表
CREATE TABLE IF NOT EXISTS sys_user (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    username VARCHAR(50) NOT NULL COMMENT '用户名',
    password VARCHAR(100) NOT NULL COMMENT '密码',
    nickname VARCHAR(50) DEFAULT NULL COMMENT '昵称',
    email VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    phone VARCHAR(20) DEFAULT NULL COMMENT '手机号',
    avatar VARCHAR(255) DEFAULT NULL COMMENT '头像',
    gender INT DEFAULT 2 COMMENT '性别：0-女 1-男 2-未知',
    status INT DEFAULT 1 COMMENT '状态：0-禁用 1-正常',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted INT DEFAULT 0 COMMENT '是否删除：0-否 1-是',
    PRIMARY KEY (id),
    UNIQUE KEY uk_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

-- 插入测试数据
INSERT INTO sys_user (username, password, nickname, email, phone, avatar, gender, status) VALUES
('admin', '$2a$10$7JB720yubVSZvUI0rEqKQOYVee5l7CvsS7dGJ0dG24dQOFD9t27sK', '管理员', 'admin@example.com', '13800138000', '/avatar/admin.jpg', 1, 1),
('user1', '$2a$10$7JB720yubVSZvUI0rEqKQOYVee5l7CvsS7dGJ0dG24dQOFD9t27sK', '用户1', 'user1@example.com', '13800138001', '/avatar/user1.jpg', 0, 1),
('user2', '$2a$10$7JB720yubVSZvUI0rEqKQOYVee5l7CvsS7dGJ0dG24dQOFD9t27sK', '用户2', 'user2@example.com', '13800138002', '/avatar/user2.jpg', 1, 1);
