-- Test script (MySQL 8) for: Project Employees I
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_1075_test;
USE lc_1075_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Project`;
CREATE TABLE `Project` (`project_id` BIGINT, `employee_id` BIGINT);
INSERT INTO `Project` VALUES ('1', '1');
INSERT INTO `Project` VALUES ('1', '2');
INSERT INTO `Project` VALUES ('1', '3');
INSERT INTO `Project` VALUES ('2', '1');
INSERT INTO `Project` VALUES ('2', '4');
DROP TABLE IF EXISTS `Employee`;
CREATE TABLE `Employee` (`employee_id` BIGINT, `name` VARCHAR(255), `experience_years` BIGINT);
INSERT INTO `Employee` VALUES ('1', 'Khaled', '3');
INSERT INTO `Employee` VALUES ('2', 'Ali', '2');
INSERT INTO `Employee` VALUES ('3', 'John', '1');
INSERT INTO `Employee` VALUES ('4', 'Doe', '2');

-- Expected output:
--   project_id | average_years
--   1 | 2.00
--   2 | 2.50
select project_id, round(sum(experience_years)/count(project_id),2) as average_years
from Project p
left join Employee e
on p.employee_id=e.employee_id
group by project_id;
