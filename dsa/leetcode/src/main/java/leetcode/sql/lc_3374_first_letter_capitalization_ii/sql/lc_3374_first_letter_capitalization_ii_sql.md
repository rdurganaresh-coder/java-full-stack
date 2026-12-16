<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #3374 — First Letter Capitalization II

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3374** | 🔴 Hard | Database | [`Solution3374_FirstLetterCapitalizationIi_Approach1.sql`](./Solution3374_FirstLetterCapitalizationIi_Approach1.sql) · [`Solution3374_FirstLetterCapitalizationIi_Approach2.sql`](./Solution3374_FirstLetterCapitalizationIi_Approach2.sql) | [Open Problem](https://leetcode.com/problems/first-letter-capitalization-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `user_content`
    
    
    +--------------+---------+
    | Column Name  | Type    |
    +--------------+---------+
    | content_id   | int     |
    | content_text | varchar |
    +--------------+---------+
    content_id is the unique key for this table.
    Each row contains a unique ID and the corresponding text content.
    

A **word** is a maximal non-empty sequence of characters that does not contain a space.

Write a solution to transform the text in the `content_text` column by applying the following rules to each word:

  * If the word starts with a character that is **not** an English letter, leave the entire word **unchanged**.
  * Otherwise, if the word consists of two or more non-empty parts of English letters connected by hyphens `-`, convert the **first letter of each part** to uppercase and the **remaining letters of each part** to lowercase. For example, `top-rated` becomes `Top-Rated` and `FR-ONT-end` becomes `Fr-Ont-End`.
  * Otherwise, convert the **first letter** of the word to uppercase and all **remaining English letters** to lowercase. Any special characters remain unchanged.



All other **formatting** and **spacing** must remain **unchanged**.

Return _the result table that includes both the original`content_text` and the modified text following the above rules_.

The result format is in the following example.

**Example:**

**Input:**

user_content table:
    
    
    +------------+---------------------------------+
    | content_id | content_text                    |
    +------------+---------------------------------+
    | 1          | hello world of SQL              |
    | 2          | the QUICK-brown fox             |
    | 3          | modern-day DATA science         |
    | 4          | web-based FRONT-end development |
    +------------+---------------------------------+
    

**Output:**
    
    
    +------------+---------------------------------+---------------------------------+
    | content_id | original_text                   | converted_text                  |
    +------------+---------------------------------+---------------------------------+
    | 1          | hello world of SQL              | Hello World Of Sql              |
    | 2          | the QUICK-brown fox             | The Quick-Brown Fox             |
    | 3          | modern-day DATA science         | Modern-Day Data Science         |
    | 4          | web-based FRONT-end development | Web-Based Front-End Development |
    +------------+---------------------------------+---------------------------------+
    

**Explanation:**

  * For content_id = 1: 
    * Each word's first letter is capitalized: "Hello World Of Sql".
  * For content_id = 2: 
    * The hyphenated word "QUICK-brown" becomes "Quick-Brown".
    * Other words follow the normal capitalization rules.
  * For content_id = 3: 
    * The hyphenated word "modern-day" becomes "Modern-Day".
    * "DATA" is converted to "Data".
  * For content_id = 4: 
    * "web-based" becomes "Web-Based".
    * "FRONT-end" becomes "Front-End".



**Constraints:**

  * `content_text` contains only English letters, spaces, and the characters `\`, `@`, `-`, `/`, `^`, and `,`.

---

## 🗄️ SQL Queries

### 💡 Approach 1: (NEW) | ALL TESTCASE PASSED ✅ | EXPLAINED  — [`Solution3374_FirstLetterCapitalizationIi_Approach1.sql`](./Solution3374_FirstLetterCapitalizationIi_Approach1.sql)

#### 📝 Explanation

**First Letter Capitalization II (LeetCode SQL) — Explanation (All Test Cases Passed)**

**Difficulty**

**Hard** (Not because of SQL syntax, but because we need to simulate looping through a string in SQL.)

---

**Approach**

The biggest challenge is that **SQL cannot iterate over characters like Python or Java**.

Normally we'd write something like:

SQL has no such loop.

Instead, we convert every string into **one row per character**, process each character individually, and finally glue everything back together.

The overall workflow is:

This **Split → Process → Join** pattern is extremely useful for difficult SQL string problems.

---

**Step 1 — Store String Length**

Nothing complicated here.

We simply store the length because recursion needs to know **when to stop**.

Example:

|Sentence|Length|
|---------|------|
|hello world|11|

---

**Step 2 — Split Every String Into Characters**

This is the heart of the solution.

Instead of processing

we transform it into

|Position|Character|
|---------|----------|
|1|h|
|2|e|
|3|l|
|4|l|
|5|o|
|6|space|
|7|w|
|8|o|
|9|r|
|10|l|
|11|d|

Now SQL can process characters exactly like rows.

---

**Anchor Query**

The recursion starts with only the **first character**.

Example:

becomes

|Position|Character|Word Index|
|---------|----------|----------|
|1|h|0|

Notice we immediately convert the **entire string to lowercase**.

Why?

Because now every character starts lowercase.

Later, we only uppercase characters that should be capitalized.

This makes the logic much simpler.

---

**Recursive Query**

Every recursive iteration simply moves one character ahead.

Visualization:

At every step we know

- Current position
- Current character
- Which word this character belongs to

---

**Understanding `word_idx`**

This was probably the most important trick.

Initially

Characters

all belong to word **0**.

When recursion reaches

this line

becomes true.

Therefore the **next character** belongs to the next word.

Example:

During recursion

After space

After another space

Final visualization

|Word|Word Index|
|----|----------|
|hello|0|
|world|1|
|sql|2|

---

**Why Didn't We Use a Window Function?**

Originally we tried something like

to generate word numbers.

That also works.

However, since recursion already visits every character in order, we simply **carry the current word number** during recursion itself.

That removes the need for another window function and keeps everything inside one recursive pass.

---

**Step 3 — Analyze Every Word**

At this point every character already knows

Now we group by

Each word becomes one group.

Example:

Groups become

---

**Information We Calculate Per Word**

**1. Number of Hyphens**

Example

|Word|Hyphen Count|
|----|------------|
|modern-day|1|
|foo--bar|2|
|-baz|1|
|hello|0|

---

**2. Starting Position Of Word**

Example

|Word|Starts At|
|----|----------|
|hello|1|
|world|7|

---

**3. Position Of First Hyphen**

Example

Example

That immediately tells us

> This hyphen is the first character of the word.

---

**Why Do We Need These Three Values?**

Simple solutions fail hidden test cases.

Example

should become

because

- Exactly one hyphen
- Hyphen is inside the word

---

But

should become

NOT

because

---

Likewise

should remain

because the hyphen is already the first character.

---

Therefore before capitalizing after '-'

we check

Only then do we uppercase the next character.

---

**Step 4 — Rebuild The Sentence**

At this stage every row is still just

We reconstruct the sentence using

Example

becomes

Again

becomes

---

**Character Processing Rules**

Everything happens inside one CASE statement.

---

**Rule 1 — First Character**

Always **Capitalize**.

Example

---

**Rule 2 — Previous Character Is Space**

Start of a new word.

**Capitalize**.

Example

---

**Rule 3 — Previous Character Is Hyphen**

Capitalize **only if**

- Word contains exactly ONE hyphen
- Hyphen is NOT the first character

Example

---

Example

No capitalization after second hyphen.

---

Example

No capitalization because the hyphen begins the word.

---

**Rule 4**

Everything else stays lowercase.

---

**Biggest Takeaway**

The actual lesson of this problem is **not title-casing strings.**

It is learning one reusable SQL pattern.

---

_Explanation source: [original post](https://leetcode.com/problems/first-letter-capitalization-ii/solutions/8361692/)_

```sql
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
```

### 💡 Approach 2: Recursive  |||||||||||||||||||||||| AVS — [`Solution3374_FirstLetterCapitalizationIi_Approach2.sql`](./Solution3374_FirstLetterCapitalizationIi_Approach2.sql)

```sql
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
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution3374_FirstLetterCapitalizationIi_Approach1Test.sql`](../../../../../../test/sql/sql/lc_3374_first_letter_capitalization_ii/Solution3374_FirstLetterCapitalizationIi_Approach1Test.sql)
- [`Solution3374_FirstLetterCapitalizationIi_Approach2Test.sql`](../../../../../../test/sql/sql/lc_3374_first_letter_capitalization_ii/Solution3374_FirstLetterCapitalizationIi_Approach2Test.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
