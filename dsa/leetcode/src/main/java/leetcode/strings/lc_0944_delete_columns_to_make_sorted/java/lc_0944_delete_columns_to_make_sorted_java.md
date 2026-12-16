<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #944 — Delete Columns to Make Sorted

### *Strings · Array, String, Longest Increasing Subsequence*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#944** | 🟢 Easy | Array, String, Longest Increasing Subsequence | [`Solution0944_DeleteColumnsToMakeSorted_Approach1.java`](./Solution0944_DeleteColumnsToMakeSorted_Approach1.java) · [`Solution0944_DeleteColumnsToMakeSorted_Approach2.java`](./Solution0944_DeleteColumnsToMakeSorted_Approach2.java) | [Open Problem](https://leetcode.com/problems/delete-columns-to-make-sorted/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of `n` strings `strs`, all of the same length.

The strings can be arranged such that there is one on each line, making a grid.

  * For example, `strs = ["abc", "bce", "cae"]` can be arranged as follows:


    
    
    abc
    bce
    cae
    

You want to **delete** the columns that are **not sorted lexicographically**. In the above example (**0-indexed**), columns 0 (`'a'`, `'b'`, `'c'`) and 2 (`'c'`, `'e'`, `'e'`) are sorted, while column 1 (`'b'`, `'c'`, `'a'`) is not, so you would delete column 1.

Return _the number of columns that you will delete_.

**Example 1:**
    
    
    **Input:** strs = ["cba","daf","ghi"]
    **Output:** 1
    **Explanation:** The grid looks as follows:
      cba
      daf
      ghi
    Columns 0 and 2 are sorted, but column 1 is not, so you only need to delete 1 column.
    

**Example 2:**
    
    
    **Input:** strs = ["a","b"]
    **Output:** 0
    **Explanation:** The grid looks as follows:
      a
      b
    Column 0 is the only column and is sorted, so you will not delete any columns.
    

**Example 3:**
    
    
    **Input:** strs = ["zyx","wvu","tsr"]
    **Output:** 3
    **Explanation:** The grid looks as follows:
      zyx
      wvu
      tsr
    All 3 columns are not sorted, so you will delete all 3.
    

**Constraints:**

  * `n == strs.length`
  * `1 <= n <= 100`
  * `1 <= strs[i].length <= 1000`
  * `strs[i]` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution0944_DeleteColumnsToMakeSorted_Approach1.java`](./Solution0944_DeleteColumnsToMakeSorted_Approach1.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We have an array of strings, all with the same length. We can imagine arranging them one under another to form a grid of characters. We need to check each column of this grid (the characters at the same position in every string) and count how many columns are NOT sorted in alphabetical order from top to bottom.

**Key Insight:** Instead of thinking about deleting or modifying anything, we're just counting "bad" columns. Each column can be checked independently - if we find even one pair of adjacent characters that are out of order (where a character below is smaller than the one above), that entire column fails and we count it.

---

We just need two loops. The outer loop goes through each column position, and the inner loop goes down through the rows, comparing each character with the one above it. If we ever find a character that's smaller than the one above it, that column is bad, we count it and move to the next column.

> Think of it like checking multiple elevator rides simultaneously. For each elevator (column), we want to make sure it only goes upward alphabetically as it goes down floors (rows). If at any floor the current letter is "lower" than the previous floor's letter, that elevator is broken.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Grid visualization:**

**Analysis:**
- Column 0: c, d, g → c → d → g (sorted, c < d < g)
- Column 1: b, a, h → b → a (NOT sorted, 'a' comes before 'b' alphabetically)
- Column 2: a, f, i → a → f → i (sorted)
- Only 1 column (column 1) is not sorted.
- **Answer:** 1

**💠 **Example 2**

**Grid visualization:**

**Analysis:**
- Only one column: a → b (sorted, a < b)
- **Answer:** 0

**💠 **Example 3**

**Grid visualization:**

**Analysis:**
- Column 0: z → w → t (NOT sorted, z > w)
- Column 1: y → v → s (NOT sorted, y > v)
- Column 2: x → u → r (NOT sorted, x > u)
- All 3 columns are not sorted.
- **Answer:** 3

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: GETTING DIMENSIONS</span>**

- **`n = s.length`** → Gets how many strings we have (number of rows in our grid).
- **`m = s[0].length()`** → Gets the length of the first string (all strings have same length, so this is number of columns).
- **Important:** `s` is an array (`String[]`), so `s.length` is a field, not a method. `s[0]` is a String, so `s[0].length()` is a method.

**<span style="color:#1E90FF">STEP 2: INITIALIZING COUNTER</span>**

- **`count`** will store how many columns we need to "delete" (count how many are not sorted).
- We start at 0 since we haven't found any bad columns yet.

**<span style="color:#1E90FF">STEP 3: OUTER LOOP - GOING THROUGH COLUMNS</span>**

- The variable name in the original code was `row_concrete` which is confusing - let's call it `col` (for column index).
- **`col < m`** → We check each column from 0 to m-1 (from leftmost to rightmost column).
- This loop handles one column at a time.

**<span style="color:#1E90FF">STEP 4: INNER LOOP - CHECKING ROWS IN CURRENT COLUMN</span>**

- **`row = 1`** → We start from the second row (index 1) because we need to compare with the row above.
- **`row < n`** → We go through all rows from the second one to the last one.
- For each column, we're checking if the characters go downward in alphabetical order.

**<span style="color:#1E90FF">STEP 5: COMPARING ADJACENT CHARACTERS</span>**

- **`s[row].charAt(col)`** → Gets the character at current row, current column.
- **`s[row - 1].charAt(col)`** → Gets the character at previous row, same column.
- **`<` comparison** → We check if current character comes BEFORE previous character alphabetically.
- In Java, characters are compared using their Unicode values. Since we're dealing with lowercase English letters, 'a' < 'b' < 'c'... < 'z' works correctly.

**<span style="color:#1E90FF">STEP 6: COUNTING AND BREAKING</span>**

- **`count++`** → If we found an out-of-order pair, this entire column is bad. We increment our counter.
- **`break`** → Crucial optimization! Once we find one violation in a column, we don't need to check the rest of that column. We immediately exit the inner loop and move to the next column.
- This is like finding a broken link in a chain - once you find one broken link, the whole chain is broken.

**<span style="color:#1E90FF">STEP 7: RETURNING RESULT</span>**

- After checking all columns, we return the total count of unsorted columns.
- If no columns were unsorted, `count` remains 0.

---

---

**🌐 Building a self-contained ecosystem from scratch, and also creating new algorithms/ideas.**

**Currently laying the **foundation**

- Writing the social **network core** in **C/Assembly**
  - my own **transcendent bridge at L2-L7 levels**
  - my own **onion router**, **firewall**, **cam_table (virtual)**, **lsm-tree** and etc.
- Writing secure **memset**, **malloc/calloc**, **msgid_cache**.

**...and much more**

**The channel will feature**

- Deep **breakdowns** of topics from **books/articles** etc.
- **Details** of **security/cryptography** implementation
- **Algorithm** explanations (**CLRS** in practice)
- **IEEE/RFC** and standards breakdowns
- Regular progress reports

**🔗 [Telegram (RUS)](https://t.me/dima853_code) | 🔗 [Telegram (ENG)](https://t.me/dima853_eng)**

*Currently also working on my own algorithms: data integrity verification, complex-unpredictable PRG, etc.*

_Explanation source: [original post](https://leetcode.com/problems/delete-columns-to-make-sorted/solutions/7425571/)_

```java
import java.util.*;

public class Solution0944_DeleteColumnsToMakeSorted_Approach1 {
    public int minDeletionSize(String[] s) {
        int n = s.length, m = s[0].length();
        int count = 0;

        for (int row_concrete = 0; row_concrete < m; row_concrete++) {
            for (int row = 1; row < n; row++) {
                if (s[row].charAt(row_concrete) < s[row - 1].charAt(row_concrete)) {
                    count++;
                    break;
                }
            }
        }

        return count;
    }
}
```

### 💡 Approach 2: 🌟 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0944_DeleteColumnsToMakeSorted_Approach2.java`](./Solution0944_DeleteColumnsToMakeSorted_Approach2.java)

#### 📝 Explanation

**🌟 Daily LeetCode Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

1. All strings have the same length.
   So the number of columns is `len(strs[0])`.

2. I loop through each column from left to right.

3. For every column, I compare characters row by row:

   * If `strs[row][col] > strs[row + 1][col]`
   * Then this column is **not sorted**.

4. As soon as I find one violation in a column:

   * I increase the delete count.
   * I stop checking that column and move to the next one.

5. Finally, I return the total delete count.

---

_Explanation source: [original post](https://leetcode.com/problems/delete-columns-to-make-sorted/solutions/7425293/)_

```java
import java.util.*;

public class Solution0944_DeleteColumnsToMakeSorted_Approach2 {
    public int minDeletionSize(String[] strs) {
        int rows = strs.length;
        int cols = strs[0].length();
        int deletions = 0;

        for (int c = 0; c < cols; c++) {
            for (int r = 0; r < rows - 1; r++) {
                if (strs[r].charAt(c) > strs[r + 1].charAt(c)) {
                    deletions++;
                    break;
                }
            }
        }
        return deletions;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0944_DeleteColumnsToMakeSorted_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0944_delete_columns_to_make_sorted/java/Solution0944_DeleteColumnsToMakeSorted_Approach1Test.java)
- [`Solution0944_DeleteColumnsToMakeSorted_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0944_delete_columns_to_make_sorted/java/Solution0944_DeleteColumnsToMakeSorted_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
