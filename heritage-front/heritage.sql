/*
 Navicat Premium Data Transfer

 Source Server         : ceshi
 Source Server Type    : MySQL
 Source Server Version : 80035
 Source Host           : localhost:3306
 Source Schema         : heritage

 Target Server Type    : MySQL
 Target Server Version : 80035
 File Encoding         : 65001

 Date: 27/01/2026 18:19:28
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for heritage
-- ----------------------------
DROP TABLE IF EXISTS `heritage`;
CREATE TABLE `heritage`  (
  `heritage_id` bigint NOT NULL AUTO_INCREMENT COMMENT '非遗项目ID',
  `heritage_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '非遗项目名称',
  `heritage_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '非遗类型(如:传统戏剧、传统美术等)',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '项目描述',
  `province` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '所属省份',
  `city` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '所属城市',
  `district` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '所属区县',
  `status` int NOT NULL DEFAULT 1 COMMENT '状态(0:禁用, 1:启用)',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_delete` int NOT NULL DEFAULT 0 COMMENT '删除标记',
  PRIMARY KEY (`heritage_id`) USING BTREE,
  INDEX `idx_heritage_type`(`heritage_type` ASC) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '非遗项目表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of heritage
-- ----------------------------
INSERT INTO `heritage` VALUES (1, '京剧表演', '传统戏剧', '京剧，又称平剧、京戏等，是中国影响最大的戏曲剧种，分布地以北京为中心，遍及全国各地。', '北京市', '北京市', '东城区', 1, '2025-01-01 00:00:00', '2025-01-01 00:00:00', 0);
INSERT INTO `heritage` VALUES (2, '剪纸艺术', '传统美术', '剪纸是一种用剪刀或刻刀在纸上剪刻花纹，用于装点生活或配合其他民俗活动的民间艺术。', '山西省', '吕梁市', '中阳县', 1, '2025-01-02 00:00:00', '2025-01-02 00:00:00', 0);
INSERT INTO `heritage` VALUES (3, '川剧变脸', '传统戏剧', '川剧变脸是川剧表演的特技之一，用于揭示剧中人物的内心及思想感情的变化，即把不可见、不可感的抽象的情绪和心理状态变成可见、可感的具体形象。', '四川省', '成都市', '锦江区', 1, '2025-01-03 00:00:00', '2025-01-03 00:00:00', 0);
INSERT INTO `heritage` VALUES (4, '太极拳', '传统体育', '太极拳是国家级非物质文化遗产，是以中国传统儒、道哲学中的太极、阴阳辩证理念为核心思想，集颐养性情、强身健体、技击对抗等多种功能为一体的传统拳术。', '河南省', '焦作市', '温县', 1, '2025-01-04 00:00:00', '2025-01-04 00:00:00', 0);
INSERT INTO `heritage` VALUES (5, '青花瓷烧制技艺', '传统技艺', '青花瓷烧制技艺是中国传统制瓷工艺之一，以氧化钴为呈色剂，在瓷胎上绘画，再罩上一层透明釉，经高温还原焰一次烧成，呈现出蓝白相间的花纹。', '江西省', '景德镇市', '昌江区', 1, '2025-01-05 00:00:00', '2025-01-05 00:00:00', 0);
INSERT INTO `heritage` VALUES (6, '中医针灸', '传统医药', '针灸是针法和灸法的总称，是东方医学的重要组成部分之一，是基于中华民族文化和科学传统产生的宝贵遗产。', '北京市', '北京市', '东城区', 1, '2025-01-06 00:00:00', '2025-01-06 00:00:00', 0);
INSERT INTO `heritage` VALUES (7, '评弹', '传统曲艺', '评弹是苏州评话和苏州弹词的总称，是采用吴语徒口讲说表演的传统曲艺说书戏剧形式。', '江苏省', '苏州市', '姑苏区', 1, '2025-01-07 00:00:00', '2025-01-07 00:00:00', 0);
INSERT INTO `heritage` VALUES (8, '皮影戏', '传统戏剧', '皮影戏，又称“影子戏”或“灯影戏”，是一种以兽皮或纸板做成的人物剪影以表演故事的民间戏剧。', '陕西省', '渭南市', '华县', 1, '2025-01-08 00:00:00', '2025-01-08 00:00:00', 0);
INSERT INTO `heritage` VALUES (9, '马头琴制作技艺', '传统技艺', '马头琴是蒙古族的传统乐器，其制作技艺包括选材、制琴身、制琴杆、制琴头、蒙皮、上弦等多个环节。', '内蒙古自治区', '呼和浩特市', '玉泉区', 1, '2025-01-09 00:00:00', '2025-01-09 00:00:00', 0);
INSERT INTO `heritage` VALUES (10, '端午节习俗', '民俗', '端午节是中国传统节日，主要习俗包括吃粽子、赛龙舟、挂艾草、饮雄黄酒等，是为了纪念屈原而设立的节日。', '湖南省', '岳阳市', '汨罗市', 1, '2025-01-10 00:00:00', '2025-01-10 00:00:00', 0);
INSERT INTO `heritage` VALUES (11, '苏绣（更新版）', '传统美术', NULL, NULL, NULL, NULL, 1, '2026-01-25 17:41:55', '2026-01-25 18:08:43', 0);

-- ----------------------------
-- Table structure for heritage_artist
-- ----------------------------
DROP TABLE IF EXISTS `heritage_artist`;
CREATE TABLE `heritage_artist`  (
  `artist_id` bigint NOT NULL AUTO_INCREMENT COMMENT '传承人ID',
  `user_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '关联用户ID(外键)',
  `heritage_id` bigint NOT NULL COMMENT '关联非遗项目ID(外键)',
  `artist_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '传承人姓名',
  `introduction` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '传承人简介',
  `certificate_no` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '证书编号',
  `status` int NOT NULL DEFAULT 1 COMMENT '状态(0:禁用, 1:启用)',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_delete` int NOT NULL DEFAULT 0 COMMENT '删除标记',
  PRIMARY KEY (`artist_id`) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE,
  INDEX `idx_heritage_id`(`heritage_id` ASC) USING BTREE,
  CONSTRAINT `fk_artist_heritage` FOREIGN KEY (`heritage_id`) REFERENCES `heritage` (`heritage_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_artist_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '传承人表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of heritage_artist
-- ----------------------------
INSERT INTO `heritage_artist` VALUES (1, 'd7119b65a1354d068330b6f7194618f9', 1, '李四', '李四是著名的京剧表演艺术家，擅长老生行当，多次获得国家级奖项。', 'ZJ2020001', 1, '2025-02-01 00:00:00', '2026-01-25 17:37:27', 0);
INSERT INTO `heritage_artist` VALUES (2, 'c237f2b07c5a461eaeb1b347b20304e6', 2, '李四（国家级）', '更新后的国家级木雕传承人', 'MD2025001-REV1', 1, '2025-02-02 00:00:00', '2026-01-25 17:24:50', 1);
INSERT INTO `heritage_artist` VALUES (3, 'd7119b65a1354d068330b6f7194618f9', 3, '李四', '李四同时也是川剧变脸的传承人，技艺精湛，深受观众喜爱。', 'ZJ2020003', 1, '2025-02-03 00:00:00', '2025-02-03 00:00:00', 0);
INSERT INTO `heritage_artist` VALUES (4, '2a577a292daa45fbb695c7320103d3b0', 4, '王五', '王五是太极拳的传承人，自幼学习太极拳，已有30多年的习练经验。', 'ZJ2020004', 1, '2025-02-04 00:00:00', '2025-02-04 00:00:00', 0);
INSERT INTO `heritage_artist` VALUES (5, 'd7119b65a1354d068330b6f7194618f9', 5, '李四', '李四在青花瓷烧制技艺方面也有很深的造诣，其作品被多家博物馆收藏。', 'ZJ2020005', 1, '2025-02-05 00:00:00', '2025-02-05 00:00:00', 0);
INSERT INTO `heritage_artist` VALUES (7, 'd7119b65a1354d068330b6f7194618f9', 7, '李四', '李四还精通评弹艺术，能够一人分饰多个角色。', 'ZJ2020007', 1, '2025-02-07 00:00:00', '2025-02-07 00:00:00', 0);
INSERT INTO `heritage_artist` VALUES (8, '2a577a292daa45fbb695c7320103d3b0', 8, '王五', '王五同时也是皮影戏的传承人，其制作的皮影人物形象生动。', 'ZJ2020008', 1, '2025-02-08 00:00:00', '2025-02-08 00:00:00', 0);
INSERT INTO `heritage_artist` VALUES (10, 'd7119b65a1354d068330b6f7194618f9', 10, '李四', '李四致力于传承端午节习俗，每年都会组织相关活动。', 'ZJ2020010', 1, '2025-02-10 00:00:00', '2025-02-10 00:00:00', 0);
INSERT INTO `heritage_artist` VALUES (11, 'c237f2b07c5a461eaeb1b347b20304e6', 2, '李四', '木雕技艺传承人', 'MD2025001', 1, '2026-01-25 17:17:32', '2026-01-25 17:17:32', 0);

-- ----------------------------
-- Table structure for resource
-- ----------------------------
DROP TABLE IF EXISTS `resource`;
CREATE TABLE `resource`  (
  `resource_id` bigint NOT NULL AUTO_INCREMENT COMMENT '资源ID',
  `user_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '上传用户ID(外键)',
  `heritage_id` bigint NOT NULL COMMENT '关联非遗项目ID(外键)',
  `resource_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '资源名称',
  `resource_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '资源类型(如:视频、图片、音频等)',
  `file_extension` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '文件扩展名',
  `file_size` bigint NOT NULL COMMENT '文件大小(字节)',
  `cdn_url` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'CDN访问地址',
  `local_path` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '本地存储路径',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '资源描述',
  `audit_status` int NOT NULL DEFAULT 0 COMMENT '审核状态(0:待审核, 1:审核通过, 2:审核不通过)',
  `share_status` int NOT NULL DEFAULT 1 COMMENT '共享状态(0:不共享, 1:共享)',
  `view_count` int NOT NULL DEFAULT 0 COMMENT '浏览次数',
  `download_count` int NOT NULL DEFAULT 0 COMMENT '下载次数',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_delete` int NOT NULL DEFAULT 0 COMMENT '删除标记',
  PRIMARY KEY (`resource_id`) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE,
  INDEX `idx_heritage_id`(`heritage_id` ASC) USING BTREE,
  INDEX `idx_audit_status`(`audit_status` ASC) USING BTREE,
  INDEX `idx_share_status`(`share_status` ASC) USING BTREE,
  CONSTRAINT `fk_resource_heritage` FOREIGN KEY (`heritage_id`) REFERENCES `heritage` (`heritage_id`) ON DELETE CASCADE ON UPDATE CASCADE,
  CONSTRAINT `fk_resource_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE = InnoDB AUTO_INCREMENT = 14 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '资源表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of resource
-- ----------------------------
INSERT INTO `resource` VALUES (1, 'd7119b65a1354d068330b6f7194618f9', 1, '修改后的京剧视频', '视频', 'mp4', 1024000000, 'http://cdn.example.com/heritage/1/20250301/京剧表演.mp4', '/data/heritage/1/20250301/京剧表演.mp4', '已更新描述', 1, 1, 102, 21, '2025-03-01 00:00:00', '2026-01-25 18:43:53', 0);
INSERT INTO `resource` VALUES (2, 'd7119b65a1354d068330b6f7194618f9', 2, '剪纸艺术.png', '图片', 'png', 500000, 'http://cdn.example.com/heritage/2/20250302/剪纸艺术.png', '/data/heritage/2/20250302/剪纸艺术.png', '精美的剪纸作品', 0, 1, 200, 50, '2025-03-02 00:00:00', '2026-01-25 18:52:00', 0);
INSERT INTO `resource` VALUES (3, 'c237f2b07c5a461eaeb1b347b20304e6', 3, '川剧变脸.mp4', '视频', 'mp4', 800000000, 'http://cdn.example.com/heritage/3/20250303/川剧变脸.mp4', '/data/heritage/3/20250303/川剧变脸.mp4', '川剧变脸精彩表演', 1, 0, 150, 30, '2025-03-03 00:00:00', '2026-01-25 18:43:15', 0);
INSERT INTO `resource` VALUES (4, '2a577a292daa45fbb695c7320103d3b0', 4, '太极拳教学.mp4', '视频', 'mp4', 600000000, 'http://cdn.example.com/heritage/4/20250304/太极拳教学.mp4', '/data/heritage/4/20250304/太极拳教学.mp4', '太极拳基础教学', 1, 1, 300, 80, '2025-03-04 00:00:00', '2025-03-04 00:00:00', 0);
INSERT INTO `resource` VALUES (5, 'd7119b65a1354d068330b6f7194618f9', 5, '青花瓷作品.jpg', '图片', 'jpg', 800000, 'http://cdn.example.com/heritage/5/20250305/青花瓷作品.jpg', '/data/heritage/5/20250305/青花瓷作品.jpg', '精美的青花瓷作品', 1, 1, 250, 60, '2025-03-05 00:00:00', '2025-03-05 00:00:00', 0);
INSERT INTO `resource` VALUES (7, 'd7119b65a1354d068330b6f7194618f9', 7, '评弹表演.mp3', '音频', 'mp3', 100000000, 'http://cdn.example.com/heritage/7/20250307/评弹表演.mp3', '/data/heritage/7/20250307/评弹表演.mp3', '评弹经典选段', 1, 1, 120, 25, '2025-03-07 00:00:00', '2025-03-07 00:00:00', 0);
INSERT INTO `resource` VALUES (8, '2a577a292daa45fbb695c7320103d3b0', 8, '皮影戏表演.mp4', '视频', 'mp4', 700000000, 'http://cdn.example.com/heritage/8/20250308/皮影戏表演.mp4', '/data/heritage/8/20250308/皮影戏表演.mp4', '皮影戏经典剧目', 1, 1, 160, 35, '2025-03-08 00:00:00', '2025-03-08 00:00:00', 0);
INSERT INTO `resource` VALUES (10, 'd7119b65a1354d068330b6f7194618f9', 10, '端午节习俗.docx', '文档', 'docx', 200000, 'http://cdn.example.com/heritage/10/20250310/端午节习俗.docx', '/data/heritage/10/20250310/端午节习俗.docx', '端午节习俗介绍', 1, 1, 80, 10, '2025-03-10 00:00:00', '2025-03-10 00:00:00', 0);
INSERT INTO `resource` VALUES (13, 'd7119b65a1354d068330b6f7194618f9', 1, '新上传京剧视频.mp4', '视频', 'mp4', 104857600, 'http://cdn.example.com/test.mp4', '/data/test.mp4', '测试上传', 0, 1, 0, 0, '2026-01-25 18:17:06', '2026-01-25 18:23:27', 1);

-- ----------------------------
-- Table structure for undo_log
-- ----------------------------
DROP TABLE IF EXISTS `undo_log`;
CREATE TABLE `undo_log`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `branch_id` bigint NOT NULL,
  `xid` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `context` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
  `rollback_info` longblob NOT NULL,
  `log_status` int NOT NULL,
  `log_created` datetime NOT NULL,
  `log_modified` datetime NOT NULL,
  `ext` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `ux_undo_log`(`xid` ASC, `branch_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of undo_log
-- ----------------------------

-- ----------------------------
-- Table structure for users
-- ----------------------------
DROP TABLE IF EXISTS `users`;
CREATE TABLE `users`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户ID',
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户名',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '密码',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '手机号',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
  `real_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '真实姓名',
  `id_card` varchar(18) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '身份证号',
  `status` int NOT NULL DEFAULT 1 COMMENT '状态(0:禁用 1:正常)',
  `role_type` int NOT NULL DEFAULT 0 COMMENT '角色类型(0:普通用户, 1:传承人, 2:管理员)',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '头像URL',
  `last_login_time` datetime NULL DEFAULT NULL COMMENT '最后登录时间',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_delete` int NOT NULL DEFAULT 0 COMMENT '删除标记',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_user_id`(`user_id` ASC) USING BTREE,
  UNIQUE INDEX `uk_username`(`username` ASC) USING BTREE,
  UNIQUE INDEX `uk_phone`(`phone` ASC) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2013181242476158979 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of users
-- ----------------------------
INSERT INTO `users` VALUES (2, 'c237f2b07c5a461eaeb1b347b20304e6', 'zhangsan', '$2a$10$SnjouGQxeuoTUusEfx1RoOwjOlHZst5/FppQC.O/6RUhkV62dZEGW', '13800331034', 'test123@example.com', '张三', '11010119900101123X', 1, 1, 'http://example.com/avatar.jpg', NULL, '2025-02-20 18:06:44', '2026-01-20 15:58:41', 0);
INSERT INTO `users` VALUES (8, 'd7119b65a1354d068330b6f7194618f9', 'lisi', '$2a$12$70bhSjQKrALCraSrh61l7.VwtRFmDhNQfd9a0YBTewMol.mE3KCYa', '13800138001', 'lisi@example.com', '李四', '110101199001011235', 1, 1, 'http://example.com/avatar.jpg', NULL, '2025-02-25 18:12:45', '2026-01-19 16:06:59', 0);
INSERT INTO `users` VALUES (9, '2a577a292daa45fbb695c7320103d3b0', 'wangwu', '$2a$12$N3Mm1qt7N0uKJSv0d5DoFu3tNVNNcvQVItMxtJ7z9GCIHDcQendHe', '19711085124', 'liyaokui0197@gmail.com', '王五', '410526200401290197', 1, 0, 'http://example.com/avatar.jpg', NULL, '2025-02-25 18:21:48', '2026-01-19 16:07:04', 0);
INSERT INTO `users` VALUES (2013175399764467713, '29ef4259fea54c2096dcd1d2470a81aa', 'testuser', '$2a$10$J3vu3p4h1/WC5k7YDTjfB.rXwpcFj9oghaGut4XJZEFgYUX0w9/wa', '13800768001', 'test@example.com', '测试用户', '11010119900101123X', 1, 1, NULL, NULL, '2026-01-19 17:03:13', '2026-01-20 15:43:37', 1);
INSERT INTO `users` VALUES (2013181242476158978, '7f90dd2b76d345a9b7a452824b13318c', 'testuser01', '$2a$10$PrBoFvuEsZ24RN6W0jVQoenKB/Xdg9IUEEXjOLpbh1AtJ0RzGNKfe', '13800338034', 'test@example.com', '测试用户', '11010119900101123X', 1, 1, NULL, NULL, '2026-01-19 17:26:26', '2026-01-19 17:26:26', 0);

SET FOREIGN_KEY_CHECKS = 1;
