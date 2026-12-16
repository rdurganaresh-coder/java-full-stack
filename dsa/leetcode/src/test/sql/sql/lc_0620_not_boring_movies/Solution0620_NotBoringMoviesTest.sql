-- Test script (MySQL 8) for: Not Boring Movies
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_620_test;
USE lc_620_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `Cinema`;
CREATE TABLE `Cinema` (`id` BIGINT, `movie` VARCHAR(255), `description` VARCHAR(255), `rating` DECIMAL(20,5));
INSERT INTO `Cinema` VALUES ('1', 'War', 'great 3D', '8.9');
INSERT INTO `Cinema` VALUES ('2', 'Science', 'fiction', '8.5');
INSERT INTO `Cinema` VALUES ('3', 'irish', 'boring', '6.2');
INSERT INTO `Cinema` VALUES ('4', 'Ice song', 'Fantacy', '8.6');
INSERT INTO `Cinema` VALUES ('5', 'House card', 'Interesting', '9.1');

-- Expected output:
--   id | movie | description | rating
--   5 | House card | Interesting | 9.1
--   1 | War | great 3D | 8.9
SELECT *
FROM cinema c
WHERE c.id % 2 =1 
    AND 
    c.description != 'boring'
ORDER BY c.rating DESC;
