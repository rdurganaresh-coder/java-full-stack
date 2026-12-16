-- Test script (MySQL 8) for: Triangle Judgement
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_610_test;
USE lc_610_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Triangle`;
CREATE TABLE `Triangle` (`x` BIGINT, `y` BIGINT, `z` BIGINT);
INSERT INTO `Triangle` VALUES ('13', '15', '30');
INSERT INTO `Triangle` VALUES ('10', '20', '15');

-- Expected output:
--   x | y | z | triangle
--   13 | 15 | 30 | No
--   10 | 20 | 15 | Yes
select x, y, z, 
if(x+y>z and x+z>y and y+z>x, 'Yes', 'No' ) as triangle
from Triangle;
