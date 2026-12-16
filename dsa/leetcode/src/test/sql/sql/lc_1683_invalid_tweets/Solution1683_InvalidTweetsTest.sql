-- Test script (MySQL 8) for: Invalid Tweets
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_1683_test;
USE lc_1683_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Tweets`;
CREATE TABLE `Tweets` (`tweet_id` BIGINT, `content` VARCHAR(255));
INSERT INTO `Tweets` VALUES ('1', 'Let us Code');
INSERT INTO `Tweets` VALUES ('2', 'More than fifteen chars are here!');

-- Expected output:
--   tweet_id
--   2
SELECT tweet_id
FROM Tweets
WHERE CHAR_LENGTH(content)>15;
