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
WITH filter_first AS (
	SELECT product_id, count(user_id) total_bought
	FROM ProductPurchases
	GROUP BY product_id
	HAVING count(user_id) > 2
), main_proccess AS (
	SELECT P.product_id AS product1_id, P1.product_id AS product2_id, COUNT( DISTINCT P.user_id ) customer_count 
	FROM ProductPurchases P INNER JOIN ProductPurchases P1 ON P.product_id < P1.product_id AND P.user_id = P1.user_id
	AND EXISTS (
		SELECT 1 FROM filter_first C WHERE P.product_id = C.product_id 
	)
	AND EXISTS (
		SELECT 1 FROM filter_first C WHERE P1.product_id = C.product_id
	)
	GROUP BY P.product_id, P1.product_id
	HAVING(COUNT(DISTINCT P.user_id)) > 2
)
SELECT product1_id, product2_id,
(SELECT category FROM ProductInfo P WHERE P.product_id = M.product1_id) AS product1_category,
(SELECT category FROM ProductInfo P WHERE P.product_id = M.product2_id) AS product2_category,
customer_count
FROM main_proccess M
ORDER BY customer_count DESC, product1_id, product2_id;
