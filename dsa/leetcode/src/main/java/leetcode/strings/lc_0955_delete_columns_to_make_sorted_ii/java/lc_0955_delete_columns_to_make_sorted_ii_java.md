<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #955 — Delete Columns to Make Sorted II

### *Strings · Array, String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#955** | 🟡 Medium | Array, String, Greedy | [`Solution0955_DeleteColumnsToMakeSortedIi_Approach1.java`](./Solution0955_DeleteColumnsToMakeSortedIi_Approach1.java) · [`Solution0955_DeleteColumnsToMakeSortedIi_Approach2.java`](./Solution0955_DeleteColumnsToMakeSortedIi_Approach2.java) · [`Solution0955_DeleteColumnsToMakeSortedIi_Approach3.java`](./Solution0955_DeleteColumnsToMakeSortedIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/delete-columns-to-make-sorted-ii/) |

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

Suppose we chose a set of deletion indices `answer` such that after deletions, the final array has its elements in **lexicographic** order (i.e., `strs[0] <= strs[1] <= strs[2] <= ... <= strs[n - 1]`). Return _the minimum possible value of_ `answer.length`.

**Example 1:**
    
    
    **Input:** strs = ["ca","bb","ac"]
    **Output:** 1
    **Explanation:** 
    After deleting the first column, strs = ["a", "b", "c"].
    Now strs is in lexicographic order (ie. strs[0] <= strs[1] <= strs[2]).
    We require at least 1 deletion since initially strs was not in lexicographic order, so the answer is 1.
    

**Example 2:**
    
    
    **Input:** strs = ["xc","yb","za"]
    **Output:** 0
    **Explanation:** 
    strs is already in lexicographic order, so we do not need to delete anything.
    Note that the rows of strs are not necessarily in lexicographic order:
    i.e., it is NOT necessarily true that (strs[0][0] <= strs[0][1] <= ...)
    

**Example 3:**
    
    
    **Input:** strs = ["zyx","wvu","tsr"]
    **Output:** 3
    **Explanation:** We have to delete every column.
    

**Constraints:**

  * `n == strs.length`
  * `1 <= n <= 100`
  * `1 <= strs[i].length <= 100`
  * `strs[i]` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: ✅ OPTIMAL APPROACH ✅ ⚡ CODE WITH EXPLANATION ⚡ — [`Solution0955_DeleteColumnsToMakeSortedIi_Approach1.java`](./Solution0955_DeleteColumnsToMakeSortedIi_Approach1.java)

```java
import java.util.*;

public class Solution0955_DeleteColumnsToMakeSortedIi_Approach1 {
    public int minDeletionSize(String[] strs) {
        int n = strs.length;
        int m = strs[0].length();

        // Convert strings to char arrays once
        // This avoids repeated charAt() calls inside nested loops
        char[][] a = new char[n][];
        for (int i = 0; i < n; i++) {
            a[i] = strs[i].toCharArray();
        }

        // resolved[i] = true means:
        // strs[i] is already strictly smaller than strs[i+1]
        // considering previously kept columns
        boolean[] resolved = new boolean[n - 1];

        // Number of adjacent row pairs whose order is still undecided
        int unresolved = n - 1;

        int deletions = 0;

        // Process columns left to right
        for (int col = 0; col < m && unresolved > 0; col++) {
            boolean needDelete = false;

            // Check if keeping this column breaks lexicographical order
            for (int row = 0; row < n - 1; row++) {
                // Only compare rows whose order is not yet fixed
                if (!resolved[row] && a[row][col] > a[row + 1][col]) {
                    needDelete = true;
                    break;
                }
            }

            // If this column violates order, delete it
            if (needDelete) {
                deletions++;
                continue;
            }

            // Otherwise, update which row pairs become strictly ordered
            for (int row = 0; row < n - 1; row++) {
                if (!resolved[row] && a[row][col] < a[row + 1][col]) {
                    resolved[row] = true;
                    unresolved--;
                }
            }
        }

        return deletions;
    }
}
```

### 💡 Approach 2: 🌟 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0955_DeleteColumnsToMakeSortedIi_Approach2.java`](./Solution0955_DeleteColumnsToMakeSortedIi_Approach2.java)

#### 📝 Explanation

**🌟 Daily LeetCode Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

I solved this problem using a **greedy approach**.

Step by step, this is what I did:

1. I compare strings **column by column**, from left to right.
2. I keep a boolean array `sorted[]`:

   * `sorted[i] = true` means `strs[i]` and `strs[i+1]` are already in correct order.
3. For each column:

   * I check all **unsorted adjacent pairs**.
   * If any pair breaks lexicographic order,
     -> I **must delete this column**.
4. If the column is safe:

   * I update `sorted[]` where characters confirm the order.
5. I continue until all columns are processed.

---

_Explanation source: [original post](https://leetcode.com/problems/delete-columns-to-make-sorted-ii/solutions/7427456/)_

```java
import java.util.*;

public class Solution0955_DeleteColumnsToMakeSortedIi_Approach2 {
    public int minDeletionSize(String[] strs) {
        int n = strs.length;
        int m = strs[0].length();
        
        boolean[] sorted = new boolean[n - 1];
        int deletions = 0;

        for (int col = 0; col < m; col++) {
            boolean needDelete = false;

            for (int row = 0; row < n - 1; row++) {
                if (!sorted[row] && strs[row].charAt(col) > strs[row + 1].charAt(col)) {
                    needDelete = true;
                    break;
                }
            }

            if (needDelete) {
                deletions++;
                continue;
            }

            for (int row = 0; row < n - 1; row++) {
                if (!sorted[row] && strs[row].charAt(col) < strs[row + 1].charAt(col)) {
                    sorted[row] = true;
                }
            }
        }

        return deletions;
    }
}
```

### 💡 Approach 3: 💤 You don't understand? You'll understand NOW! 💤 — [`Solution0955_DeleteColumnsToMakeSortedIi_Approach3.java`](./Solution0955_DeleteColumnsToMakeSortedIi_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**<span style="color:#1E90FF">THE ESSENCE OF THE PROBLEM</span>**

You have several strings of equal length. You can delete entire columns (same position in every string), and after deletion, you want all strings to be in lexicographic order from top to bottom. The goal is to delete as few columns as possible.

**Key Insight:** Instead of checking columns in isolation or brute forcing deletions, you need to compare strings to each other and only delete columns when they create an unsolvable conflict in ordering.

---

So the real question becomes: which columns can we keep while still ensuring every string is less than or equal to the next one?

You process columns from left to right, and for each column, you check only the pairs of strings that haven't been decided yet. If in the current column a pair has a smaller character above and larger below, that pair becomes "sorted" — no need to check it further. If you find a pair where the character below is smaller, you must delete this entire column. If characters are equal, the pair remains undecided.

> We process columns left to right. For each column, we check undecided string pairs. If we find a violation (character below is smaller), we delete the column. Otherwise, we mark pairs as "sorted" when the character below is larger, and keep equal pairs for future columns.

---

**EXAMPLES OF WORK**

**💠 **Example 1**

**Analysis:**
- Start with column 0: characters are 'c', 'b', 'a'
- Compare first pair ("c" vs "b"): 'c' > 'b' → violation! Must delete column 0.
- After deletion, strings become ["a","b","c"]
- Now check: "a" ≤ "b" ≤ "c" ✅
- **Answer:** 1 (deleted 1 column)

**💠 **Example 2**

**Analysis:**
- Column 0: 'x', 'y', 'z'
- Compare pairs: 'x' < 'y' (so "xc" < "yb" decided), 'y' < 'z' ("yb" < "za" decided)
- All pairs are already ordered from just column 0! No need to check further columns.
- **Answer:** 0 (no deletions needed)

**💠 **Example 3**

**Analysis:**
- Column 0: 'z', 'w', 't'
- 'z' > 'w' → violation! Delete column 0.
- Remaining: ["yx","vu","sr"]
- Column 1 (now index 0): 'y', 'v', 's'
- 'y' > 'v' → violation! Delete column.
- Remaining: ["x","u","r"]
- Column 2 (now index 0): 'x', 'u', 'r'
- 'x' > 'u' → violation! Delete column.
- All columns deleted → empty strings are equal.
- **Answer:** 3 (deleted all 3 columns)

---

**LINE-BY-LINE EXPLANATION OF THE CODE**

**<span style="color:#1E90FF">STEP 1: INITIALIZATION</span>**

**What's happening here:**
- `r` is the number of strings (think rows in a table)
- `c` is the length of each string (number of columns)
- `count` will store how many columns we delete
- `already_sorted[i]` being `true` means that string `i` is already lexicographically less than string `i+1` based on columns we've processed so far

---

**<span style="color:#1E90FF">STEP 2: PROCESSING EACH COLUMN</span>**

**How it works:**
- We go column by column from left to right (most significant to least significant for lex order)
- For each column, we check all consecutive string pairs that are still "undecided"
- A pair is "undecided" if in all previous columns we kept, the characters were equal
- If we find a pair where current character in lower row is smaller than in upper row, this column creates a violation that can't be fixed later → must delete the column

**Example walkthrough for `["ca","bb","ac"]`:**
- Initially, `already_sorted` = [false, false] (for pairs (0,1) and (1,2))
- Column 0: check pair (0,1): 'c' vs 'b' → 'c' > 'b'? Actually 'c' < 'b'? No, 'c' > 'b' → violation! So `need_to_delete = true`

---

**<span style="color:#1E90FF">STEP 3: DECIDING TO DELETE OR KEEP THE COLUMN</span>**

**The logic here is crucial:**
- If we delete the column (`need_to_delete == true`), we just increment counter and move on — `already_sorted` doesn't change because deleting doesn't help decide any pairs
- If we keep the column (`need_to_delete == false`), then for each undecided pair:
  - If current column has larger character in lower string → the pair is now permanently sorted (because in lex order, once we find a position where lower > upper, the rest don't matter)
  - If characters are equal → the pair remains undecided (we need to check future columns)
  - We never have lower < upper here because that would have triggered deletion

**Continuing our example:**
- For `["ca","bb","ac"]`, column 0 is deleted, so `count = 1`
- We move to column 1 (now the only column left)
- `already_sorted` is still [false, false]
- Check column 1: pair (0,1): 'a' vs 'b' → 'a' < 'b' ✅, no violation
- Check pair (1,2): 'b' vs 'c' → 'b' < 'c' ✅, no violation
- Since we're keeping this column, update `already_sorted`:
  - For pair (0,1): 'a' < 'b' → `already_sorted[0] = true`
  - For pair (1,2): 'b' < 'c' → `already_sorted[1] = true`
- All pairs now sorted!

---

**<span style="color:#1E90FF">STEP 4: RETURNING THE RESULT</span>**

**Final step:** Simply return how many columns we deleted. This is guaranteed to be minimal because:
1. We only delete when absolutely necessary (to fix a violation)
2. We process columns left to right, which is correct for lexicographic order
3. Once a pair is marked as sorted, we never need to check it again

---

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

_Explanation source: [original post](https://leetcode.com/problems/delete-columns-to-make-sorted-ii/solutions/7428339/)_

```java
import java.util.*;

public class Solution0955_DeleteColumnsToMakeSortedIi_Approach3 {
    public int minDeletionSize(String[] s) {
        int r = s.length, c = s[0].length();  // → r = number of rows (strings), c = number of columns
        int count = 0;  // → counter for deleted columns
        
        boolean[] already_sorted = new boolean[r];  // → tracks which adjacent pairs are already ordered
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0955_DeleteColumnsToMakeSortedIi_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_0955_delete_columns_to_make_sorted_ii/java/Solution0955_DeleteColumnsToMakeSortedIi_Approach1Test.java)
- [`Solution0955_DeleteColumnsToMakeSortedIi_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_0955_delete_columns_to_make_sorted_ii/java/Solution0955_DeleteColumnsToMakeSortedIi_Approach2Test.java)
- [`Solution0955_DeleteColumnsToMakeSortedIi_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_0955_delete_columns_to_make_sorted_ii/java/Solution0955_DeleteColumnsToMakeSortedIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
