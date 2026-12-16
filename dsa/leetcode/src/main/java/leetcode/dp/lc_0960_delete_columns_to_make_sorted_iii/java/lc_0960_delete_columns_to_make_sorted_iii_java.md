<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #960 — Delete Columns to Make Sorted III

### *Dynamic Programming · Array, String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#960** | 🔴 Hard | Array, String, Dynamic Programming | [`Solution0960_DeleteColumnsToMakeSortedIii_Approach1.java`](./Solution0960_DeleteColumnsToMakeSortedIii_Approach1.java) · [`Solution0960_DeleteColumnsToMakeSortedIii_Approach2.java`](./Solution0960_DeleteColumnsToMakeSortedIii_Approach2.java) · [`Solution0960_DeleteColumnsToMakeSortedIii_Approach3.java`](./Solution0960_DeleteColumnsToMakeSortedIii_Approach3.java) | [Open Problem](https://leetcode.com/problems/delete-columns-to-make-sorted-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of `n` strings `strs`, all of the same length.

We may choose any deletion indices, and we delete all the characters in those indices for each string.

For example, if we have `strs = ["abcdef","uvwxyz"]` and deletion indices `{0, 2, 3}`, then the final array after deletions is `["bef", "vyz"]`.

Suppose we chose a set of deletion indices `answer` such that after deletions, the final array has **every string (row) in lexicographic** order. (i.e., `(strs[0][0] <= strs[0][1] <= ... <= strs[0][strs[0].length - 1])`, and `(strs[1][0] <= strs[1][1] <= ... <= strs[1][strs[1].length - 1])`, and so on). Return _the minimum possible value of_ `answer.length`.

**Example 1:**
    
    
    **Input:** strs = ["babca","bbazb"]
    **Output:** 3
    **Explanation:** After deleting columns 0, 1, and 4, the final array is strs = ["bc", "az"].
    Both these rows are individually in lexicographic order (ie. strs[0][0] <= strs[0][1] and strs[1][0] <= strs[1][1]).
    Note that strs[0] > strs[1] - the array strs is not necessarily in lexicographic order.

**Example 2:**
    
    
    **Input:** strs = ["edcba"]
    **Output:** 4
    **Explanation:** If we delete less than 4 columns, the only row will not be lexicographically sorted.
    

**Example 3:**
    
    
    **Input:** strs = ["ghi","def","abc"]
    **Output:** 0
    **Explanation:** All rows are already lexicographically sorted.
    

**Constraints:**

  * `n == strs.length`
  * `1 <= n <= 100`
  * `1 <= strs[i].length <= 100`
  * `strs[i]` consists of lowercase English letters.


  *

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0960_DeleteColumnsToMakeSortedIii_Approach1.java`](./Solution0960_DeleteColumnsToMakeSortedIii_Approach1.java)

```java
import java.util.*;

public class Solution0960_DeleteColumnsToMakeSortedIii_Approach1 {
    public int minDeletionSize(String[] A) {
        int W = A[0].length();
        int[] dp = new int[W];
        Arrays.fill(dp, 1);
        for (int i = W-2; i >= 0; --i)
            search: for (int j = i+1; j < W; ++j) {
                for (String row: A)
                    if (row.charAt(i) > row.charAt(j))
                        continue search;

                dp[i] = Math.max(dp[i], 1 + dp[j]);
            }

        int kept = 0;
        for (int x: dp)
            kept = Math.max(kept, x);
        return W - kept;
    }
}
```

### 💡 Approach 2: ✅ OPTIMAL SOLUTION ✅  — [`Solution0960_DeleteColumnsToMakeSortedIii_Approach2.java`](./Solution0960_DeleteColumnsToMakeSortedIii_Approach2.java)

```java
import java.util.*;

public class Solution0960_DeleteColumnsToMakeSortedIii_Approach2 {
    public int minDeletionSize(String[] strs) {
        int n = strs[0].length(), m = strs.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (isValid(strs, j, i)) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
        }
        int max = 0;
        for (int val : dp) max = Math.max(max, val);
        return n - max;
    }

    private boolean isValid(String[] strs, int j, int i) {
        for (String s : strs) {
            if (s.charAt(j) > s.charAt(i)) return false;
        }
        return true;
    }
}
```

### 💡 Approach 3: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution0960_DeleteColumnsToMakeSortedIii_Approach3.java`](./Solution0960_DeleteColumnsToMakeSortedIii_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

We have an array of strings, all the same length, arranged like a table. We can delete entire columns (vertical slices), and after deletion, we want each row (each string) to be sorted in non-decreasing order within itself. We need to delete as few columns as possible.

**Key Insight:** Instead of thinking about which columns to delete, we think about which columns to keep. The columns we keep must form a sequence where, for every row, the characters are in non-decreasing order when read left to right. This is exactly like finding the longest increasing subsequence, but we must ensure the condition holds for every row simultaneously.

---

We can use dynamic programming. For each column, we ask: "What's the longest sequence of columns ending here that keeps all rows sorted?" Then we build up from there.

Think of it like building the tallest possible tower where each level is a column, and we can only stack a column on top of another if, in every row, the character in the lower column is less than or equal to the character in the upper column. We want the tallest tower, and then we delete the columns that aren't in it.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Analysis:**
- We have 5 columns. We want to keep as many as possible while keeping each row sorted.
- One optimal solution: keep columns 2 and 3 (0-based indexing).
- Then row 0 becomes "bc" (b ≤ c), row 1 becomes "az" (a ≤ z).
- We deleted 3 columns (0, 1, 4).
- **Answer:** 3

**💠 **Example 2**

**Analysis:**
- Only one row. The row itself is in decreasing order.
- To make it non-decreasing, we can only keep one column (any single column).
- So we must delete 4 columns.
- **Answer:** 4

**💠 **Example 3**

**Analysis:**
- Each row is already sorted: "ghi" (g≤h≤i), "def" (d≤e≤f), "abc" (a≤b≤c).
- We can keep all columns.
- **Answer:** 0

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: INITIALIZATION</span>**

- `n = s.length` → Number of strings (rows)
- `m = s[0].length()` → Number of columns (all strings have same length)
- `size = 0` → This variable is declared but not used in the DP logic (it might be a remnant; we can ignore it)
- `int[] dp = new int[m]` → Create DP array where `dp[i]` will store the length of the longest valid column sequence ending at column `i`

**What this means:**
- We have `n` rows and `m` columns.
- `dp[i]` will answer: "If I must include column `i` as the last column in my kept set, what's the maximum number of columns I can keep?"
- We initialize `dp` later in the code.

**Simply put:** We're setting up the workspace to build our solution step by step.

---

**<span style="color:#1E90FF">STEP 2: INITIALIZING DP ARRAY</span>**

- `for (int i = 0; i < m; i++)` → Loop over all columns
- `dp[i] = 1` → Initialize each `dp[i]` to 1

**Why 1?**
- Because the smallest valid sequence ending at column `i` is just column `i` by itself.
- If we only keep column `i`, then each row has just one character, which is trivially sorted.

**The intuition:** Every column is a valid "sequence" of length 1. We'll try to extend these sequences by adding more columns in front of them.

---

**<span style="color:#1E90FF">STEP 3: THE MAIN DP LOOPS</span>**

- `max_keep = 1` → Track the maximum `dp[i]` we see; start at 1 because we know each column alone gives length 1
- `for (int i = 0; i < m; i++)` → For each column `i` (as the ending column)
- `for (int j = 0; j < i; j++)` → For each column `j` that comes before `i`

**What's happening here:**
- We're considering column `i` as the last column in our kept set.
- We check all possible previous columns `j` to see if we can append column `i` after a sequence ending at `j`.
- If we can, then we might get a longer sequence ending at `i`.

**The analogy:** Imagine you're building a tower. You have a pile of blocks (columns). You try to place each block on top of every possible shorter tower, but only if the block fits (i.e., the rows remain sorted).

---

**<span style="color:#1E90FF">STEP 4: CHECKING IF COLUMNS ARE COMPATIBLE</span>**

- `boolean valid = true` → Assume columns `j` and `i` are compatible
- `for (int k = 0; k < n; k++)` → Check every row
- `if (s[k].charAt(j) > s[k].charAt(i))` → If in row `k`, the character in column `j` is greater than in column `i`
- `valid = false; break;` → Then we cannot put column `i` after column `j` (because that row would be out of order)

**What this means:**
- For column `i` to come after column `j` in our kept sequence, in every row, the character in column `j` must be less than or equal to the character in column `i`.
- If even one row has a larger character in column `j`, then keeping both columns would break the sorted order for that row.

**The key point:** The condition must hold for all rows. It's not enough for most rows to be okay — every single row must satisfy the condition.

---

**<span style="color:#1E90FF">STEP 5: UPDATING DP[i]</span>**

- `if (valid)` → If columns `j` and `i` are compatible (i.e., for every row, `s[k][j] <= s[k][i]`)
- `dp[i] = Math.max(dp[i], dp[j] + 1)` → Then we can extend the sequence ending at `j` by adding column `i`
- `dp[j] + 1` → Length of sequence ending at `j` plus one more column (column `i`)

**Why take the maximum?**
- There might be multiple `j` that are compatible with `i`.
- We want the longest possible sequence ending at `i`, so we take the maximum over all possible `j`.

**Example:** Suppose `dp[2] = 3` (a sequence of length 3 ending at column 2), and columns 2 and 5 are compatible. Then we can have a sequence of length 4 ending at column 5. But maybe column 3 also leads to a sequence of length 3, and columns 3 and 5 are compatible too. We take the best.

---

**<span style="color:#1E90FF">STEP 6: UPDATING MAX_KEEP</span>**

- `max_keep = Math.max(max_keep, dp[i])` → Update the global maximum length we've seen so far

**Why do this?**
- We need to know the length of the longest valid column sequence overall (not necessarily ending at a particular column).
- At the end, `max_keep` will be the maximum number of columns we can keep.

**Note:** The longest sequence might end at any column, so we track the maximum as we compute each `dp[i]`.

---

**<span style="color:#1E90FF">STEP 7: RETURNING THE RESULT</span>**

- `return m - max_keep` → We need to delete the columns that are not in the kept sequence

**What this means:**
- `m` is the total number of columns.
- `max_keep` is the maximum number of columns we can keep while satisfying the condition.
- So `m - max_keep` is the minimum number of columns we must delete.

**Example:** If we have 5 columns and we can keep 3 of them in a valid sequence, then we must delete 5 - 3 = 2 columns.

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

_Explanation source: [original post](https://leetcode.com/problems/delete-columns-to-make-sorted-iii/solutions/7430781/)_

```java
import java.util.*;

public class Solution0960_DeleteColumnsToMakeSortedIii_Approach3 {
    public int minDeletionSize(String[] s) {
        int n = s.length, m = s[0].length();
        int size = 0;
        int[] dp = new int[m];

        for (int i = 0; i < m; i++) {
            dp[i] = 1;
        }

        int max_keep = 1;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < i; j++) {
                boolean valid = true;
                for (int k = 0; k < n; k++) {
                    if (s[k].charAt(j) > s[k].charAt(i)) {
                        valid = false;
                        break;
                    }
                }
                if (valid) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            max_keep = Math.max(max_keep, dp[i]);
        }

        return m - max_keep;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0960_DeleteColumnsToMakeSortedIii_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0960_delete_columns_to_make_sorted_iii/java/Solution0960_DeleteColumnsToMakeSortedIii_Approach1Test.java)
- [`Solution0960_DeleteColumnsToMakeSortedIii_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0960_delete_columns_to_make_sorted_iii/java/Solution0960_DeleteColumnsToMakeSortedIii_Approach2Test.java)
- [`Solution0960_DeleteColumnsToMakeSortedIii_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0960_delete_columns_to_make_sorted_iii/java/Solution0960_DeleteColumnsToMakeSortedIii_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
