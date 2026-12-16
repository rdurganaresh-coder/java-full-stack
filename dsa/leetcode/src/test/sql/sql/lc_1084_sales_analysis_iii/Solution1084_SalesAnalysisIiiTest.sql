-- Test script (MySQL 8) for: Sales Analysis III
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_1084_test;
USE lc_1084_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Product`;
CREATE TABLE `Product` (`product_id` BIGINT, `product_name` VARCHAR(255), `unit_price` BIGINT);
INSERT INTO `Product` VALUES ('1', 'S8', '1000');
INSERT INTO `Product` VALUES ('2', 'G4', '800');
INSERT INTO `Product` VALUES ('3', 'iPhone', '1400');
DROP TABLE IF EXISTS `Sales`;
CREATE TABLE `Sales` (`seller_id` BIGINT, `product_id` BIGINT, `buyer_id` BIGINT, `sale_date` DATE, `quantity` BIGINT, `price` BIGINT);
INSERT INTO `Sales` VALUES ('1', '1', '1', '2019-01-21', '2', '2000');
INSERT INTO `Sales` VALUES ('1', '2', '2', '2019-02-17', '1', '800');
INSERT INTO `Sales` VALUES ('2', '2', '3', '2019-06-02', '1', '800');
INSERT INTO `Sales` VALUES ('3', '3', '4', '2019-05-13', '2', '2800');

-- Expected output:
--   product_id | product_name
--   1 | S8
SELECT p.product_id ,p.product_name
FROM product p
JOIN sales s
    ON p.product_id=s.product_id
GROUP BY p.product_id,p.product_name
HAVING MIN(s.sale_date)>= '2019-01-01'
    AND MAX(s.sale_date)<= '2019-03-31';
