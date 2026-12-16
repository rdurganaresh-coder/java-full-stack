-- Test script (MySQL 8) for: Duplicate Emails
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_182_test;
USE lc_182_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Person`;
CREATE TABLE `Person` (`id` BIGINT, `email` VARCHAR(255));
INSERT INTO `Person` VALUES ('1', 'a@b.com');
INSERT INTO `Person` VALUES ('2', 'c@d.com');
INSERT INTO `Person` VALUES ('3', 'a@b.com');

-- Expected output:
--   Email
--   a@b.com
SELECT email
FROM Person
GROUP BY email
HAVING COUNT(email) > 1;
