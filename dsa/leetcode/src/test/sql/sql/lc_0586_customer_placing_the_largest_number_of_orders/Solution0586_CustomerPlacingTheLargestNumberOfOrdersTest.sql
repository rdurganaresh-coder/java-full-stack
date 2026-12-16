-- Test script (MySQL 8) for: Customer Placing the Largest Number of Orders
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_586_test;
USE lc_586_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Orders`;
CREATE TABLE `Orders` (`order_number` BIGINT, `customer_number` BIGINT);
INSERT INTO `Orders` VALUES ('1', '1');
INSERT INTO `Orders` VALUES ('2', '2');
INSERT INTO `Orders` VALUES ('3', '3');
INSERT INTO `Orders` VALUES ('4', '3');

-- Expected output:
--   customer_number
--   3
select customer_number
from orders
group by customer_number
order by count(*) DESC limit 1;
