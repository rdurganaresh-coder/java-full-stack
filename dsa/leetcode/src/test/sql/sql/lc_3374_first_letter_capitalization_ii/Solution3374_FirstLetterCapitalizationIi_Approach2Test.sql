-- Test script (MySQL 8) for: First Letter Capitalization II
-- Run the whole file, then compare each result with the expected table in the comment.
CREATE DATABASE IF NOT EXISTS lc_3374_test;
USE lc_3374_test;

-- ===== Example 1 =====
DROP TABLE IF EXISTS `user_content`;
CREATE TABLE `user_content` (`content_id` BIGINT, `content_text` VARCHAR(255));
INSERT INTO `user_content` VALUES ('1', 'hello world of SQL');
INSERT INTO `user_content` VALUES ('2', 'the QUICK-brown fox');
INSERT INTO `user_content` VALUES ('3', 'modern-day DATA science');
INSERT INTO `user_content` VALUES ('4', 'web-based FRONT-end development');

-- Expected output:
--   content_id | original_text | converted_text
--   1 | hello world of SQL | Hello World Of Sql
--   2 | the QUICK-brown fox | The Quick-Brown Fox
--   3 | modern-day DATA science | Modern-Day Data Science
--   4 | web-based FRONT-end development | Web-Based Front-End Development
WITH RECURSIVE sub(id, text, length) AS (
  SELECT content_id, content_text, LENGTH(content_text)
  FROM user_content
), 
char_table AS (
  SELECT id, 1 AS text_index, SUBSTRING(text, 1, 1) AS c, text, length
  FROM sub
  UNION ALL
  SELECT id, text_index + 1, SUBSTRING(text, text_index + 1, 1), text, length
  FROM char_table
  WHERE text_index + 1 <= length  -- Stop when we reach full string length
), 
sub2 AS (
  SELECT id, text_index, text, length, c,
         LAG(c, 1, ' ') OVER (PARTITION BY id ORDER BY text_index) AS prev_char
  FROM char_table
), 
sub3 AS (
  SELECT id, text_index, text, length, c, prev_char,
    CASE
      WHEN prev_char = ' ' OR (prev_char = '-' AND c BETWEEN 'a' AND 'z') THEN UPPER(c)
      
      WHEN prev_char BETWEEN 'A' AND 'Z' AND c BETWEEN 'A' AND 'Z' THEN LOWER(c)
      
      ELSE c
    END AS next_char
  FROM sub2
)

SELECT id AS content_id,
       text AS original_text,
       GROUP_CONCAT(next_char ORDER BY text_index SEPARATOR '') AS converted_text
FROM sub3
GROUP BY id;
