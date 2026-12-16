-- Test script (MySQL 8) for: Last Person to Fit in the Bus
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_1204_test;
USE lc_1204_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Queue`;
CREATE TABLE `Queue` (`person_id` BIGINT, `person_name` VARCHAR(255), `weight` BIGINT, `turn` BIGINT);
INSERT INTO `Queue` VALUES ('5', 'Alice', '250', '1');
INSERT INTO `Queue` VALUES ('4', 'Bob', '175', '5');
INSERT INTO `Queue` VALUES ('3', 'Alex', '350', '2');
INSERT INTO `Queue` VALUES ('6', 'John Cena', '400', '3');
INSERT INTO `Queue` VALUES ('1', 'Winston', '500', '6');
INSERT INTO `Queue` VALUES ('2', 'Marie', '200', '4');

-- Expected output:
--   person_name
--   John Cena
WITH new_table AS (
    SELECT 
        person_name,
        SUM(weight) OVER (ORDER BY turn) AS cumulative_weight
    FROM Queue
)
SELECT 
    person_name
FROM new_table
WHERE cumulative_weight <= 1000
ORDER BY cumulative_weight DESC
LIMIT 1;
