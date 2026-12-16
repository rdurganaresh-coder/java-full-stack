-- Test script (MySQL 8) for: Immediate Food Delivery II
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_1174_test;
USE lc_1174_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Delivery`;
CREATE TABLE `Delivery` (`delivery_id` BIGINT, `customer_id` BIGINT, `order_date` DATE, `customer_pref_delivery_date` DATE);
INSERT INTO `Delivery` VALUES ('1', '1', '2019-08-01', '2019-08-02');
INSERT INTO `Delivery` VALUES ('2', '2', '2019-08-02', '2019-08-02');
INSERT INTO `Delivery` VALUES ('3', '1', '2019-08-11', '2019-08-12');
INSERT INTO `Delivery` VALUES ('4', '3', '2019-08-24', '2019-08-24');
INSERT INTO `Delivery` VALUES ('5', '3', '2019-08-21', '2019-08-22');
INSERT INTO `Delivery` VALUES ('6', '2', '2019-08-11', '2019-08-13');
INSERT INTO `Delivery` VALUES ('7', '4', '2019-08-09', '2019-08-09');

-- Expected output:
--   immediate_percentage
--   50.00
SELECT 
    ROUND(
        100.0 * SUM(CASE WHEN order_date = customer_pref_delivery_date THEN 1 ELSE 0 END) / COUNT(*), 
        2
    ) AS immediate_percentage
FROM Delivery
WHERE (customer_id, order_date) IN (
    SELECT customer_id, MIN(order_date)
    FROM Delivery
    GROUP BY customer_id
);
