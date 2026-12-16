-- Test script (MySQL 8) for: Find COVID Recovery Patients
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_3586_test;
USE lc_3586_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `patients`;
CREATE TABLE `patients` (`patient_id` BIGINT, `patient_name` VARCHAR(255), `age` BIGINT);
INSERT INTO `patients` VALUES ('1', 'Alice Smith', '28');
INSERT INTO `patients` VALUES ('2', 'Bob Johnson', '35');
INSERT INTO `patients` VALUES ('3', 'Carol Davis', '42');
INSERT INTO `patients` VALUES ('4', 'David Wilson', '31');
INSERT INTO `patients` VALUES ('5', 'Emma Brown', '29');
DROP TABLE IF EXISTS `covid_tests`;
CREATE TABLE `covid_tests` (`test_id` BIGINT, `patient_id` BIGINT, `test_date` DATE, `result` VARCHAR(255));
INSERT INTO `covid_tests` VALUES ('1', '1', '2023-01-15', 'Positive');
INSERT INTO `covid_tests` VALUES ('2', '1', '2023-01-25', 'Negative');
INSERT INTO `covid_tests` VALUES ('3', '2', '2023-02-01', 'Positive');
INSERT INTO `covid_tests` VALUES ('4', '2', '2023-02-05', 'Inconclusive');
INSERT INTO `covid_tests` VALUES ('5', '2', '2023-02-12', 'Negative');
INSERT INTO `covid_tests` VALUES ('6', '3', '2023-01-20', 'Negative');
INSERT INTO `covid_tests` VALUES ('7', '3', '2023-02-10', 'Positive');
INSERT INTO `covid_tests` VALUES ('8', '3', '2023-02-20', 'Negative');
INSERT INTO `covid_tests` VALUES ('9', '4', '2023-01-10', 'Positive');
INSERT INTO `covid_tests` VALUES ('10', '4', '2023-01-18', 'Positive');
INSERT INTO `covid_tests` VALUES ('11', '5', '2023-02-15', 'Negative');
INSERT INTO `covid_tests` VALUES ('12', '5', '2023-02-20', 'Negative');

-- Expected output:
--   patient_id | patient_name | age | recovery_time
--   1 | Alice Smith | 28 | 10
--   3 | Carol Davis | 42 | 10
--   2 | Bob Johnson | 35 | 11
;WITH Process AS (
	SELECT 
		C.patient_id,C.test_date test_date1 , SUB_ONE.test_date
	FROM 
		covid_tests C
		CROSS JOIN LATERAL
		(
			SELECT *  FROM covid_tests WHERE result = 'Negative' AND patient_id = C.patient_id AND test_date > C.test_date LIMIT 1
		) SUB_ONE
	WHERE C.result = 'Positive'
)
SELECT 
	DISTINCT SUB_TWO.patient_id,patient_name,age,SUB_TWO.test_date  - SUB_TWO.test_date1 recovery_time
FROM 
	Process pro
	CROSS JOIN LATERAL
	(
		SELECT * FROM Process WHERE patient_id = pro.patient_id ORDER BY test_date1 ASC  LIMIT 1
	)SUB_TWO
	INNER JOIN
	patients P ON pro.patient_id = P.patient_id
ORDER BY recovery_time ASC,patient_name ASC;
