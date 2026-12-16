-- Test script (MySQL 8) for: Classes With at Least 5 Students
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_596_test;
USE lc_596_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Courses`;
CREATE TABLE `Courses` (`student` VARCHAR(255), `class` VARCHAR(255));
INSERT INTO `Courses` VALUES ('A', 'Math');
INSERT INTO `Courses` VALUES ('B', 'English');
INSERT INTO `Courses` VALUES ('C', 'Math');
INSERT INTO `Courses` VALUES ('D', 'Biology');
INSERT INTO `Courses` VALUES ('E', 'Math');
INSERT INTO `Courses` VALUES ('F', 'Computer');
INSERT INTO `Courses` VALUES ('G', 'Math');
INSERT INTO `Courses` VALUES ('H', 'Math');
INSERT INTO `Courses` VALUES ('I', 'Math');

-- Expected output:
--   class
--   Math
select class
from Courses
group by class
having count(class)>=5;
