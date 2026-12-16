-- Test script (MySQL 8) for: Analyze Subscription Conversion
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_3497_test;
USE lc_3497_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `UserActivity`;
CREATE TABLE `UserActivity` (`user_id` BIGINT, `activity_date` DATE, `activity_type` VARCHAR(255), `activity_duration` BIGINT);
INSERT INTO `UserActivity` VALUES ('1', '2023-01-01', 'free_trial', '45');
INSERT INTO `UserActivity` VALUES ('1', '2023-01-02', 'free_trial', '30');
INSERT INTO `UserActivity` VALUES ('1', '2023-01-05', 'free_trial', '60');
INSERT INTO `UserActivity` VALUES ('1', '2023-01-10', 'paid', '75');
INSERT INTO `UserActivity` VALUES ('1', '2023-01-12', 'paid', '90');
INSERT INTO `UserActivity` VALUES ('1', '2023-01-15', 'paid', '65');
INSERT INTO `UserActivity` VALUES ('2', '2023-02-01', 'free_trial', '55');
INSERT INTO `UserActivity` VALUES ('2', '2023-02-03', 'free_trial', '25');
INSERT INTO `UserActivity` VALUES ('2', '2023-02-07', 'free_trial', '50');
INSERT INTO `UserActivity` VALUES ('2', '2023-02-10', 'cancelled', '0');
INSERT INTO `UserActivity` VALUES ('3', '2023-03-05', 'free_trial', '70');
INSERT INTO `UserActivity` VALUES ('3', '2023-03-06', 'free_trial', '60');
INSERT INTO `UserActivity` VALUES ('3', '2023-03-08', 'free_trial', '80');
INSERT INTO `UserActivity` VALUES ('3', '2023-03-12', 'paid', '50');
INSERT INTO `UserActivity` VALUES ('3', '2023-03-15', 'paid', '55');
INSERT INTO `UserActivity` VALUES ('3', '2023-03-20', 'paid', '85');
INSERT INTO `UserActivity` VALUES ('4', '2023-04-01', 'free_trial', '40');
INSERT INTO `UserActivity` VALUES ('4', '2023-04-03', 'free_trial', '35');
INSERT INTO `UserActivity` VALUES ('4', '2023-04-05', 'paid', '45');
INSERT INTO `UserActivity` VALUES ('4', '2023-04-07', 'cancelled', '0');

-- Expected output:
--   user_id | trial_avg_duration | paid_avg_duration
--   1 | 45.00 | 76.67
--   3 | 70.00 | 63.33
--   4 | 37.50 | 45.00
SELECT 
    ft.user_id,
    ROUND(ft.avg_trial, 2) AS trial_avg_duration,
    ROUND(pt.avg_paid, 2) AS paid_avg_duration
FROM
    (SELECT user_id, AVG(activity_duration) AS avg_trial
     FROM UserActivity
     WHERE activity_type = 'free_trial'
     GROUP BY user_id) ft
JOIN
    (SELECT user_id, AVG(activity_duration) AS avg_paid
     FROM UserActivity
     WHERE activity_type = 'paid'
     GROUP BY user_id) pt
ON ft.user_id = pt.user_id
ORDER BY ft.user_id;
