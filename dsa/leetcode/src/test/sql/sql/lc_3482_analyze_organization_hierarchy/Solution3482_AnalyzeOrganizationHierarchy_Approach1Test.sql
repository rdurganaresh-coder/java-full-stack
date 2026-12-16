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
WITH RECURSIVE CTE AS(
	SELECT employee_id, manager_id , employee_name , salary, 1 AS level
	FROM Employees
	WHERE manager_id IS NULL
	UNION ALL
	SELECT E.employee_id, E.manager_id, E.employee_name, E.salary, level + 1 AS level
	FROM Employees E, CTE C
	WHERE E.manager_id = C.employee_id
), 
CTE2 AS(
	SELECT  DISTINCT C.employee_id, C.employee_name, C.level,  
    COUNT(E.employee_id) OVER(PARTITION BY C.employee_id) team_size, 
    COALESCE( SUM(E.salary) OVER(PARTITION BY C.employee_id), 0) + C.salary AS budget
	FROM CTE C
	LEFT JOIN LATERAL (
		WITH RECURSIVE CTE1  AS (
			SELECT employee_id, manager_id, salary
			FROM Employees E
			WHERE E.manager_id = C.employee_id -- first employee_id
			UNION ALL
			SELECT EE.employee_id, EE.manager_id, EE.salary
			FROM CTE1 CC, Employees EE
			WHERE EE.manager_id = CC.employee_id -- loop until there are no more dependent employees.
		)
		SELECT * FROM CTE1  
	) E ON 1 = 1
)
SELECT * FROM CTE2
ORDER BY level, budget DESC, employee_name;
