-- Test script (MySQL 8) for: Find Followers Count
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_1729_test;
USE lc_1729_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Followers`;
CREATE TABLE `Followers` (`user_id` BIGINT, `follower_id` BIGINT);
INSERT INTO `Followers` VALUES ('0', '1');
INSERT INTO `Followers` VALUES ('1', '0');
INSERT INTO `Followers` VALUES ('2', '0');
INSERT INTO `Followers` VALUES ('2', '1');

-- Expected output:
--   user_id | followers_count
--   0 | 1
--   1 | 1
--   2 | 2
SELECT user_id, COUNT(follower_id) AS followers_count FROM Followers
GROUP BY user_id ORDER BY user_id;
