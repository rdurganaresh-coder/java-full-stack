-- Test script (MySQL 8) for: Find Products with Valid Serial Numbers
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_3465_test;
USE lc_3465_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `products`;
CREATE TABLE `products` (`product_id` BIGINT, `product_name` VARCHAR(255), `description` VARCHAR(255));
INSERT INTO `products` VALUES ('1', 'Widget A', 'This is a sample product with SN1234-5678');
INSERT INTO `products` VALUES ('2', 'Widget B', 'A product with serial SN9876-1234 in the description');
INSERT INTO `products` VALUES ('3', 'Widget C', 'Product SN1234-56789 is available now');
INSERT INTO `products` VALUES ('4', 'Widget D', 'No serial number here');
INSERT INTO `products` VALUES ('5', 'Widget E', 'Check out SN4321-8765 in this description');

-- Expected output:
--   product_id | product_name | description
--   1 | Widget A | This is a sample product with SN1234-5678
--   2 | Widget B | A product with serial SN9876-1234 in the description
--   5 | Widget E | Check out SN4321-8765 in this description
SELECT 
    product_id
    ,product_name
    ,description
FROM products
WHERE REGEXP_LIKE(description,'(^|[^A-Za-z0-9])SN[0-9]{4}-[0-9]{4}([^0-9]|$)', 'c') 
ORDER BY product_id
