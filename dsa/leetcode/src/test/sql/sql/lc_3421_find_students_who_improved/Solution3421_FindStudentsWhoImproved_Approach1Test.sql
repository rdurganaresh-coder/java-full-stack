-- Test script (MySQL 8) for: Find Students Who Improved
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_3421_test;
USE lc_3421_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Scores`;
CREATE TABLE `Scores` (`student_id` BIGINT, `subject` VARCHAR(255), `score` BIGINT, `exam_date` DATE);
INSERT INTO `Scores` VALUES ('101', 'Math', '70', '2023-01-15');
INSERT INTO `Scores` VALUES ('101', 'Math', '85', '2023-02-15');
INSERT INTO `Scores` VALUES ('101', 'Physics', '65', '2023-01-15');
INSERT INTO `Scores` VALUES ('101', 'Physics', '60', '2023-02-15');
INSERT INTO `Scores` VALUES ('102', 'Math', '80', '2023-01-15');
INSERT INTO `Scores` VALUES ('102', 'Math', '85', '2023-02-15');
INSERT INTO `Scores` VALUES ('103', 'Math', '90', '2023-01-15');
INSERT INTO `Scores` VALUES ('104', 'Physics', '75', '2023-01-15');
INSERT INTO `Scores` VALUES ('104', 'Physics', '85', '2023-02-15');

-- Expected output:
--   student_id | subject | first_score | latest_score
--   101 | Math | 70 | 85
--   102 | Math | 80 | 85
--   104 | Physics | 75 | 85
WITH temp AS(
    SELECT DISTINCT student_id, subject, 
    FIRST_VALUE(score) OVER(PARTITION BY student_id, subject ORDER BY exam_date) first_score,
    LAST_VALUE(score) OVER(PARTITION BY student_id, subject ORDER BY exam_date ROWS BETWEEN UNBOUNDED PRECEDING AND UNBOUNDED FOLLOWING) latest_score,
    COUNT(student_id) OVER(PARTITION BY student_id, subject) diff_dates
    FROM Scores
)
SELECT 
    student_id, subject ,first_score, latest_score
FROM temp
WHERE first_score < latest_score AND  diff_dates > 1
ORDER BY student_id, subject;
