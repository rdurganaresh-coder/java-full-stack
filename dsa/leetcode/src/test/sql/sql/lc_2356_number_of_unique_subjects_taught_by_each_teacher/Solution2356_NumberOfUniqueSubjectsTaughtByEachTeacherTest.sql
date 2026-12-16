-- Test script (MySQL 8) for: Number of Unique Subjects Taught by Each Teacher
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_2356_test;
USE lc_2356_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Teacher`;
CREATE TABLE `Teacher` (`teacher_id` BIGINT, `subject_id` BIGINT, `dept_id` BIGINT);
INSERT INTO `Teacher` VALUES ('1', '2', '3');
INSERT INTO `Teacher` VALUES ('1', '2', '4');
INSERT INTO `Teacher` VALUES ('1', '3', '3');
INSERT INTO `Teacher` VALUES ('2', '1', '1');
INSERT INTO `Teacher` VALUES ('2', '2', '1');
INSERT INTO `Teacher` VALUES ('2', '3', '1');
INSERT INTO `Teacher` VALUES ('2', '4', '1');

-- Expected output:
--   teacher_id | cnt
--   1 | 2
--   2 | 4
select teacher_id, count(distinct(subject_id)) as cnt
from Teacher
group by teacher_id;
