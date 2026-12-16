-- Test script (MySQL 8) for: Rearrange Products Table
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_1795_test;
USE lc_1795_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Products`;
CREATE TABLE `Products` (`product_id` BIGINT, `store1` BIGINT, `store2` BIGINT, `store3` BIGINT);
INSERT INTO `Products` VALUES ('0', '95', '100', '105');
INSERT INTO `Products` VALUES ('1', '70', NULL, '80');

-- Expected output:
--   product_id | store | price
--   0 | store1 | 95
--   0 | store2 | 100
--   0 | store3 | 105
--   1 | store1 | 70
--   1 | store3 | 80
SELECT 
    product_id
    ,'store1' AS store
    ,store1 AS price
FROM products
WHERE store1 IS NOT NULL

UNION ALL

SELECT 
    product_id
    ,'store2' AS store
    ,store2 AS price
FROM products
WHERE store2 IS NOT NULL

UNION ALL

SELECT 
    product_id
    ,'store3' AS store
    ,store3 AS price
FROM products
WHERE store3 IS NOT NULL;
