-- 创建数据库（如果不存在）
CREATE DATABASE IF NOT EXISTS movie_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE movie_db;

-- 用户表（如果不存在则创建）
CREATE TABLE IF NOT EXISTS `user` (
  `id` INT AUTO_INCREMENT PRIMARY KEY COMMENT '用户ID',
  `username` VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
  `password` VARCHAR(100) NOT NULL COMMENT '密码',
  `phone` VARCHAR(20) DEFAULT NULL COMMENT '手机号',
  `email` VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
  `role` INT DEFAULT 0 COMMENT '角色：0-普通用户，1-管理员',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 电影表（如果不存在则创建）
CREATE TABLE IF NOT EXISTS `movie` (
  `id` BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '电影ID',
  `name` VARCHAR(100) NOT NULL COMMENT '电影名称',
  `type` VARCHAR(50) NOT NULL COMMENT '电影类型',
  `score` DECIMAL(3,1) DEFAULT 0 COMMENT '评分',
  `release_time` DATE COMMENT '上映时间',
  `heat` INT DEFAULT 0 COMMENT '热度',
  `image_url` VARCHAR(500) DEFAULT NULL COMMENT '电影海报图片路径'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='电影表';

-- 票房表（如果不存在则创建，创建在movie表之后，因为有外键依赖）
CREATE TABLE IF NOT EXISTS `box_office` (
  `id` BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '票房ID',
  `movie_id` BIGINT NOT NULL COMMENT '电影ID',
  `movie_name` VARCHAR(100) NOT NULL COMMENT '电影名称',
  `total_box` DECIMAL(15,2) DEFAULT 0 COMMENT '总票房（万元）',
  `create_time` DATE DEFAULT (CURDATE()) COMMENT '录入日期',
  FOREIGN KEY (`movie_id`) REFERENCES `movie`(`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='票房表';

-- 插入用户数据（仅当记录不存在时）
INSERT IGNORE INTO `user` (`username`, `password`, `phone`, `email`, `role`, `create_time`) VALUES
('admin', 'admin123', '13800138001', 'admin@movie.com', 1, '2024-01-01 00:00:00'),
('user001', 'password001', '13800138002', 'user001@movie.com', 0, '2024-01-02 10:30:00'),
('user002', 'password002', '13800138003', 'user002@movie.com', 0, '2024-01-03 14:20:00'),
('user003', 'password003', '13800138004', 'user003@movie.com', 0, '2024-01-04 09:15:00'),
('user004', 'password004', '13800138005', 'user004@movie.com', 0, '2024-01-05 16:45:00'),
('user005', 'password005', '13800138006', 'user005@movie.com', 0, '2024-01-06 11:20:00'),
('user006', 'password006', '13800138007', 'user006@movie.com', 0, '2024-01-07 08:00:00'),
('user007', 'password007', '13800138008', 'user007@movie.com', 0, '2024-01-08 15:30:00'),
('user008', 'password008', '13800138009', 'user008@movie.com', 0, '2024-01-09 12:10:00'),
('user009', 'password009', '13800138010', 'user009@movie.com', 0, '2024-01-10 19:40:00'),
('user010', 'password010', '13800138011', 'user010@movie.com', 0, '2024-01-11 13:25:00');

-- 插入电影数据（仅当记录不存在时）
INSERT IGNORE INTO `movie` (`name`, `type`, `score`, `release_time`, `heat`) VALUES
('流浪地球3', '科幻', 9.2, '2027-02-10', 9850),
('长津湖', '战争', 9.5, '2021-09-30', 9200),
('唐人街探案4', '喜剧', 8.5, '2025-02-01', 8600),
('哪吒之魔童闹海', '动画', 8.9, '2025-08-15', 8200),
('封神第二部', '奇幻', 8.7, '2024-07-26', 7800),
('满江红', '悬疑', 8.0, '2023-01-22', 7500),
('消失的她', '悬疑', 7.8, '2023-06-22', 7200),
('八角笼中', '剧情', 8.4, '2023-07-06', 6800),
('孤注一掷', '剧情', 8.1, '2023-08-08', 6500),
('热辣滚烫', '喜剧', 7.6, '2024-02-10', 6200),
('飞驰人生2', '喜剧', 8.2, '2024-02-10', 5900);

-- 插入票房数据（仅当记录不存在时）
INSERT IGNORE INTO `box_office` (`movie_id`, `movie_name`, `total_box`, `create_time`) VALUES
(2, '长津湖', 577500.00, '2021-10-01'),
(1, '流浪地球3', 456800.00, '2027-02-15'),
(3, '唐人街探案4', 389200.00, '2025-02-15'),
(4, '哪吒之魔童闹海', 356700.00, '2025-08-20'),
(5, '封神第二部', 328900.00, '2024-08-01'),
(6, '满江红', 454400.00, '2023-02-01'),
(7, '消失的她', 352300.00, '2023-07-01'),
(8, '八角笼中', 220500.00, '2023-07-15'),
(9, '孤注一掷', 384400.00, '2023-08-15'),
(10, '热辣滚烫', 268800.00, '2024-02-15'),
(11, '飞驰人生2', 300500.00, '2024-02-15');