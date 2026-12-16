-- Test script (MySQL 8) for: Biggest Single Number
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_619_test;
USE lc_619_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `MyNumbers`;
CREATE TABLE `MyNumbers` (`num` BIGINT);
INSERT INTO `MyNumbers` VALUES ('8');
INSERT INTO `MyNumbers` VALUES ('8');
INSERT INTO `MyNumbers` VALUES ('3');
INSERT INTO `MyNumbers` VALUES ('3');
INSERT INTO `MyNumbers` VALUES ('1');
INSERT INTO `MyNumbers` VALUES ('4');
INSERT INTO `MyNumbers` VALUES ('5');
INSERT INTO `MyNumbers` VALUES ('6');

-- Expected output:
--   num
--   6
SELECT MAX(num) AS num
FROM MyNumbers
WHERE num IN (
    SELECT num
    FROM MyNumbers
    GROUP BY num
    HAVING COUNT(num) = 1
);

-- ===== Example 2 =====
DROP TABLE IF EXISTS `MyNumbers`;
CREATE TABLE `MyNumbers` (`num` BIGINT);
INSERT INTO `MyNumbers` VALUES ('8');
INSERT INTO `MyNumbers` VALUES ('8');
INSERT INTO `MyNumbers` VALUES ('7');
INSERT INTO `MyNumbers` VALUES ('7');
INSERT INTO `MyNumbers` VALUES ('3');
INSERT INTO `MyNumbers` VALUES ('3');
INSERT INTO `MyNumbers` VALUES ('3');

-- Expected output:
--   num
--   null
SELECT MAX(num) AS num
FROM MyNumbers
WHERE num IN (
    SELECT num
    FROM MyNumbers
    GROUP BY num
    HAVING COUNT(num) = 1
);
