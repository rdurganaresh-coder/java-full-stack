-- Test script (MySQL 8) for: Customers Who Bought All Products
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_1045_test;
USE lc_1045_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Customer`;
CREATE TABLE `Customer` (`customer_id` BIGINT, `product_key` BIGINT);
INSERT INTO `Customer` VALUES ('1', '5');
INSERT INTO `Customer` VALUES ('2', '6');
INSERT INTO `Customer` VALUES ('3', '5');
INSERT INTO `Customer` VALUES ('3', '6');
INSERT INTO `Customer` VALUES ('1', '6');
DROP TABLE IF EXISTS `Product`;
CREATE TABLE `Product` (`product_key` BIGINT);
INSERT INTO `Product` VALUES ('5');
INSERT INTO `Product` VALUES ('6');

-- Expected output:
--   customer_id
--   1
--   3
select customer_id
from Customer
group by customer_id
having count(distinct product_key) = (select count(product_key) from Product);
