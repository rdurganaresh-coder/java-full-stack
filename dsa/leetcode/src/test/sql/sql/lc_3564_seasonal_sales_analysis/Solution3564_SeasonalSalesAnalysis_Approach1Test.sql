-- Test script (MySQL 8) for: Seasonal Sales Analysis
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_3564_test;
USE lc_3564_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `sales`;
CREATE TABLE `sales` (`sale_id` BIGINT, `product_id` BIGINT, `sale_date` DATE, `quantity` BIGINT, `price` DECIMAL(20,5));
INSERT INTO `sales` VALUES ('1', '1', '2023-01-15', '5', '10.00');
INSERT INTO `sales` VALUES ('2', '2', '2023-01-20', '4', '15.00');
INSERT INTO `sales` VALUES ('3', '3', '2023-03-10', '3', '18.00');
INSERT INTO `sales` VALUES ('4', '4', '2023-04-05', '1', '20.00');
INSERT INTO `sales` VALUES ('5', '1', '2023-05-20', '2', '10.00');
INSERT INTO `sales` VALUES ('6', '2', '2023-06-12', '4', '15.00');
INSERT INTO `sales` VALUES ('7', '5', '2023-06-15', '5', '12.00');
INSERT INTO `sales` VALUES ('8', '3', '2023-07-24', '2', '18.00');
INSERT INTO `sales` VALUES ('9', '4', '2023-08-01', '5', '20.00');
INSERT INTO `sales` VALUES ('10', '5', '2023-09-03', '3', '12.00');
INSERT INTO `sales` VALUES ('11', '1', '2023-09-25', '6', '10.00');
INSERT INTO `sales` VALUES ('12', '2', '2023-11-10', '4', '15.00');
INSERT INTO `sales` VALUES ('13', '3', '2023-12-05', '6', '18.00');
INSERT INTO `sales` VALUES ('14', '4', '2023-12-22', '3', '20.00');
INSERT INTO `sales` VALUES ('15', '5', '2024-02-14', '2', '12.00');
DROP TABLE IF EXISTS `products`;
CREATE TABLE `products` (`product_id` BIGINT, `product_name` VARCHAR(255), `category` VARCHAR(255));
INSERT INTO `products` VALUES ('1', 'Warm Jacket', 'Apparel');
INSERT INTO `products` VALUES ('2', 'Designer Jeans', 'Apparel');
INSERT INTO `products` VALUES ('3', 'Cutting Board', 'Kitchen');
INSERT INTO `products` VALUES ('4', 'Smart Speaker', 'Tech');
INSERT INTO `products` VALUES ('5', 'Yoga Mat', 'Fitness');

-- Expected output:
--   season | category | total_quantity | total_revenue
--   Fall | Apparel | 10 | 120.00
--   Spring | Kitchen | 3 | 54.00
--   Summer | Tech | 5 | 100.00
--   Winter | Apparel | 9 | 110.00
WITH seasons AS (
	SELECT season_id, season_name
	FROM (VALUES(1,'Winter'),(2,'Winter'),(12,'Winter'),
		 (3,'Spring'),(4,'Spring'),(5,'Spring'),
		 (6,'Summer'),(7,'Summer'),(8,'Summer'),
		 (9,'Fall'),(10,'Fall'),(11,'Fall')
	)AS tbl(season_id, season_name) 
	ORDER BY season_name
),
process_season_matching AS (
	SELECT category, (SELECT season_name FROM seasons WHERE EXTRACT( MONTH FROM sale_date) = season_id) AS season, SUM(quantity) total_quantity, SUM(quantity * price) AS total_revenue 
	FROM sales S
	LEFT JOIN products P ON S.product_id = P.product_id
	GROUP BY category, (SELECT season_name FROM seasons WHERE EXTRACT( MONTH FROM sale_date) = season_id)
),
process_ranking AS (
	SELECT * FROM (
		SELECT category, season, total_quantity, total_revenue, DENSE_RANK() OVER(PARTITION BY season ORDER BY total_quantity DESC, total_revenue DESC) ranking
		FROM process_season_matching
	)sub WHERE ranking = 1
)
SELECT DISTINCT season_name AS season, R.category, R.total_quantity, R.total_revenue
FROM seasons S
LEFT JOIN process_ranking R ON S.season_name = R.season;
