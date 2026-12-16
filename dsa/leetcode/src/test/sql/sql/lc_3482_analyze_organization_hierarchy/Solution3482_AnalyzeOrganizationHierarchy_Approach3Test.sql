-- Test script (MySQL 8) for: Analyze Organization Hierarchy
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_3482_test;
USE lc_3482_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Employees`;
CREATE TABLE `Employees` (`employee_id` BIGINT, `employee_name` VARCHAR(255), `manager_id` BIGINT, `salary` BIGINT, `department` VARCHAR(255));
INSERT INTO `Employees` VALUES ('1', 'Alice', NULL, '12000', 'Executive');
INSERT INTO `Employees` VALUES ('2', 'Bob', '1', '10000', 'Sales');
INSERT INTO `Employees` VALUES ('3', 'Charlie', '1', '10000', 'Engineering');
INSERT INTO `Employees` VALUES ('4', 'David', '2', '7500', 'Sales');
INSERT INTO `Employees` VALUES ('5', 'Eva', '2', '7500', 'Sales');
INSERT INTO `Employees` VALUES ('6', 'Frank', '3', '9000', 'Engineering');
INSERT INTO `Employees` VALUES ('7', 'Grace', '3', '8500', 'Engineering');
INSERT INTO `Employees` VALUES ('8', 'Hank', '4', '6000', 'Sales');
INSERT INTO `Employees` VALUES ('9', 'Ivy', '6', '7000', 'Engineering');
INSERT INTO `Employees` VALUES ('10', 'Judy', '6', '7000', 'Engineering');

-- Expected output:
--   employee_id | employee_name | level | team_size | budget
--   1 | Alice | 1 | 9 | 84500
--   3 | Charlie | 2 | 4 | 41500
--   2 | Bob | 2 | 3 | 31000
--   6 | Frank | 3 | 2 | 23000
--   4 | David | 3 | 1 | 13500
--   7 | Grace | 3 | 0 | 8500
--   5 | Eva | 3 | 0 | 7500
--   9 | Ivy | 4 | 0 | 7000
--   10 | Judy | 4 | 0 | 7000
--   8 | Hank | 4 | 0 | 6000
WITH RECURSIVE level_cte AS (
  SELECT employee_id, manager_id, 1 AS level, salary FROM Employees
  UNION ALL
  SELECT a.employee_id, b.manager_id, level + 1, a.salary
    FROM level_cte a
    JOIN Employees b on b.employee_id = a.manager_id),

employee_with_level AS (
SELECT a.employee_id, a.employee_name, a.salary, b.level FROM Employees a, 
(SELECT employee_id, level FROM level_cte  WHERE manager_id IS NULL) b 
WHERE a.employee_id = b.employee_id
)

SELECT a.employee_id, a.employee_name, a.level, COALESCE(b.team_size, 0) AS team_size,
a.salary + COALESCE(b.budget, 0) AS budget
 FROM employee_with_level a
LEFT JOIN 
(SELECT manager_id AS employee_id, COUNT(*) AS team_size, SUM(salary) AS budget FROM level_cte WHERE manager_id IS NOT NULL GROUP BY manager_id) b
ON a.employee_id = b.employee_id
ORDER BY level, budget DESC, employee_name;
