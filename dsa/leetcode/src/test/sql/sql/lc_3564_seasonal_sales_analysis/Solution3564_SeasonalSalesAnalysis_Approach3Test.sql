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
WITH SeasonalAggregates AS (
    SELECT 
        CASE 
            WHEN MONTH(s.sale_date) IN (12, 1, 2) THEN 'Winter'
            WHEN MONTH(s.sale_date) IN (3, 4, 5) THEN 'Spring'
            WHEN MONTH(s.sale_date) IN (6, 7, 8) THEN 'Summer'
            ELSE 'Fall'
        END AS season,
        p.category,
        SUM(s.quantity) AS total_quantity,
        SUM(s.quantity * s.price) AS total_revenue
    FROM sales s
    JOIN products p ON s.product_id = p.product_id
    GROUP BY season, p.category
),
RankedSeasons AS (
    SELECT 
        season,
        category,
        total_quantity,
        total_revenue,
        ROW_NUMBER() OVER (
            PARTITION BY season 
            ORDER BY total_quantity DESC, total_revenue DESC, category ASC
        ) AS rnk
    FROM SeasonalAggregates
)
SELECT 
    season,
    category,
    total_quantity,
    total_revenue
FROM RankedSeasons
WHERE rnk = 1
ORDER BY season ASC;
