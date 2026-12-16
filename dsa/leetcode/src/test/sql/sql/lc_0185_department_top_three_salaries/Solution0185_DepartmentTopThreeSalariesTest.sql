-- Test script (MySQL 8) for: Department Top Three Salaries
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_185_test;
USE lc_185_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Employee`;
CREATE TABLE `Employee` (`id` BIGINT, `name` VARCHAR(255), `salary` BIGINT, `departmentId` BIGINT);
INSERT INTO `Employee` VALUES ('1', 'Joe', '85000', '1');
INSERT INTO `Employee` VALUES ('2', 'Henry', '80000', '2');
INSERT INTO `Employee` VALUES ('3', 'Sam', '60000', '2');
INSERT INTO `Employee` VALUES ('4', 'Max', '90000', '1');
INSERT INTO `Employee` VALUES ('5', 'Janet', '69000', '1');
INSERT INTO `Employee` VALUES ('6', 'Randy', '85000', '1');
INSERT INTO `Employee` VALUES ('7', 'Will', '70000', '1');
DROP TABLE IF EXISTS `Department`;
CREATE TABLE `Department` (`id` BIGINT, `name` VARCHAR(255));
INSERT INTO `Department` VALUES ('1', 'IT');
INSERT INTO `Department` VALUES ('2', 'Sales');

-- Expected output:
--   Department | Employee | Salary
--   IT | Max | 90000
--   IT | Joe | 85000
--   IT | Randy | 85000
--   IT | Will | 70000
--   Sales | Henry | 80000
--   Sales | Sam | 60000
WITH new_table AS (
    SELECT
        d.name AS Department,
        e.name AS Employee,
        e.salary AS Salary,
        DENSE_RANK() OVER (
            PARTITION BY d.name
            ORDER BY e.salary DESC
        ) AS Ranking
    FROM Employee e
    LEFT JOIN Department d
        ON e.departmentId = d.id
)

SELECT
    Department,
    Employee,
    Salary
FROM new_table
WHERE Ranking <= 3;
