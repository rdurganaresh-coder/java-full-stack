<a id="top"></a>

[← Back to SQL & Database](../../README.md)

<div align="center">

# 🧩 #3475 — DNA Pattern Recognition

### *SQL & Database · Database*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/SQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 🗄️ SQL Query File(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3475** | 🟡 Medium | Database | [`Solution3475_DnaPatternRecognition_Approach1.sql`](./Solution3475_DnaPatternRecognition_Approach1.sql) · [`Solution3475_DnaPatternRecognition_Approach2.sql`](./Solution3475_DnaPatternRecognition_Approach2.sql) | [Open Problem](https://leetcode.com/problems/dna-pattern-recognition/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**🗄️ SQL Queries**](#-sql-queries) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Table: `Samples`
    
    
    +----------------+---------+
    | Column Name    | Type    | 
    +----------------+---------+
    | sample_id      | int     |
    | dna_sequence   | varchar |
    | species        | varchar |
    +----------------+---------+
    sample_id is the unique key for this table.
    Each row contains a DNA sequence represented as a string of characters (A, T, G, C) and the species it was collected from.
    

Biologists are studying basic patterns in DNA sequences. Write a solution to identify `sample_id` with the following patterns:

  * Sequences that **start** with **ATG** (a common **start codon**)
  * Sequences that **end** with either **TAA** , **TAG** , or **TGA** (**stop codons**)
  * Sequences containing the motif **ATAT** (a simple repeated pattern)
  * Sequences that have **at least** `3` **consecutive** **G** (like **GGG** or **GGGG**)



Return _the result table ordered by_ _sample_id in**ascending** order_.

The result format is in the following example.

**Example:**

**Input:**

Samples table:
    
    
    +-----------+------------------+-----------+
    | sample_id | dna_sequence     | species   |
    +-----------+------------------+-----------+
    | 1         | ATGCTAGCTAGCTAA  | Human     |
    | 2         | GGGTCAATCATC     | Human     |
    | 3         | ATATATCGTAGCTA   | Human     |
    | 4         | ATGGGGTCATCATAA  | Mouse     |
    | 5         | TCAGTCAGTCAG     | Mouse     |
    | 6         | ATATCGCGCTAG     | Zebrafish |
    | 7         | CGTATGCGTCGTA    | Zebrafish |
    +-----------+------------------+-----------+
    

**Output:**
    
    
    +-----------+------------------+-------------+-------------+------------+------------+------------+
    | sample_id | dna_sequence     | species     | has_start   | has_stop   | has_atat   | has_ggg    |
    +-----------+------------------+-------------+-------------+------------+------------+------------+
    | 1         | ATGCTAGCTAGCTAA  | Human       | 1           | 1          | 0          | 0          |
    | 2         | GGGTCAATCATC     | Human       | 0           | 0          | 0          | 1          |
    | 3         | ATATATCGTAGCTA   | Human       | 0           | 0          | 1          | 0          |
    | 4         | ATGGGGTCATCATAA  | Mouse       | 1           | 1          | 0          | 1          |
    | 5         | TCAGTCAGTCAG     | Mouse       | 0           | 0          | 0          | 0          |
    | 6         | ATATCGCGCTAG     | Zebrafish   | 0           | 1          | 1          | 0          |
    | 7         | CGTATGCGTCGTA    | Zebrafish   | 0           | 0          | 0          | 0          |
    +-----------+------------------+-------------+-------------+------------+------------+------------+
    

**Explanation:**

  * Sample 1 (ATGCTAGCTAGCTAA): 
    * Starts with ATG (has_start = 1)
    * Ends with TAA (has_stop = 1)
    * Does not contain ATAT (has_atat = 0)
    * Does not contain at least 3 consecutive 'G's (has_ggg = 0)
  * Sample 2 (GGGTCAATCATC): 
    * Does not start with ATG (has_start = 0)
    * Does not end with TAA, TAG, or TGA (has_stop = 0)
    * Does not contain ATAT (has_atat = 0)
    * Contains GGG (has_ggg = 1)
  * Sample 3 (ATATATCGTAGCTA): 
    * Does not start with ATG (has_start = 0)
    * Does not end with TAA, TAG, or TGA (has_stop = 0)
    * Contains ATAT (has_atat = 1)
    * Does not contain at least 3 consecutive 'G's (has_ggg = 0)
  * Sample 4 (ATGGGGTCATCATAA): 
    * Starts with ATG (has_start = 1)
    * Ends with TAA (has_stop = 1)
    * Does not contain ATAT (has_atat = 0)
    * Contains GGGG (has_ggg = 1)
  * Sample 5 (TCAGTCAGTCAG): 
    * Does not match any patterns (all fields = 0)
  * Sample 6 (ATATCGCGCTAG): 
    * Does not start with ATG (has_start = 0)
    * Ends with TAG (has_stop = 1)
    * Starts with ATAT (has_atat = 1)
    * Does not contain at least 3 consecutive 'G's (has_ggg = 0)
  * Sample 7 (CGTATGCGTCGTA): 
    * Does not start with ATG (has_start = 0)
    * Does not end with TAA, "TAG", or "TGA" (has_stop = 0)
    * Does not contain ATAT (has_atat = 0)
    * Does not contain at least 3 consecutive 'G's (has_ggg = 0)



**Note:**

  * The result is ordered by sample_id in ascending order
  * For each pattern, 1 indicates the pattern is present and 0 indicates it is not present

---

## 🗄️ SQL Queries

### 💡 Approach 1: DNA Pattern Recognition  — [`Solution3475_DnaPatternRecognition_Approach1.sql`](./Solution3475_DnaPatternRecognition_Approach1.sql)

#### 📝 Explanation

**Intuition**

We want to analyze DNA sequences and flag whether they contain important biological markers:
- Start codon (ATG)
- Stop codons (TAA, TAG, TGA)
- Repeated motifs like ATAT or GGG
Instead of searching manually, SQL conditions (LIKE, REGEXP_LIKE) help us efficiently detect these substrings directly in the database.

**Approach**

1. Column Selection
     → Pick sample_id, dna_sequence, and species.

2. Pattern Matching
- Use LIKE for simple prefix/suffix or substring checks.
- Use REGEXP_LIKE for flexible matching of multiple stop codons.

3. Feature Flags
 - Each CASE WHEN creates a binary flag (1 = present, 0 = absent).

4. Grouping
- Group by sample_id so that each DNA sequence is processed once.

**Complexity**

N = number of rows in Samples
M = average length of dna_sequence

Time complexity:

- Each LIKE or REGEXP_LIKE operation scans up to the full length of dna_sequence.
- So per row → O(M) work.
- For N rows → O(N × M)

Space complexity:
- Only a few extra columns (binary flags) are computed.
- No additional data structures.
- O(1)

_Explanation source: [original post](https://leetcode.com/problems/dna-pattern-recognition/solutions/7247620/)_

```sql
# Write your MySQL query statement below
select  sample_id, dna_sequence, species, 
   (case when dna_sequence like "ATG%" then 1  else 0 end) as has_start,
   (case when regexp_like (dna_sequence,"TAA$|TAG$|TGA$") then 1 else 0 end) as has_stop,
   (case when dna_sequence like "%ATAT%" then 1 else 0 end) as has_atat,
   (case when dna_sequence like "%GGG%" then 1 else 0 end) as has_ggg
from Samples
group by sample_id;
```

### 💡 Approach 2: [MYSQL] Simple REGEXP  — [`Solution3475_DnaPatternRecognition_Approach2.sql`](./Solution3475_DnaPatternRecognition_Approach2.sql)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->

- Select all columns from the samples table.
- Use the REGEXP functions to identify sequences that:
  - Start with the "ATG" start codon.
  - End with any of the stop codons "TAA", "TAG", or "TGA".
  - Contain the motif "ATAT".
  - Contain the motif "GGG".
- Sort the results by sample_id.

_Explanation source: [original post](https://leetcode.com/problems/dna-pattern-recognition/solutions/6488052/)_

```sql
# Write your MySQL query statement below
SELECT
    *,
    dna_sequence REGEXP '^ATG' AS has_start,
    dna_sequence REGEXP 'TAA$|TAG$|TGA$' AS has_stop,
    dna_sequence REGEXP 'ATAT' AS has_atat,
    dna_sequence REGEXP 'GGG' AS has_ggg
FROM samples
ORDER BY sample_id;
```

---

## 🧪 Test Classes

MySQL test scripts built from the statement examples; compare results with the expected tables.

- [`Solution3475_DnaPatternRecognition_Approach1Test.sql`](../../../../../../test/sql/sql/lc_3475_dna_pattern_recognition/Solution3475_DnaPatternRecognition_Approach1Test.sql)
- [`Solution3475_DnaPatternRecognition_Approach2Test.sql`](../../../../../../test/sql/sql/lc_3475_dna_pattern_recognition/Solution3475_DnaPatternRecognition_Approach2Test.sql)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
