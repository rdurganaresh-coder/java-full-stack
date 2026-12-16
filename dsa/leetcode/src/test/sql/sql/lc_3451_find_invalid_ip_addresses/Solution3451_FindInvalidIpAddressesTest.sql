-- Test script (MySQL 8) for: Find Invalid IP Addresses
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_3451_test;
USE lc_3451_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `logs`;
CREATE TABLE `logs` (`log_id` BIGINT, `ip` VARCHAR(255), `status_code` BIGINT);
INSERT INTO `logs` VALUES ('1', '192.168.1.1', '200');
INSERT INTO `logs` VALUES ('2', '256.1.2.3', '404');
INSERT INTO `logs` VALUES ('3', '192.168.001.1', '200');
INSERT INTO `logs` VALUES ('4', '192.168.1.1', '200');
INSERT INTO `logs` VALUES ('5', '192.168.1', '500');
INSERT INTO `logs` VALUES ('6', '256.1.2.3', '404');
INSERT INTO `logs` VALUES ('7', '192.168.001.1', '200');

-- Expected output:
--   ip | invalid_count
--   256.1.2.3 | 2
--   192.168.001.1 | 2
--   192.168.1 | 1
WITH CTE AS (
	SELECT ip, log_id,
	COUNT(1) OVER(PARTITION BY log_id) total_octet,
	SUM(CASE WHEN element_octet LIKE '0%' AND LENGTH(element_octet) > 1  THEN 1 ELSE 0 END) OVER(PARTITION BY log_id) total_zero_first,
	MAX(element_octet :: INT) OVER(PARTITION BY log_id) max_octet
	FROM(
			SELECT log_id, ip, status_code,unnest ( string_to_array (ip, '.')) element_octet
			FROM logs
	)sub
)
SELECT  ip, COUNT(DISTINCT log_id) invalid_count 
FROM CTE
WHERE ip NOT IN (
 	SELECT ip 
	FROM CTE
	WHERE total_zero_first = 0
	AND max_octet < 256
	AND total_octet = 4
)
GROUP BY ip
ORDER BY invalid_count DESC , ip DESC;
