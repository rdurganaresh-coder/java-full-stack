-- Test script (MySQL 8) for: Employees Whose Manager Left the Company
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_1978_test;
USE lc_1978_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Employees`;
CREATE TABLE `Employees` (`employee_id` BIGINT, `name` VARCHAR(255), `manager_id` BIGINT, `salary` BIGINT);
INSERT INTO `Employees` VALUES ('3', 'Mila', '9', '60301');
INSERT INTO `Employees` VALUES ('12', 'Antonella', NULL, '31000');
INSERT INTO `Employees` VALUES ('13', 'Emery', NULL, '67084');
INSERT INTO `Employees` VALUES ('1', 'Kalel', '11', '21241');
INSERT INTO `Employees` VALUES ('9', 'Mikaela', NULL, '50937');
INSERT INTO `Employees` VALUES ('11', 'Joziah', '6', '28485');

-- Expected output:
--   employee_id
--   11
SELECT employee_id FROM Employees
WHERE salary < 30000 AND manager_id IS NOT NULL 
    AND manager_id NOT IN (SELECT employee_id FROM Employees) 
ORDER BY employee_id;
