DROP DATABASE IF EXISTS campus_secondhand;
CREATE DATABASE campus_secondhand DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE campus_secondhand;

-- 管理员表
CREATE TABLE admin (
  id INT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(50) NOT NULL UNIQUE,
  password VARCHAR(100) NOT NULL,
  real_name VARCHAR(50),
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- 商品表：status 0待审核 1已通过 2已驳回 3已下架
CREATE TABLE goods (
  id INT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(120) NOT NULL,
  description VARCHAR(500),
  price DECIMAL(10,2) NOT NULL,
  category VARCHAR(30),
  image VARCHAR(200),
  seller_id INT NOT NULL,
  seller_name VARCHAR(50),
  status TINYINT NOT NULL DEFAULT 0,
  audit_reason VARCHAR(200),
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
  audit_time DATETIME NULL,
  KEY idx_status (status)
) ENGINE=InnoDB;

-- 订单表（order 为保留字，建表需加反引号）
CREATE TABLE `order` (
  id INT PRIMARY KEY AUTO_INCREMENT,
  order_no VARCHAR(40) NOT NULL,
  goods_id INT NOT NULL,
  goods_title VARCHAR(120),
  buyer_id INT NOT NULL,
  buyer_name VARCHAR(50),
  seller_id INT NOT NULL,
  seller_name VARCHAR(50),
  price DECIMAL(10,2) NOT NULL,
  status TINYINT NOT NULL DEFAULT 0,
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- 举报表：status 0待处理 1已核实 2已驳回
CREATE TABLE report (
  id INT PRIMARY KEY AUTO_INCREMENT,
  goods_id INT NOT NULL,
  goods_title VARCHAR(120),
  reporter_id INT NOT NULL,
  reporter_name VARCHAR(50),
  reason VARCHAR(100),
  detail VARCHAR(500),
  status TINYINT NOT NULL DEFAULT 0,
  handle_result VARCHAR(200),
  create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
  handle_time DATETIME NULL
) ENGINE=InnoDB;

-- 测试数据
INSERT INTO admin(username, password, real_name, create_time) VALUES
('admin', 'admin123', '系统管理员', '2026-11-01 09:00:00'),
('lizl', '123456', '李正龙', '2026-11-02 10:20:00');

INSERT INTO goods(title, description, price, category, image, seller_id, seller_name, status, audit_reason, create_time, audit_time) VALUES
('高等数学 第七版 上下册', '同济版，几乎全新，无笔记', 35.00, '教材', 'book.jpg', 1001, '李正龙', 1, '审核通过', '2026-11-20 08:30:00', '2026-11-20 09:10:00'),
('罗技 M170 无线鼠标', '自用半年，功能正常，含接收器', 45.00, '数码', 'mouse.jpg', 1001, '李正龙', 1, '审核通过', '2026-11-20 10:00:00', '2026-11-20 10:40:00'),
('宿舍小台灯（可充电）', '三档亮度，USB 充电', 18.50, '生活', 'lamp.jpg', 1002, '王明', 1, '审核通过', '2026-11-21 14:20:00', '2026-11-21 15:00:00'),
('羽毛球拍 两支装 已穿好线', '球拍一对，含手胶', 55.00, '运动', 'racket.jpg', 1002, '王明', 1, '审核通过', '2026-11-21 16:40:00', '2026-11-21 17:05:00'),
('山地自行车 24 寸 带车锁', '骑行两年，刹车灵敏', 240.00, '运动', 'bike.jpg', 1001, '李正龙', 1, '审核通过', '2026-11-22 09:15:00', '2026-11-22 09:50:00'),
('二手机械键盘', '青轴，部分键帽磨损', 60.00, '数码', 'kb.jpg', 1003, '张晓', 0, NULL, '2026-11-24 11:00:00', NULL),
('四级词汇书', '封面有折痕，内页干净', 8.00, '教材', 'word.jpg', 1003, '张晓', 2, '商品信息不符合平台规定', '2026-11-24 11:20:00', '2026-11-24 12:00:00'),
('旧电风扇', '风力偏小，仅限自提', 15.00, '生活', 'fan.jpg', 1002, '王明', 0, NULL, '2026-11-25 15:10:00', NULL);

INSERT INTO `order`(order_no, goods_id, goods_title, buyer_id, buyer_name, seller_id, seller_name, price, status, create_time) VALUES
('SH20261121001', 2, '罗技 M170 无线鼠标', 1002, '王明', 1001, '李正龙', 45.00, 1, '2026-11-21 12:05:00'),
('SH20261122002', 5, '山地自行车 24 寸 带车锁', 1004, '赵敏', 1001, '李正龙', 240.00, 1, '2026-11-22 13:30:00'),
('SH20261123003', 3, '宿舍小台灯（可充电）', 1001, '李正龙', 1002, '王明', 18.50, 0, '2026-11-23 19:45:00');

INSERT INTO report(goods_id, goods_title, reporter_id, reporter_name, reason, detail, status, handle_result, create_time, handle_time) VALUES
(7, '四级词汇书', 1002, '王明', '虚假描述', '实物与描述严重不符，卖家拒退', 1, '举报属实，已下架该商品', '2026-11-24 13:10:00', '2026-11-24 15:00:00'),
(8, '旧电风扇', 1004, '赵敏', '违禁物品', '疑似违规电器，存在安全隐患', 0, NULL, '2026-11-25 16:00:00', NULL),
(6, '二手机械键盘', 1001, '李正龙', '价格异常', '同款新品仅售 79 元，标价偏高', 2, '举报不成立，已驳回', '2026-11-25 18:20:00', '2026-11-25 19:00:00');
