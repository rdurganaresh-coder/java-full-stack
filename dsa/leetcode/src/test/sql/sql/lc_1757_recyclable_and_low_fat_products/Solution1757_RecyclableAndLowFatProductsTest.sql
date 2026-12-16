-- Test script (MySQL 8) for: Recyclable and Low Fat Products
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_1757_test;
USE lc_1757_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Products`;
CREATE TABLE `Products` (`product_id` BIGINT, `low_fats` VARCHAR(255), `recyclable` VARCHAR(255));
INSERT INTO `Products` VALUES ('0', 'Y', 'N');
INSERT INTO `Products` VALUES ('1', 'Y', 'Y');
INSERT INTO `Products` VALUES ('2', 'N', 'Y');
INSERT INTO `Products` VALUES ('3', 'Y', 'Y');
INSERT INTO `Products` VALUES ('4', 'N', 'N');

-- Expected output:
--   product_id
--   1
--   3
SELECT product_id
FROM Products
WHERE low_fats = "Y" AND recyclable = "Y";
