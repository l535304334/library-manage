-- 图书管理系统建表脚本（MySQL 8.0）
-- 说明：根据 Book 实体与 BookMapper.xml 整理，未在原开发库执行验证。
-- 仅包含单表 book，对应课程 CRUD 演示。

CREATE DATABASE IF NOT EXISTS library
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_general_ci;

USE library;

CREATE TABLE IF NOT EXISTS book (
  book_id      INT           NOT NULL AUTO_INCREMENT COMMENT '图书号',
  book_name    VARCHAR(255)  NOT NULL COMMENT '图书名',
  author       VARCHAR(255)  NOT NULL COMMENT '作者',
  price        DECIMAL(10,2) NOT NULL COMMENT '价格',
  publisher    VARCHAR(255)  NOT NULL COMMENT '出版社',
  publish_time DATE          DEFAULT NULL COMMENT '出版时间',
  PRIMARY KEY (book_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='图书';
