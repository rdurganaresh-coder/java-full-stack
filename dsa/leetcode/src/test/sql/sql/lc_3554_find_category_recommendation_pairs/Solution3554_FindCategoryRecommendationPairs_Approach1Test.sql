-- Test script (MySQL 8) for: Find Category Recommendation Pairs
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_3554_test;
USE lc_3554_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `ProductPurchases`;
CREATE TABLE `ProductPurchases` (`user_id` BIGINT, `product_id` BIGINT, `quantity` BIGINT);
INSERT INTO `ProductPurchases` VALUES ('1', '101', '2');
INSERT INTO `ProductPurchases` VALUES ('1', '102', '1');
INSERT INTO `ProductPurchases` VALUES ('1', '201', '3');
INSERT INTO `ProductPurchases` VALUES ('1', '301', '1');
INSERT INTO `ProductPurchases` VALUES ('2', '101', '1');
INSERT INTO `ProductPurchases` VALUES ('2', '102', '2');
INSERT INTO `ProductPurchases` VALUES ('2', '103', '1');
INSERT INTO `ProductPurchases` VALUES ('2', '201', '5');
INSERT INTO `ProductPurchases` VALUES ('3', '101', '2');
INSERT INTO `ProductPurchases` VALUES ('3', '103', '1');
INSERT INTO `ProductPurchases` VALUES ('3', '301', '4');
INSERT INTO `ProductPurchases` VALUES ('3', '401', '2');
INSERT INTO `ProductPurchases` VALUES ('4', '101', '1');
INSERT INTO `ProductPurchases` VALUES ('4', '201', '3');
INSERT INTO `ProductPurchases` VALUES ('4', '301', '1');
INSERT INTO `ProductPurchases` VALUES ('4', '401', '2');
INSERT INTO `ProductPurchases` VALUES ('5', '102', '2');
INSERT INTO `ProductPurchases` VALUES ('5', '103', '1');
INSERT INTO `ProductPurchases` VALUES ('5', '201', '2');
INSERT INTO `ProductPurchases` VALUES ('5', '202', '3');
DROP TABLE IF EXISTS `ProductInfo`;
CREATE TABLE `ProductInfo` (`product_id` BIGINT, `category` VARCHAR(255), `price` BIGINT);
INSERT INTO `ProductInfo` VALUES ('101', 'Electronics', '100');
INSERT INTO `ProductInfo` VALUES ('102', 'Books', '20');
INSERT INTO `ProductInfo` VALUES ('103', 'Books', '35');
INSERT INTO `ProductInfo` VALUES ('201', 'Clothing', '45');
INSERT INTO `ProductInfo` VALUES ('202', 'Clothing', '60');
INSERT INTO `ProductInfo` VALUES ('301', 'Sports', '75');
INSERT INTO `ProductInfo` VALUES ('401', 'Kitchen', '50');

-- Expected output:
--   category1 | category2 | customer_count
--   Books | Clothing | 3
--   Books | Electronics | 3
--   Clothing | Electronics | 3
--   Electronics | Sports | 3
WITH format_product AS (
	SELECT user_id, category
	FROM ProductPurchases p
	INNER JOIN ProductInfo p1 ON p.product_id = p1.product_id
), main_proccess AS (
	SELECT P.category AS category1, P1.category AS category2, COUNT( DISTINCT P.user_id ) customer_count 
	FROM format_product P INNER JOIN format_product P1 ON P.category < P1.category AND P.user_id = P1.user_id
	GROUP BY P.category, P1.category
	HAVING(COUNT(DISTINCT P.user_id)) > 2
)
SELECT category1, category2,
customer_count
FROM main_proccess M
ORDER BY customer_count DESC, category1, category2;
