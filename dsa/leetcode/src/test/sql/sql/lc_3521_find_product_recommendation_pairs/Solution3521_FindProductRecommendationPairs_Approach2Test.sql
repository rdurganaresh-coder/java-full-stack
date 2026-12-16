-- Test script (MySQL 8) for: Find Product Recommendation Pairs
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_3521_test;
USE lc_3521_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `ProductPurchases`;
CREATE TABLE `ProductPurchases` (`user_id` BIGINT, `product_id` BIGINT, `quantity` BIGINT);
INSERT INTO `ProductPurchases` VALUES ('1', '101', '2');
INSERT INTO `ProductPurchases` VALUES ('1', '102', '1');
INSERT INTO `ProductPurchases` VALUES ('1', '103', '3');
INSERT INTO `ProductPurchases` VALUES ('2', '101', '1');
INSERT INTO `ProductPurchases` VALUES ('2', '102', '5');
INSERT INTO `ProductPurchases` VALUES ('2', '104', '1');
INSERT INTO `ProductPurchases` VALUES ('3', '101', '2');
INSERT INTO `ProductPurchases` VALUES ('3', '103', '1');
INSERT INTO `ProductPurchases` VALUES ('3', '105', '4');
INSERT INTO `ProductPurchases` VALUES ('4', '101', '1');
INSERT INTO `ProductPurchases` VALUES ('4', '102', '1');
INSERT INTO `ProductPurchases` VALUES ('4', '103', '2');
INSERT INTO `ProductPurchases` VALUES ('4', '104', '3');
INSERT INTO `ProductPurchases` VALUES ('5', '102', '2');
INSERT INTO `ProductPurchases` VALUES ('5', '104', '1');
DROP TABLE IF EXISTS `ProductInfo`;
CREATE TABLE `ProductInfo` (`product_id` BIGINT, `category` VARCHAR(255), `price` BIGINT);
INSERT INTO `ProductInfo` VALUES ('101', 'Electronics', '100');
INSERT INTO `ProductInfo` VALUES ('102', 'Books', '20');
INSERT INTO `ProductInfo` VALUES ('103', 'Clothing', '35');
INSERT INTO `ProductInfo` VALUES ('104', 'Kitchen', '50');
INSERT INTO `ProductInfo` VALUES ('105', 'Sports', '75');

-- Expected output:
--   product1_id | product2_id | product1_category | product2_category | customer_count
--   101 | 102 | Electronics | Books | 3
--   101 | 103 | Electronics | Clothing | 3
--   102 | 104 | Books | Kitchen | 3
SELECT 
    p1.product_id AS product1_id,
    p2.product_id AS product2_id,
    i1.category   AS product1_category,
    i2.category   AS product2_category,
    COUNT(DISTINCT p1.user_id) AS customer_count
FROM ProductPurchases p1
JOIN ProductPurchases p2
    ON p1.user_id = p2.user_id
   AND p1.product_id < p2.product_id
JOIN ProductInfo i1 
    ON p1.product_id = i1.product_id
JOIN ProductInfo i2 
    ON p2.product_id = i2.product_id
GROUP BY p1.product_id, p2.product_id, i1.category, i2.category
HAVING COUNT(DISTINCT p1.user_id) >= 3
ORDER BY customer_count DESC, product1_id ASC, product2_id ASC;
