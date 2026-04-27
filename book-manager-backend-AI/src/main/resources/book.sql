/*
SQLyog Ultimate v13.1.1 (64 bit)
MySQL - 8.0.43 : Database - book_manager
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`book_manager` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;

USE `book_manager`;

/*Table structure for table `book` */

DROP TABLE IF EXISTS `book`;

CREATE TABLE `book` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '图书ID',
  `title` varchar(100) NOT NULL COMMENT '书名',
  `author` varchar(100) DEFAULT NULL COMMENT '作者',
  `isbn` varchar(20) DEFAULT NULL COMMENT 'ISBN号（唯一）',
  `category_id` bigint DEFAULT NULL COMMENT '所属分类ID，关联category表',
  `stock` int DEFAULT '1' COMMENT '库存数量',
  `description` text,
  `cover_url` varchar(255) DEFAULT NULL COMMENT '封面图片URL',
  `published_date` date DEFAULT NULL COMMENT '出版日期',
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `isbn` (`isbn`),
  KEY `category_id` (`category_id`),
  CONSTRAINT `book_ibfk_1` FOREIGN KEY (`category_id`) REFERENCES `category` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='图书表';

/*Data for the table `book` */

insert  into `book`(`id`,`title`,`author`,`isbn`,`category_id`,`stock`,`description`,`cover_url`,`published_date`,`created_at`) values 
(2,'深入理解Java虚拟机（第3版）','周志明','9787121345678',1,8,'最新修订版，新增ZGC、JDK 17+特性。','https://example.com/cover/java_vm_3rd.jpg','2022-07-01','2026-04-27 16:11:20'),
(4,'Spring Boot 实战','Craig Walls','9787115481234',2,3,'Spring Boot 开发实战指南，涵盖自动配置、微服务等。','https://example.com/cover/springboot.jpg','2020-06-15','2026-04-27 16:28:23'),
(5,'Deep Learning','Ian Goodfellow','9780262035613',2,2,'深度学习领域的圣经。','https://example.com/cover/deeplearning.jpg','2016-11-18','2026-04-27 16:28:48'),
(6,'深入理解Java虚拟机','周志明','9787121345679',1,5,'全面解析Java虚拟机底层原理与调优实践的经典著作。','https://example.com/cover.jpg','2019-09-01','2026-04-27 17:15:33');

/*Table structure for table `borrow_record` */

DROP TABLE IF EXISTS `borrow_record`;

CREATE TABLE `borrow_record` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '借阅记录ID',
  `user_id` bigint NOT NULL COMMENT '用户ID，关联user表',
  `book_id` bigint NOT NULL COMMENT '图书ID，关联book表',
  `borrow_date` datetime NOT NULL COMMENT '借书日期',
  `due_date` datetime NOT NULL COMMENT '应还日期',
  `return_date` datetime DEFAULT NULL COMMENT '实际归还日期（未归还时为NULL）',
  `status` enum('BORROWED','RETURNED','OVERDUE') DEFAULT 'BORROWED' COMMENT '借阅状态：BORROWED-借出中，RETURNED-已归还，OVERDUE-已逾期',
  PRIMARY KEY (`id`),
  KEY `FKblllbxv8r2dt3j07c3hgdruqi` (`book_id`),
  KEY `FK6d4j6a6du7mf15xgki6ui15ai` (`user_id`),
  CONSTRAINT `FK6d4j6a6du7mf15xgki6ui15ai` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`),
  CONSTRAINT `FKblllbxv8r2dt3j07c3hgdruqi` FOREIGN KEY (`book_id`) REFERENCES `book` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='借阅记录表';

/*Data for the table `borrow_record` */

/*Table structure for table `category` */

DROP TABLE IF EXISTS `category`;

CREATE TABLE `category` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '分类ID',
  `name` varchar(50) NOT NULL COMMENT '分类名称',
  `description` varchar(200) DEFAULT NULL COMMENT '分类描述',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='图书分类表';

/*Data for the table `category` */

insert  into `category`(`id`,`name`,`description`) values 
(1,'编程','计算机编程类图书'),
(2,'人工智能','AI、机器学习、深度学习相关图书');

/*Table structure for table `users` */

DROP TABLE IF EXISTS `users`;

CREATE TABLE `users` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `username` varchar(50) NOT NULL COMMENT '用户名，唯一',
  `password` varchar(255) NOT NULL COMMENT '密码（加密存储）',
  `role` enum('ADMIN','READER') NOT NULL COMMENT '角色：ADMIN-管理员，READER-读者',
  `email` varchar(100) DEFAULT NULL COMMENT '电子邮箱',
  `created_at` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户表';

/*Data for the table `users` */

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
