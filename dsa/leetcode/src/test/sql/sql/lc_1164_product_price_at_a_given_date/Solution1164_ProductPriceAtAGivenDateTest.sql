-- Test script (MySQL 8) for: Product Price at a Given Date
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_1164_test;
USE lc_1164_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Products`;
CREATE TABLE `Products` (`product_id` BIGINT, `new_price` BIGINT, `change_date` DATE);
INSERT INTO `Products` VALUES ('1', '20', '2019-08-14');
INSERT INTO `Products` VALUES ('2', '50', '2019-08-14');
INSERT INTO `Products` VALUES ('1', '30', '2019-08-15');
INSERT INTO `Products` VALUES ('1', '35', '2019-08-16');
INSERT INTO `Products` VALUES ('2', '65', '2019-08-17');
INSERT INTO `Products` VALUES ('3', '20', '2019-08-18');

-- Expected output:
--   product_id | price
--   2 | 50
--   1 | 35
--   3 | 10
select 
    distinct product_id,
    10 as price
from 
    products
group by
    product_id
having
    min(change_date) > "2019-08-16"

union

select 
    product_id, 
    new_price
from 
    Products 
where 
    (product_id, change_date) in(
                                select 
                                    product_id, 
                                    max(change_date) as recent_date
                                from 
                                    Products
                                where 
                                    change_date <= "2019-08-16"
                                group by 
                                    product_id
                                );
