-- Test script (MySQL 8) for: Employee Bonus
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_577_test;
USE lc_577_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Employee`;
CREATE TABLE `Employee` (`empId` BIGINT, `name` VARCHAR(255), `supervisor` BIGINT, `salary` BIGINT);
INSERT INTO `Employee` VALUES ('3', 'Brad', NULL, '4000');
INSERT INTO `Employee` VALUES ('1', 'John', '3', '1000');
INSERT INTO `Employee` VALUES ('2', 'Dan', '3', '2000');
INSERT INTO `Employee` VALUES ('4', 'Thomas', '3', '4000');
DROP TABLE IF EXISTS `Bonus`;
CREATE TABLE `Bonus` (`empId` BIGINT, `bonus` BIGINT);
INSERT INTO `Bonus` VALUES ('2', '500');
INSERT INTO `Bonus` VALUES ('4', '2000');

-- Expected output:
--   name | bonus
--   Brad | null
--   John | null
--   Dan | 500
SELECT e.name, b.bonus
FROM Employee e
LEFT JOIN Bonus b
ON e.empID = b.empID
WHERE b.bonus IS NULL OR b.bonus < 1000;
