-- Test script (MySQL 8) for: Fix Names in a Table
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_1667_test;
USE lc_1667_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Users`;
CREATE TABLE `Users` (`user_id` BIGINT, `name` VARCHAR(255));
INSERT INTO `Users` VALUES ('1', 'aLice');
INSERT INTO `Users` VALUES ('2', 'bOB');

-- Expected output:
--   user_id | name
--   1 | Alice
--   2 | Bob
SELECT 
    user_id
    ,CONCAT(UPPER(SUBSTRING(name,1,1)),LOWER(SUBSTRING(name,2))) AS name
FROM users
ORDER BY user_id;
