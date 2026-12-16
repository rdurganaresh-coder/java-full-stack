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
WITH ranked_scores AS (
  SELECT 
    student_id,
    subject,
    score,
    exam_date,
    ROW_NUMBER() OVER (PARTITION BY student_id, subject ORDER BY exam_date ASC) AS rn_first,
    ROW_NUMBER() OVER (PARTITION BY student_id, subject ORDER BY exam_date DESC) AS rn_last
  FROM Scores
)

SELECT 
  s1.student_id,
  s1.subject,
  s1.score AS first_score,
  s2.score AS latest_score
FROM ranked_scores s1
JOIN ranked_scores s2 
  ON s1.student_id = s2.student_id 
  AND s1.subject = s2.subject
WHERE s1.rn_first = 1
  AND s2.rn_last = 1
  AND s2.score > s1.score
ORDER BY s1.student_id, s1.subject;
