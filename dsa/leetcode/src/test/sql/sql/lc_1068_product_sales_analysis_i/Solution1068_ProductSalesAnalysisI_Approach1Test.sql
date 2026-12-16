-- Test script (MySQL 8) for: Product Sales Analysis I
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_1068_test;
USE lc_1068_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Sales`;
CREATE TABLE `Sales` (`sale_id` BIGINT, `product_id` BIGINT, `year` BIGINT, `quantity` BIGINT, `price` BIGINT);
INSERT INTO `Sales` VALUES ('1', '100', '2008', '10', '5000');
INSERT INTO `Sales` VALUES ('2', '100', '2009', '12', '5000');
INSERT INTO `Sales` VALUES ('7', '200', '2011', '15', '9000');
DROP TABLE IF EXISTS `Product`;
CREATE TABLE `Product` (`product_id` BIGINT, `product_name` VARCHAR(255));
INSERT INTO `Product` VALUES ('100', 'Nokia');
INSERT INTO `Product` VALUES ('200', 'Apple');
INSERT INTO `Product` VALUES ('300', 'Samsung');

-- Expected output:
--   product_name | year | price
--   Nokia | 2008 | 5000
--   Nokia | 2009 | 5000
--   Apple | 2011 | 9000
SELECT product_name, year,  price
FROM Sales
LEFT JOIN Product
ON Sales.product_id = Product.product_id;
