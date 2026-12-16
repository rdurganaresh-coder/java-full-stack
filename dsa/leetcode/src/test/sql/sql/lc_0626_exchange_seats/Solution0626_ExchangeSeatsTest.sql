-- Test script (MySQL 8) for: Exchange Seats
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_626_test;
USE lc_626_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Seat`;
CREATE TABLE `Seat` (`id` BIGINT, `student` VARCHAR(255));
INSERT INTO `Seat` VALUES ('1', 'Abbot');
INSERT INTO `Seat` VALUES ('2', 'Doris');
INSERT INTO `Seat` VALUES ('3', 'Emerson');
INSERT INTO `Seat` VALUES ('4', 'Green');
INSERT INTO `Seat` VALUES ('5', 'Jeames');

-- Expected output:
--   id | student
--   1 | Doris
--   2 | Abbot
--   3 | Green
--   4 | Emerson
--   5 | Jeames
select case when id % 2 =1 and id+1 in (select id from Seat) then id+1
            when id % 2 =0 then id-1
            else id
        end as id, student
        from Seat
        order by id;
