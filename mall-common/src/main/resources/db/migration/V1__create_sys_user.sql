CREATE TABLE sys_user
(
    id              BIGINT       NOT NULL AUTO_INCREMENT COMMENT '用户ID',

    username        VARCHAR(50)  NOT NULL COMMENT '用户名',
    password        VARCHAR(255) NOT NULL COMMENT '密码',

    phone           VARCHAR(20)           DEFAULT NULL COMMENT '手机号',
    email           VARCHAR(100)          DEFAULT NULL COMMENT '邮箱',
    avatar          VARCHAR(500)          DEFAULT NULL COMMENT '头像',

    status          TINYINT      NOT NULL DEFAULT 1 COMMENT '状态：0禁用，1正常',
    gender          TINYINT               DEFAULT NULL COMMENT '性别：0未知，1男，2女',

    last_login_time DATETIME              DEFAULT NULL COMMENT '最后登录时间',

    created_at      DATETIME     NOT NULL COMMENT '创建时间',
    updated_at      DATETIME     NOT NULL COMMENT '更新时间',

    PRIMARY KEY (id),

    UNIQUE KEY uk_username (username),
    UNIQUE KEY uk_phone (phone),
    UNIQUE KEY uk_email (email),

    KEY             idx_status (status),
    KEY             idx_created_at (created_at)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_unicode_ci
  COMMENT='系统用户表';