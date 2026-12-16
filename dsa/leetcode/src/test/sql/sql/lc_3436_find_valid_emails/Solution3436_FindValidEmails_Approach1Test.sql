-- Test script (MySQL 8) for: Find Valid Emails
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_3436_test;
USE lc_3436_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Users`;
CREATE TABLE `Users` (`user_id` BIGINT, `email` VARCHAR(255));
INSERT INTO `Users` VALUES ('1', 'alice@example.com');
INSERT INTO `Users` VALUES ('2', 'bob_at_example.com');
INSERT INTO `Users` VALUES ('3', 'charlie@example.net');
INSERT INTO `Users` VALUES ('4', 'david@domain.com');
INSERT INTO `Users` VALUES ('5', 'eve@invalid');

-- Expected output:
--   user_id | email
--   1 | alice@example.com
--   4 | david@domain.com
SELECT user_id, email
FROM Users
WHERE email REGEXP '^[a-z0-9_]+@[^@0-9]+\\.com$' order by user_id;
