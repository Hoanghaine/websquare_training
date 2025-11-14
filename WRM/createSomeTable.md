-- --------------------------------------------------------
-- Host:                         127.0.0.1
-- Server version:               10.5.8-MariaDB - mariadb.org binary distribution
-- Server OS:                    Win64
-- HeidiSQL Version:             12.5.0.6677
-- --------------------------------------------------------

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET NAMES utf8 */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;


-- Dumping database structure for wrm
CREATE DATABASE IF NOT EXISTS `wrm` /*!40100 DEFAULT CHARACTER SET utf8 */;
USE `wrm`;

-- Dumping structure for table wrm.tb_order
CREATE TABLE IF NOT EXISTS `tb_order` (
  `order_cd` varchar(50) NOT NULL,
  `prod_cd` varchar(50) NOT NULL,
  `store_cd` varchar(50) NOT NULL,
  `order_count` int(11) NOT NULL,
  `order_price` int(11) DEFAULT NULL,
  `order_date` varchar(8) NOT NULL,
  PRIMARY KEY (`order_cd`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
-- Dumping data for table wrm.tb_order: ~10 rows (approximately)
INSERT INTO `tb_order` (`order_cd`, `prod_cd`, `store_cd`, `order_count`, `order_price`, `order_date`) VALUES
	('OD0001', 'PR001', 'ST01', 2, 1500, '20240225'),
	('OD0002', 'PR002', 'ST01', 1, 2000, '20240326'),
	('OD0003', 'PR005', 'ST02', 1, 2500, '20240327'),
	('OD0004', 'PR004', 'ST02', 1, 850, '20240228'),
	('OD0005', 'PR002', 'ST01', 1, 2000, '20240328'),
	('OD0006', 'PR003', 'ST02', 1, 1000, '20240328'),
	('OD0007', 'PR004', 'ST02', 5, 850, '20240329'),
	('OD0008', 'PR003', 'ST02', 2, 1000, '20240429'),
	('OD0009', 'PR002', 'ST01', 3, 2000, '20240428'),
	('OD0010', 'PR002', 'ST01', 2, 2000, '20240328');

-- Dumping structure for table wrm.tb_product
CREATE TABLE IF NOT EXISTS `tb_product` (
  `prod_cd` varchar(50) NOT NULL,
  `prod_nm` varchar(50) NOT NULL,
  `prod_price` int(11) NOT NULL DEFAULT 0,
  PRIMARY KEY (`prod_cd`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- Dumping data for table wrm.tb_product: ~8 rows (approximately)
INSERT INTO `tb_product` (`prod_cd`, `prod_nm`, `prod_price`) VALUES
	('PR001', 'Macbook pro M1', 1500),
	('PR002', 'Macbook pro M2', 2000),
	('PR003', 'DELL Vostro', 1000),
	('PR004', 'DELL Inspiron', 850),
	('PR005', 'DELL gaming', 2500),
	('PR006', 'ASUS vivobook', 980),
	('PR007', 'ASUS zenbook', 1200),
	('PR008', 'HP probook', 890);

-- Dumping structure for table wrm.tb_store
CREATE TABLE IF NOT EXISTS `tb_store` (
  `store_cd` varchar(50) NOT NULL,
  `store_nm` varchar(250) NOT NULL,
  PRIMARY KEY (`store_cd`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- Dumping data for table wrm.tb_store: ~4 rows (approximately)
INSERT INTO `tb_store` (`store_cd`, `store_nm`) VALUES
	('ST01', 'Mac Store'),
	('ST02', 'Dell Store'),
	('ST03', 'Asus store'),
	('ST04', 'HP store'),
	('ST05', 'MSI store');

-- Dumping structure for table wrm.tb_store_house
CREATE TABLE IF NOT EXISTS `tb_store_house` (
  `store_cd` varchar(50) NOT NULL,
  `prod_cd` varchar(50) NOT NULL DEFAULT '',
  `store_count` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- Dumping data for table wrm.tb_store_house: ~8 rows (approximately)
INSERT INTO `tb_store_house` (`store_cd`, `prod_cd`, `store_count`) VALUES
	('ST01', 'PR001', 30),
	('ST01', 'PR002', 10),
	('ST02', 'PR003', 22),
	('ST02', 'PR005', 54),
	('ST02', 'PR004', 23),
	('ST03', 'PR006', 15),
	('ST03', 'PR007', 23),
	('ST04', 'PR008', 12);

-- Dumping structure for table wrm.tb_user
CREATE TABLE IF NOT EXISTS `tb_user` (
  `user_id` varchar(50) NOT NULL,
  `user_nm` varchar(50) NOT NULL,
  `password` varchar(32) NOT NULL,
  `store_cd` varchar(50) NOT NULL,
  PRIMARY KEY (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- Dumping data for table wrm.tb_user: ~6 rows (approximately)
INSERT INTO `tb_user` (`user_id`, `user_nm`, `password`, `store_cd`) VALUES
	('USER001', 'User Mac Store ', '1234', 'ST01'),
	('USER002', 'User Dell Store ', '1234', 'ST02'),
	('USER003', 'User Asus Store ', '1234', 'ST03'),
	('USER004', 'User HP Store ', '1234', 'ST04'),
	('USER005', 'User MSI Store ', '1234', 'ST05'),
	('USER006', 'Admin', '1234', 'All');

/*!40103 SET TIME_ZONE=IFNULL(@OLD_TIME_ZONE, 'system') */;
/*!40101 SET SQL_MODE=IFNULL(@OLD_SQL_MODE, '') */;
/*!40014 SET FOREIGN_KEY_CHECKS=IFNULL(@OLD_FOREIGN_KEY_CHECKS, 1) */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40111 SET SQL_NOTES=IFNULL(@OLD_SQL_NOTES, 1) */;
