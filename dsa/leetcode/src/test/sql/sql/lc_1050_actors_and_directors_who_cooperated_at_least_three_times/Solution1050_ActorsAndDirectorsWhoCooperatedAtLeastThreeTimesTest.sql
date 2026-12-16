-- Test script (MySQL 8) for: Actors and Directors Who Cooperated At Least Three Times
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_1050_test;
USE lc_1050_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `ActorDirector`;
CREATE TABLE `ActorDirector` (`actor_id` BIGINT, `director_id` BIGINT, `timestamp` BIGINT);
INSERT INTO `ActorDirector` VALUES ('1', '1', '0');
INSERT INTO `ActorDirector` VALUES ('1', '1', '1');
INSERT INTO `ActorDirector` VALUES ('1', '1', '2');
INSERT INTO `ActorDirector` VALUES ('1', '2', '3');
INSERT INTO `ActorDirector` VALUES ('1', '2', '4');
INSERT INTO `ActorDirector` VALUES ('2', '1', '5');
INSERT INTO `ActorDirector` VALUES ('2', '1', '6');

-- Expected output:
--   actor_id | director_id
--   1 | 1
SELECT actor_id,director_id from ActorDirector
GROUP BY actor_id,director_id
HAVING Count(actor_id = director_id) >=3;
