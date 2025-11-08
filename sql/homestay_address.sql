/*
SQLyog Trial v13.1.8 (64 bit)
MySQL - 8.0.17 : Database - homestay_address
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`homestay_address` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `homestay_address`;

/*Table structure for table `h_file` */

DROP TABLE IF EXISTS `h_file`;

CREATE TABLE `h_file` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '文件ID',
  `uuid` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '上传文件的UUID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '服务器存储的文件名',
  `type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '文件分类',
  `path` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '文件地址',
  `size` bigint(20) DEFAULT NULL COMMENT '文件大小，单位：B',
  `format_size` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '格式化文件大小',
  `create_time` datetime DEFAULT NULL COMMENT '上传时间',
  `user_id` int(11) DEFAULT NULL COMMENT '上传者的user_id',
  `username` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci DEFAULT NULL COMMENT '上传者的用户名',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=77 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC;

/*Data for the table `h_file` */

insert  into `h_file`(`id`,`uuid`,`name`,`type`,`path`,`size`,`format_size`,`create_time`,`user_id`,`username`) values 
(76,'e010946eda3446539361d672c25c9d76','e010946eda3446539361d672c25c9d76_tou01.jpg','image/jpeg','http://localhost:8091/files/e010946eda3446539361d672c25c9d76',53844,'52.58 KB','2025-11-06 17:26:09',NULL,'未知,未获取到userId');

/*Table structure for table `h_log` */

DROP TABLE IF EXISTS `h_log`;

CREATE TABLE `h_log` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'logId',
  `operation` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '操作模块名',
  `method` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '操作方法',
  `uri` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '操作路径',
  `ip` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '操作者IP',
  `params` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '参数',
  `operator_id` int(11) DEFAULT NULL COMMENT '操作者ID',
  `operator_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '操作者用户名',
  `use_time` decimal(10,3) DEFAULT NULL COMMENT '使用时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `status` int(11) DEFAULT '0' COMMENT '操作结果：0成功，1失败',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=317 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC;

/*Data for the table `h_log` */

insert  into `h_log`(`id`,`operation`,`method`,`uri`,`ip`,`params`,`operator_id`,`operator_name`,`use_time`,`create_time`,`status`) values 
(304,'user login','com.homestay.homestay.controller.SysUserController.admin()','/sys/user/login','127.0.0.1','{\"password\":\"admin\",\"username\":\"admin\"}',10001,'admin',0.020,'2025-11-06 17:14:46',0),
(305,'user login','com.homestay.homestay.controller.SysUserController.admin()','/sys/user/login','127.0.0.1','{\"password\":\"admin\",\"username\":\"admin\"}',10001,'admin',0.022,'2025-11-06 17:22:02',0),
(306,'user login','com.homestay.homestay.controller.SysUserController.admin()','/sys/user/login','127.0.0.1','{\"password\":\"admin\",\"username\":\"admin\"}',10001,'admin',0.023,'2025-11-06 17:26:14',0),
(307,'user login','com.homestay.homestay.controller.SysUserController.admin()','/sys/user/login','127.0.0.1','{\"password\":\"admin\",\"username\":\"admin\"}',10001,'admin',4.544,'2025-11-07 09:58:52',0),
(308,'user login','com.homestay.homestay.controller.SysUserController.admin()','/sys/user/login','127.0.0.1','{\"password\":\"admin\",\"username\":\"admin\"}',10001,'admin',0.052,'2025-11-07 09:59:02',0),
(309,'user login','com.homestay.homestay.controller.SysUserController.admin()','/sys/user/login','127.0.0.1','{\"password\":\"admin\",\"username\":\"admin\"}',10001,'admin',0.047,'2025-11-07 10:20:16',0),
(310,'user login','com.homestay.homestay.controller.SysUserController.admin()','/sys/user/login','127.0.0.1','{\"password\":\"admin\",\"username\":\"admin\"}',10001,'admin',0.054,'2025-11-07 10:41:12',0),
(311,'user login','com.homestay.homestay.controller.SysUserController.admin()','/sys/user/login','127.0.0.1','{\"password\":\"admin\",\"username\":\"admin\"}',10001,'admin',0.057,'2025-11-07 13:35:14',0),
(312,'user login','com.homestay.homestay.controller.SysUserController.admin()','/sys/user/login','127.0.0.1','{\"password\":\"admin\",\"username\":\"admin\"}',10001,'admin',3.595,'2025-11-07 13:44:13',0),
(313,'user login','com.homestay.homestay.controller.SysUserController.admin()','/sys/user/login','127.0.0.1','{\"password\":\"admin\",\"username\":\"admin\"}',10001,'admin',0.036,'2025-11-07 13:47:35',0),
(314,'user login','com.homestay.homestay.controller.SysUserController.admin()','/sys/user/login','127.0.0.1','{\"password\":\"admin\",\"username\":\"admin\"}',10001,'admin',4.261,'2025-11-08 14:41:04',0),
(315,'user login','com.homestay.homestay.controller.SysUserController.admin()','/sys/user/login','127.0.0.1','{\"password\":\"admin\",\"username\":\"admin\"}',10001,'admin',0.051,'2025-11-08 14:41:18',0),
(316,'user login','com.homestay.homestay.controller.SysUserController.admin()','/sys/user/login','127.0.0.1','{\"password\":\"admin\",\"username\":\"admin\"}',10001,'admin',0.044,'2025-11-08 14:59:40',0);

/*Table structure for table `h_menu` */

DROP TABLE IF EXISTS `h_menu`;

CREATE TABLE `h_menu` (
  `menu_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '菜单主键ID',
  `status` int(11) DEFAULT '0' COMMENT '状态：0启用，1禁用',
  `menu_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '菜单名称',
  `menu_icon` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT '#' COMMENT '菜单图标',
  `parent_id` bigint(20) DEFAULT '0' COMMENT '父菜单ID',
  `order_num` int(11) DEFAULT '0' COMMENT '显示顺序',
  `menu_url` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT '' COMMENT '路由地址',
  `component` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '组件路径',
  `menu_type` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT '' COMMENT '菜单类型（M目录 C菜单 F按钮）',
  `perms` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT '' COMMENT '权限标识',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`menu_id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=59 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;

/*Data for the table `h_menu` */

insert  into `h_menu`(`menu_id`,`status`,`menu_name`,`menu_icon`,`parent_id`,`order_num`,`menu_url`,`component`,`menu_type`,`perms`,`create_time`,`update_time`,`remark`) values 
(1,0,'首页','Promotion',0,1,'/index','','M','','2024-07-23 10:48:57','2024-07-24 10:55:42',''),
(2,0,'通讯录管理','Menu',0,2,'','','M','','2024-07-23 10:59:41','2025-11-06 17:13:06',''),
(3,0,'常规管理','Postcard',0,3,'','','M','system:user:list','2024-07-23 12:48:57','2024-07-24 10:55:50',''),
(4,0,'所有人通讯录管理','Avatar',2,1,'/user','','C','system:role:list','2024-07-23 10:48:57','2025-11-07 13:33:33',''),
(6,0,'个人信息','Avatar',3,1,'/userInfo','bsns/Department','C','','2024-07-23 10:55:38','2024-07-23 10:55:58',''),
(23,0,'系统设置','Tools',0,4,'/sys',NULL,'M','','2024-07-24 09:56:06',NULL,NULL),
(24,0,'菜单管理','Operation',23,1,'/sys/menu',NULL,'C','','2024-07-24 10:48:57',NULL,NULL),
(41,0,'角色管理','User',23,2,'/sys/role',NULL,'C','','2024-07-24 10:56:14',NULL,NULL),
(42,0,'日志管理','Calendar',23,3,'/sys/log',NULL,'C','','2024-07-24 10:56:31',NULL,NULL),
(43,0,'文件管理','Files',23,4,'/sys/file',NULL,'C','','2024-07-24 10:56:26',NULL,NULL),
(44,0,'管理员管理','Avatar',2,2,'/sys/user/admin',NULL,'C','','2024-07-24 10:56:35',NULL,NULL),
(45,0,'朋友通讯录管理','Avatar',2,3,'/sys/user/staff',NULL,'C','','2024-07-24 10:48:57','2025-11-06 17:21:57',NULL);

/*Table structure for table `h_role` */

DROP TABLE IF EXISTS `h_role`;

CREATE TABLE `h_role` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '角色主键ID',
  `status` int(11) DEFAULT '0' COMMENT '状态：0启用，1禁用',
  `name` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '角色名称',
  `code` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '角色权限字符串',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;

/*Data for the table `h_role` */

insert  into `h_role`(`id`,`status`,`name`,`code`,`create_time`,`update_time`,`remark`) values 
(1,0,'超级管理员','admin','2024-07-24 11:01:10','2025-11-06 17:21:26','拥有系统\r\n最高权限'),
(2,0,'员工','common','2024-07-24 10:58:17','2025-11-06 17:21:31','员工'),
(3,0,'测试角色','test','2024-07-23 11:03:22','2025-11-06 17:21:33','测试角色');

/*Table structure for table `h_role_menu` */

DROP TABLE IF EXISTS `h_role_menu`;

CREATE TABLE `h_role_menu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '角色菜单主键ID',
  `role_id` bigint(20) DEFAULT NULL COMMENT '角色ID',
  `menu_id` bigint(20) DEFAULT NULL COMMENT '菜单ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=556 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;

/*Data for the table `h_role_menu` */

insert  into `h_role_menu`(`id`,`role_id`,`menu_id`) values 
(276,3,41),
(362,3,6),
(365,3,3),
(530,1,2),
(532,1,44),
(534,1,3),
(535,1,6),
(536,1,23),
(537,1,24),
(538,1,41),
(539,1,42),
(540,1,43),
(541,2,2),
(543,2,44),
(545,2,3),
(546,2,6),
(547,2,23),
(548,2,24),
(549,2,41),
(550,2,42),
(551,2,43),
(552,1,45),
(553,2,45),
(554,1,4),
(555,2,4);

/*Table structure for table `h_sys_user` */

DROP TABLE IF EXISTS `h_sys_user`;

CREATE TABLE `h_sys_user` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `role` int(11) NOT NULL DEFAULT '1' COMMENT '权限id',
  `status` int(11) DEFAULT '0' COMMENT '帐号状态（0正常 1停用）',
  `username` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户名',
  `password` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '密码',
  `real_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '真实姓名',
  `id_card` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '身份证号码',
  `gender` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '性别',
  `email` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT '' COMMENT '用户邮箱',
  `phonenumber` varchar(11) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT '' COMMENT '手机号码',
  `address` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '地址',
  `avatar` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT 'default.jpg' COMMENT '用户头像',
  `login_date` datetime DEFAULT NULL COMMENT '最后登录时间',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '最后更新时间',
  `remark` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=10034 DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;

/*Data for the table `h_sys_user` */

insert  into `h_sys_user`(`id`,`role`,`status`,`username`,`password`,`real_name`,`id_card`,`gender`,`email`,`phonenumber`,`address`,`avatar`,`login_date`,`create_time`,`update_time`,`remark`) values 
(10001,1,0,'admin','admin','李智融','66666666666666666','男','3447703380@qq.com','19313051639','南京市xxx街道','http://localhost:8091/files/e010946eda3446539361d672c25c9d76','2025-11-08 14:59:40','2024-07-22 22:00:39','2025-11-07 13:47:25','ok'),
(10024,1,1,'test2','test2','莫立诚','269736200101156825','男','11111111@yahoo.com','1234657678','南京市xxx街道','http://localhost:8091/files/88bcaebd72424b338747b044b8fa0cde',NULL,'2024-07-22 09:43:01','2024-07-23 09:44:42','南京市xxx街道'),
(10027,3,0,'123','123456','张小二','000000000','女','495824@qq.com','17490583456','南京市xxx街道','http://localhost:8091/files/88bcaebd72424b338747b044b8fa0cde',NULL,'2024-07-22 09:43:11','2024-07-23 09:47:51','测试员工'),
(10031,2,0,'test4','123456','店长1','66666666666666','男','458914518@163.com','1478999009','南京市xxx街道','default.jpg','2024-07-24 09:46:39','2024-07-23 09:43:15','2024-07-23 09:47:21','优秀员工'),
(10033,2,0,'test6','1234567','覃聪健','885645200902162590','女','Sheridan_Ratke15@gmail.com','15636084794','南京市xxx街道','default.jpg',NULL,'2024-07-24 09:43:31','2024-07-23 09:47:29','优秀员工');

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
