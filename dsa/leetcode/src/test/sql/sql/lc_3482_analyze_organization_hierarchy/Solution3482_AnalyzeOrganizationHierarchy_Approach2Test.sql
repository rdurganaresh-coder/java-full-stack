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
with recursive Hierarchy as (
    select employee_id,employee_name,manager_id,salary,1 as level 
    from employees where manager_id is null
    union all
    select e.employee_id,e.employee_name,e.manager_id,e.salary,h.level+1
    from employees e join Hierarchy h on e.manager_id = h.employee_id
),
Subordinates as (
    select manager_id,employee_id as subordinate_id from employees 
    where manager_id is not null
    union all 
    select s.manager_id,e.employee_id from subordinates s
    join employees e on e.manager_id = s.subordinate_id
),
ManagerStats as (
    select s.manager_id,COUNT(*) as team_size, SUM(e.salary) as team_salary
    from subordinates s join employees e on s.subordinate_id = e.employee_id
    group by s.manager_id
),
FinalResult as (
    select h.employee_id,h.employee_name,h.level,COALESCE(ms.team_size,0)as team_size,
    h.salary + COALESCE(ms.team_salary,0) as budget from Hierarchy h left join
    ManagerStats ms on h.employee_id = ms.manager_id
)
select * from finalResult order by level ASC,budget desc,employee_name ASC;
