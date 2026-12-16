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
WITH RECURSIVE cte AS (
    SELECT
        content_id,
        content_text,
        LENGTH(content_text) AS len
    FROM user_content
),

chars AS (
    SELECT      -- anchor
        content_id,
        1 AS pos,
        LOWER(SUBSTRING(content_text,1,1)) AS ch,
        LOWER(content_text) AS txt,
        len,
        0 AS word_idx
    FROM cte

    UNION ALL

    SELECT      -- recursive member
        content_id,
        pos + 1,
        LOWER(SUBSTRING(txt,pos+1,1)),
        txt,
        len,
        word_idx + CASE WHEN ch = ' ' THEN 1 ELSE 0 END
    FROM chars
    WHERE pos < len
),

word_info AS (
    SELECT 
        content_id,
        word_idx,
        SUM(CASE WHEN ch = '-' THEN 1 ELSE 0 END) AS hyphen_count,
        MIN(pos) AS word_start_pos, -- first position of word
        MIN(CASE WHEN ch = '-' THEN pos ELSE NULL END) 
        AS first_hyphen_pos -- position of first '-'
    FROM chars c
    GROUP BY content_id, word_idx
)

SELECT
    c.content_id,
    MAX(u.content_text) AS original_text,
    GROUP_CONCAT(
        CASE
            WHEN c.pos = 1
                THEN UPPER(c.ch)

            WHEN SUBSTRING(c.txt, c.pos-1, 1) = ' '
                THEN UPPER(c.ch)

            WHEN SUBSTRING(c.txt, c.pos-1, 1) = '-'
                AND wi.hyphen_count = 1
                AND wi.first_hyphen_pos <> wi.word_start_pos
                THEN UPPER(c.ch)

            ELSE c.ch
        END 
        ORDER BY c.pos
        SEPARATOR ''
    ) AS converted_text
FROM chars c
JOIN user_content u 
    ON c.content_id = u.content_id
JOIN word_info wi 
    ON c.content_id = wi.content_id AND c.word_idx = wi.word_idx
GROUP BY c.content_id
ORDER BY c.content_id;
