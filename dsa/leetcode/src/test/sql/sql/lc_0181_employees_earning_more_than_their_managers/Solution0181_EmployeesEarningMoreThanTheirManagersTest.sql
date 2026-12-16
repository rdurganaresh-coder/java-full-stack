-- Test script (MySQL 8) for: Employees Earning More Than Their Managers
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_181_test;
USE lc_181_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Employee`;
CREATE TABLE `Employee` (`id` BIGINT, `name` VARCHAR(255), `salary` BIGINT, `managerId` BIGINT);
INSERT INTO `Employee` VALUES ('1', 'Joe', '70000', '3');
INSERT INTO `Employee` VALUES ('2', 'Henry', '80000', '4');
INSERT INTO `Employee` VALUES ('3', 'Sam', '60000', NULL);
INSERT INTO `Employee` VALUES ('4', 'Max', '90000', NULL);

-- Expected output:
--   Employee
--   Joe
select e1.name as Employee
from employee e1 join employee e2
on e1.managerid=e2.id and e1.salary>e2.salary;
