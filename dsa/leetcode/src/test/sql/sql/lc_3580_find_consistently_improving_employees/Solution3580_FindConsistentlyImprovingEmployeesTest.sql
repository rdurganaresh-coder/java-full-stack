-- Test script (MySQL 8) for: Find Consistently Improving Employees
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_3580_test;
USE lc_3580_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `employees`;
CREATE TABLE `employees` (`employee_id` BIGINT, `name` VARCHAR(255));
INSERT INTO `employees` VALUES ('1', 'Alice Johnson');
INSERT INTO `employees` VALUES ('2', 'Bob Smith');
INSERT INTO `employees` VALUES ('3', 'Carol Davis');
INSERT INTO `employees` VALUES ('4', 'David Wilson');
INSERT INTO `employees` VALUES ('5', 'Emma Brown');
DROP TABLE IF EXISTS `performance_reviews`;
CREATE TABLE `performance_reviews` (`review_id` BIGINT, `employee_id` BIGINT, `review_date` DATE, `rating` BIGINT);
INSERT INTO `performance_reviews` VALUES ('1', '1', '2023-01-15', '2');
INSERT INTO `performance_reviews` VALUES ('2', '1', '2023-04-15', '3');
INSERT INTO `performance_reviews` VALUES ('3', '1', '2023-07-15', '4');
INSERT INTO `performance_reviews` VALUES ('4', '1', '2023-10-15', '5');
INSERT INTO `performance_reviews` VALUES ('5', '2', '2023-02-01', '3');
INSERT INTO `performance_reviews` VALUES ('6', '2', '2023-05-01', '2');
INSERT INTO `performance_reviews` VALUES ('7', '2', '2023-08-01', '4');
INSERT INTO `performance_reviews` VALUES ('8', '2', '2023-11-01', '5');
INSERT INTO `performance_reviews` VALUES ('9', '3', '2023-03-10', '1');
INSERT INTO `performance_reviews` VALUES ('10', '3', '2023-06-10', '2');
INSERT INTO `performance_reviews` VALUES ('11', '3', '2023-09-10', '3');
INSERT INTO `performance_reviews` VALUES ('12', '3', '2023-12-10', '4');
INSERT INTO `performance_reviews` VALUES ('13', '4', '2023-01-20', '4');
INSERT INTO `performance_reviews` VALUES ('14', '4', '2023-04-20', '4');
INSERT INTO `performance_reviews` VALUES ('15', '4', '2023-07-20', '4');
INSERT INTO `performance_reviews` VALUES ('16', '5', '2023-02-15', '3');
INSERT INTO `performance_reviews` VALUES ('17', '5', '2023-05-15', '2');

-- Expected output:
--   employee_id | name | improvement_score
--   2 | Bob Smith | 3
--   1 | Alice Johnson | 2
--   3 | Carol Davis | 2
WITH process_1 AS (
SELECT DISTINCT p.employee_id, sub.review_date, sub.rating, sub.rank_number
FROM performance_reviews p 
JOIN LATERAL (
	SELECT p1.review_date, p1.rating, dense_rank() over(partition by p1.employee_id order by p1.review_date DESC) rank_number FROM performance_reviews p1
	WHERE p.employee_id = p1.employee_id
	ORDER BY review_date DESC LIMIT 3
)sub ON 1 = 1)
,process_2 AS (
SELECT p.employee_id, p.rating, sub.rating rating_1, sub.review_date
FROM process_1 p
LEFT JOIN LATERAL (
	SELECT p1.rating, p1.review_date FROM process_1 p1
	WHERE p.employee_id = p1.employee_id AND p1.rating > p.rating AND p1.rank_number < p.rank_number
	LIMIT 1
)sub ON 1 = 1
WHERE p.rating < sub.rating
)
SELECT p.employee_id, 
(SELECT DISTINCT name FROM employees e WHERE e.employee_id = p.employee_id),
MAX(rating_1) - MIN(rating) improvement_score
FROM process_2 p
GROUP BY p.employee_id, name
HAVING COUNT(DISTINCT review_date) > 1
ORDER BY improvement_score DESC, name;
