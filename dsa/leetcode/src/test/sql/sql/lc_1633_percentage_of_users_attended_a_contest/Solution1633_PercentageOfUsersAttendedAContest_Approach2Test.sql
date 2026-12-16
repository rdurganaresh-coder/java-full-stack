-- Test script (MySQL 8) for: Percentage of Users Attended a Contest
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_1633_test;
USE lc_1633_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Users`;
CREATE TABLE `Users` (`user_id` BIGINT, `user_name` VARCHAR(255));
INSERT INTO `Users` VALUES ('6', 'Alice');
INSERT INTO `Users` VALUES ('2', 'Bob');
INSERT INTO `Users` VALUES ('7', 'Alex');
DROP TABLE IF EXISTS `Register`;
CREATE TABLE `Register` (`contest_id` BIGINT, `user_id` BIGINT);
INSERT INTO `Register` VALUES ('215', '6');
INSERT INTO `Register` VALUES ('209', '2');
INSERT INTO `Register` VALUES ('208', '2');
INSERT INTO `Register` VALUES ('210', '6');
INSERT INTO `Register` VALUES ('208', '6');
INSERT INTO `Register` VALUES ('209', '7');
INSERT INTO `Register` VALUES ('209', '6');
INSERT INTO `Register` VALUES ('215', '7');
INSERT INTO `Register` VALUES ('208', '7');
INSERT INTO `Register` VALUES ('210', '2');
INSERT INTO `Register` VALUES ('207', '2');
INSERT INTO `Register` VALUES ('210', '7');

-- Expected output:
--   contest_id | percentage
--   208 | 100.0
--   209 | 100.0
--   210 | 100.0
--   215 | 66.67
--   207 | 33.33
SELECT 
    contest_id
    ,ROUND(COUNT(DISTINCT u.user_id)*100 / (SELECT COUNT(*) FROM users),2) AS percentage
FROM users u
JOIN register r
    ON u.user_id=r.user_id
GROUP BY r.contest_id
ORDER BY percentage DESC, r.contest_id ASC;
