-- Problem: First Letter Capitalization II
-- Approach 1/2: (NEW) | ALL TESTCASE PASSED ✅ | EXPLAINED 
-- Source: https://leetcode.com/problems/first-letter-capitalization-ii/

/**
 * [PROBLEM STATEMENT]
 * #3374 - First Letter Capitalization II (Hard)
 *
 * Table: user_content
 *
 * +--------------+---------+
 * | Column Name  | Type    |
 * +--------------+---------+
 * | content_id   | int     |
 * | content_text | varchar |
 * +--------------+---------+
 * content_id is the unique key for this table.
 * Each row contains a unique ID and the corresponding text content.
 *
 * A word is a maximal non-empty sequence of characters that does not contain a space.
 *
 * Write a solution to transform the text in the content_text column by applying the following rules to each
 * word:
 *
 * - If the word starts with a character that is not an English letter, leave the entire word unchanged.
 *
 * - Otherwise, if the word consists of two or more non-empty parts of English letters connected by hyphens
 * -, convert the first letter of each part to uppercase and the remaining letters of each part to
 * lowercase. For example, top-rated becomes Top-Rated and FR-ONT-end becomes Fr-Ont-End.
 *
 * - Otherwise, convert the first letter of the word to uppercase and all remaining English letters to
 * lowercase. Any special characters remain unchanged.
 *
 * All other formatting and spacing must remain unchanged.
 *
 * Return the result table that includes both the original content_text and the modified text following the
 * above rules.
 *
 * The result format is in the following example.
 *
 * Example:
 *
 * Input:
 *
 * user_content table:
 *
 * +------------+---------------------------------+
 * | content_id | content_text                    |
 * +------------+---------------------------------+
 * | 1          | hello world of SQL              |
 * | 2          | the QUICK-brown fox             |
 * | 3          | modern-day DATA science         |
 * | 4          | web-based FRONT-end development |
 * +------------+---------------------------------+
 *
 * Output:
 *
 * +------------+---------------------------------+---------------------------------+
 * | content_id | original_text                   | converted_text                  |
 * +------------+---------------------------------+---------------------------------+
 * | 1          | hello world of SQL              | Hello World Of Sql              |
 * | 2          | the QUICK-brown fox             | The Quick-Brown Fox             |
 * | 3          | modern-day DATA science         | Modern-Day Data Science         |
 * | 4          | web-based FRONT-end development | Web-Based Front-End Development |
 * +------------+---------------------------------+---------------------------------+
 *
 * Explanation:
 *
 * - For content_id = 1:
 *
 * - Each word's first letter is capitalized: "Hello World Of Sql".
 *
 * - For content_id = 2:
 *
 * - The hyphenated word "QUICK-brown" becomes "Quick-Brown".
 *
 * - Other words follow the normal capitalization rules.
 *
 * - For content_id = 3:
 *
 * - The hyphenated word "modern-day" becomes "Modern-Day".
 *
 * - "DATA" is converted to "Data".
 *
 * - For content_id = 4:
 *
 * - "web-based" becomes "Web-Based".
 *
 * - "FRONT-end" becomes "Front-End".
 *
 * Constraints:
 *
 * - content_text contains only English letters, spaces, and the characters \, @, -, /, ^, and ,.
 */

-- Split every string into one character per row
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
        -- increment word_idx when current char is space
        word_idx + CASE WHEN ch = ' ' THEN 1 ELSE 0 END
    FROM chars
    WHERE pos < len
),

-- For each word, check if it has exactly 1 '-' 
-- AND '-' is not at position 1 of that word
word_info AS (
    SELECT 
        content_id,
        word_idx,
        SUM(CASE WHEN ch = '-' THEN 1 ELSE 0 END) AS hyphen_count,
        MIN(pos) AS word_start_pos, -- first position of word
        MIN(CASE WHEN ch = '-' THEN pos ELSE NULL END) 
        AS first_hyphen_pos -- position of first '-'
        -- '-' is leading if it appears at 1st position of the word
        -- (word_start_pos <> first_hyphen+pos) [TO CHECK]
    FROM chars c
    GROUP BY content_id, word_idx
)

-- Reconstruct Sentence (FINAL)
SELECT
    c.content_id,
    MAX(u.content_text) AS original_text,
    GROUP_CONCAT(
        CASE
            -- First character
            WHEN c.pos = 1
                THEN UPPER(c.ch)

            -- Previous character is space
            WHEN SUBSTRING(c.txt, c.pos-1, 1) = ' '
                THEN UPPER(c.ch)

            -- (Previous char is '-') AND (word has exactly 1 '-'), 
            -- AND (that '-' is NOT Leading the word)
            WHEN SUBSTRING(c.txt, c.pos-1, 1) = '-'
                AND wi.hyphen_count = 1
                AND wi.first_hyphen_pos <> wi.word_start_pos
                THEN UPPER(c.ch)

            -- Everything else remains lowercase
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
