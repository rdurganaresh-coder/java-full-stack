-- Test script (MySQL 8) for: Average Selling Price
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_1251_test;
USE lc_1251_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Prices`;
CREATE TABLE `Prices` (`product_id` BIGINT, `start_date` DATE, `end_date` DATE, `price` BIGINT);
INSERT INTO `Prices` VALUES ('1', '2019-02-17', '2019-02-28', '5');
INSERT INTO `Prices` VALUES ('1', '2019-03-01', '2019-03-22', '20');
INSERT INTO `Prices` VALUES ('2', '2019-02-01', '2019-02-20', '15');
INSERT INTO `Prices` VALUES ('2', '2019-02-21', '2019-03-31', '30');
DROP TABLE IF EXISTS `UnitsSold`;
CREATE TABLE `UnitsSold` (`product_id` BIGINT, `purchase_date` DATE, `units` BIGINT);
INSERT INTO `UnitsSold` VALUES ('1', '2019-02-25', '100');
INSERT INTO `UnitsSold` VALUES ('1', '2019-03-01', '15');
INSERT INTO `UnitsSold` VALUES ('2', '2019-02-10', '200');
INSERT INTO `UnitsSold` VALUES ('2', '2019-03-22', '30');

-- Expected output:
--   product_id | average_price
--   1 | 6.96
--   2 | 16.96
SELECT p.product_id,IFNULL(ROUND(SUM(u.units * p.price) / SUM(u.units), 2), 0) AS average_price
FROM Prices p
LEFT JOIN UnitsSold u
ON p.product_id = u.product_id 
AND u.purchase_date BETWEEN p.start_date AND p.end_date
GROUP BY p.product_id;
