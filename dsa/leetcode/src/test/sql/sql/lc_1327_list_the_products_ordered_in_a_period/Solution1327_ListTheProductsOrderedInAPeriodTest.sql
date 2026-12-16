-- Test script (MySQL 8) for: List the Products Ordered in a Period
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_1327_test;
USE lc_1327_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Products`;
CREATE TABLE `Products` (`product_id` BIGINT, `product_name` VARCHAR(255), `product_category` VARCHAR(255));
INSERT INTO `Products` VALUES ('1', 'Leetcode Solutions', 'Book');
INSERT INTO `Products` VALUES ('2', 'Jewels of Stringology', 'Book');
INSERT INTO `Products` VALUES ('3', 'HP', 'Laptop');
INSERT INTO `Products` VALUES ('4', 'Lenovo', 'Laptop');
INSERT INTO `Products` VALUES ('5', 'Leetcode Kit', 'T-shirt');
DROP TABLE IF EXISTS `Orders`;
CREATE TABLE `Orders` (`product_id` BIGINT, `order_date` DATE, `unit` BIGINT);
INSERT INTO `Orders` VALUES ('1', '2020-02-05', '60');
INSERT INTO `Orders` VALUES ('1', '2020-02-10', '70');
INSERT INTO `Orders` VALUES ('2', '2020-01-18', '30');
INSERT INTO `Orders` VALUES ('2', '2020-02-11', '80');
INSERT INTO `Orders` VALUES ('3', '2020-02-17', '2');
INSERT INTO `Orders` VALUES ('3', '2020-02-24', '3');
INSERT INTO `Orders` VALUES ('4', '2020-03-01', '20');
INSERT INTO `Orders` VALUES ('4', '2020-03-04', '30');
INSERT INTO `Orders` VALUES ('4', '2020-03-04', '60');
INSERT INTO `Orders` VALUES ('5', '2020-02-25', '50');
INSERT INTO `Orders` VALUES ('5', '2020-02-27', '50');
INSERT INTO `Orders` VALUES ('5', '2020-03-01', '50');

-- Expected output:
--   product_name | unit
--   Leetcode Solutions | 130
--   Leetcode Kit | 100
SELECT product_name, SUM(unit) AS unit  FROM Products AS P
INNER JOIN Orders AS O
ON O.product_id = P.product_id
WHERE order_date LIKE '2020-02-%'
GROUP BY O.product_id
HAVING SUM(unit) >= 100;
