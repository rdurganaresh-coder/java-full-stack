-- Test script (MySQL 8) for: Tree Node
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_608_test;
USE lc_608_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Tree`;
CREATE TABLE `Tree` (`id` BIGINT, `p_id` BIGINT);
INSERT INTO `Tree` VALUES ('1', NULL);
INSERT INTO `Tree` VALUES ('2', '1');
INSERT INTO `Tree` VALUES ('3', '1');
INSERT INTO `Tree` VALUES ('4', '2');
INSERT INTO `Tree` VALUES ('5', '2');

-- Expected output:
--   id | type
--   1 | Root
--   2 | Inner
--   3 | Leaf
--   4 | Leaf
--   5 | Leaf
SELECT id,

    CASE 
        WHEN p_id IS NULL THEN 'Root'
        WHEN id IN (SELECT p_id FROM Tree)THEN 'Inner'
        ELSE 'Leaf'
        END AS type
 FROM Tree;

-- ===== Example 2 =====
DROP TABLE IF EXISTS `Tree`;
CREATE TABLE `Tree` (`id` BIGINT, `p_id` VARCHAR(255));
INSERT INTO `Tree` VALUES ('1', NULL);

-- Expected output:
--   id | type
--   1 | Root
SELECT id,

    CASE 
        WHEN p_id IS NULL THEN 'Root'
        WHEN id IN (SELECT p_id FROM Tree)THEN 'Inner'
        ELSE 'Leaf'
        END AS type
 FROM Tree;
