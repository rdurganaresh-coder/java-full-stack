-- Test script (MySQL 8) for: Queries Quality and Percentage
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_1211_test;
USE lc_1211_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Queries`;
CREATE TABLE `Queries` (`query_name` VARCHAR(255), `result` VARCHAR(255), `position` BIGINT, `rating` BIGINT);
INSERT INTO `Queries` VALUES ('Dog', 'Golden Retriever', '1', '5');
INSERT INTO `Queries` VALUES ('Dog', 'German Shepherd', '2', '5');
INSERT INTO `Queries` VALUES ('Dog', 'Mule', '200', '1');
INSERT INTO `Queries` VALUES ('Cat', 'Shirazi', '5', '2');
INSERT INTO `Queries` VALUES ('Cat', 'Siamese', '3', '3');
INSERT INTO `Queries` VALUES ('Cat', 'Sphynx', '7', '4');

-- Expected output:
--   query_name | quality | poor_query_percentage
--   Dog | 2.50 | 33.33
--   Cat | 0.66 | 33.33
SELECT query_name, 
    ROUND(AVG(rating/position),2) AS quality,
    ROUND((SUM(CASE WHEN rating<3 THEN 1 ELSE 0 END) / count(*)) * 100,2) AS poor_query_percentage
FROM queries
GROUP BY query_name;
