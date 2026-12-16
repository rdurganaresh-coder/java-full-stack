-- Test script (MySQL 8) for: Confirmation Rate
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_1934_test;
USE lc_1934_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Signups`;
CREATE TABLE `Signups` (`user_id` BIGINT, `time_stamp` DATETIME);
INSERT INTO `Signups` VALUES ('3', '2020-03-21 10:16:13');
INSERT INTO `Signups` VALUES ('7', '2020-01-04 13:57:59');
INSERT INTO `Signups` VALUES ('2', '2020-07-29 23:09:44');
INSERT INTO `Signups` VALUES ('6', '2020-12-09 10:39:37');
DROP TABLE IF EXISTS `Confirmations`;
CREATE TABLE `Confirmations` (`user_id` BIGINT, `time_stamp` DATETIME, `action` VARCHAR(255));
INSERT INTO `Confirmations` VALUES ('3', '2021-01-06 03:30:46', 'timeout');
INSERT INTO `Confirmations` VALUES ('3', '2021-07-14 14:00:00', 'timeout');
INSERT INTO `Confirmations` VALUES ('7', '2021-06-12 11:57:29', 'confirmed');
INSERT INTO `Confirmations` VALUES ('7', '2021-06-13 12:58:28', 'confirmed');
INSERT INTO `Confirmations` VALUES ('7', '2021-06-14 13:59:27', 'confirmed');
INSERT INTO `Confirmations` VALUES ('2', '2021-01-22 00:00:00', 'confirmed');
INSERT INTO `Confirmations` VALUES ('2', '2021-02-28 23:59:59', 'timeout');

-- Expected output:
--   user_id | confirmation_rate
--   6 | 0.00
--   3 | 0.00
--   7 | 1.00
--   2 | 0.50
select A.user_id , round(ifnull(avg(action='confirmed'),0),2) AS confirmation_rate
from Signups as A
left join Confirmations As B
on A.user_id=B.user_id
group by A.user_id;
