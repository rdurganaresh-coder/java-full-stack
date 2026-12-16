-- Problem: First Letter Capitalization II
-- Approach 2/2: Recursive  |||||||||||||||||||||||| AVS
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

WITH RECURSIVE sub(id, text, length) AS (
  SELECT content_id, content_text, LENGTH(content_text)
  FROM user_content
), 
char_table AS (
  -- Base case: Extract first character
  SELECT id, 1 AS text_index, SUBSTRING(text, 1, 1) AS c, text, length
  FROM sub
  UNION ALL
  -- Recursive case: Extract next character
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
      -- Convert to uppercase if previous character is a space or hyphen and current is lowercase
      WHEN prev_char = ' ' OR (prev_char = '-' AND c BETWEEN 'a' AND 'z') THEN UPPER(c)
      
      -- Convert to lowercase if previous character is uppercase and current is uppercase
      WHEN prev_char BETWEEN 'A' AND 'Z' AND c BETWEEN 'A' AND 'Z' THEN LOWER(c)
      
      -- Keep character as is if no conversion is needed
      ELSE c
    END AS next_char
  FROM sub2
)

SELECT id AS content_id,
       text AS original_text,
       GROUP_CONCAT(next_char ORDER BY text_index SEPARATOR '') AS converted_text
FROM sub3
GROUP BY id;
