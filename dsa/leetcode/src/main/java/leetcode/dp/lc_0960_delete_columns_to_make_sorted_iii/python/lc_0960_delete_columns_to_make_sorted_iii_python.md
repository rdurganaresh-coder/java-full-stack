[← Back to Dynamic Programming](../../README.md)

# 🧩 #960 — Delete Columns to Make Sorted III (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0960_DeleteColumnsToMakeSortedIii_Approach1_test.py`](../../../../../../test/python/dp/lc_0960_delete_columns_to_make_sorted_iii/Solution0960_DeleteColumnsToMakeSortedIii_Approach1_test.py) · [`Solution0960_DeleteColumnsToMakeSortedIii_Approach2_test.py`](../../../../../../test/python/dp/lc_0960_delete_columns_to_make_sorted_iii/Solution0960_DeleteColumnsToMakeSortedIii_Approach2_test.py) · [`Solution0960_DeleteColumnsToMakeSortedIii_Approach3_test.py`](../../../../../../test/python/dp/lc_0960_delete_columns_to_make_sorted_iii/Solution0960_DeleteColumnsToMakeSortedIii_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0960_DeleteColumnsToMakeSortedIii_Approach1.py`](./Solution0960_DeleteColumnsToMakeSortedIii_Approach1.py)

```python
class Solution0960_DeleteColumnsToMakeSortedIii_Approach1(object):
    def minDeletionSize(self, A):
        W = len(A[0])
        dp = [1] * W
        for i in xrange(W-2, -1, -1):
            for j in xrange(i+1, W):
                if all(row[i] <= row[j] for row in A):
                    dp[i] = max(dp[i], 1 + dp[j])

        return W - max(dp)
```

### 🐍 Python 2: DP + Longest Valid Column Subsequence | Python | With illustration — [`Solution0960_DeleteColumnsToMakeSortedIii_Approach2.py`](./Solution0960_DeleteColumnsToMakeSortedIii_Approach2.py)

#### 📝 Explanation

**At first glance,**
this problem looks very similar to the  [Delete Columns to Make Sorted II](https://leetcode.com/problems/delete-columns-to-make-sorted-ii/solutions/7427453/greedy-lexicographic-ordering-python-wit-jnxs) we solved yesterday. But in the earlier version, our goal was to make the **array of strings** lexicographically sorted with respect to each other. Here however, the requirement subtly changes: after deleting some columns, **each individual string (row)** must be lexicographically sorted on its own. Instead of comparing rows with one another, we now focus on preserving order **within the same row**, while still deleting columns globally.

Understanding this difference is the key to choosing the right approach.

**Problem Intuition**

We are given multiple strings of the same length.
We may delete **any set of column indices**, and the deletion applies to **all strings**.

After deletion, **each string individually** must be in **non-decreasing lexicographic order**.
![New Project 97 \[80B6195\].png](https://assets.leetcode.com/users/images/8abfe104-614c-4058-9f62-08e55734b82f_1766367172.5406082.png)

**Here**,
 > **“Each row must be individually sorted. Rows do NOT need to be sorted relative to each other.”**

The goal is to delete the **minimum number of columns**.

**Key Observation**

Deleting columns does **not** require the remaining columns to be adjacent.

This means:

* We are free to keep a **subsequence of columns**
* As long as, in every row, the kept characters are non-decreasing

So the real task is:

> Find the **maximum number of columns** we can keep such that all rows stay sorted.

Once we know that:

`
answer = total_columns − kept_columns
`

**Why a Greedy Approach Fails**

A natural idea is to compare adjacent columns and delete a column if it breaks order in any row.

This fails because:

* the optimal solution may **skip** a bad column
* and still keep later columns that work together

So adjacency-based greedy deletion is not sufficient.

**Correct Approach: Dynamic Programming**

We treat columns like elements in a sequence.

Let:

Transition:

* We can extend from column `j` to column `i` if
  **for every row**:

Then:

The longest valid subsequence gives the maximum columns we can keep.

**Algorithm**

1. Initialize `dp` with 1 for each column
2. For every pair of columns `(j, i)` where `j < i`:

   * Check if column `j` can come before `i` in **all rows**
   * If yes, update `dp[i]`
3. Return `total_columns − max(dp)`

**Final Code**

**Complexity Analysis**

* **Time Complexity:** `O(m² × n)`
* **Space Complexity:** `O(m)`

Where:

* `m` = number of columns
* `n` = number of strings

This is efficient enough for the given constraints.

**Final Takeaway**

This problem is not about fixing columns one by one.

It is about:

* selecting the **right subsequence of columns**
* such that **every row remains sorted**

Once we see it as a subsequence problem, the solution becomes clear.

---
> “***The mind builds a cage that limits your potential.
Start before you're ready.”***
> *— Kim Perell*

_Explanation source: [original post](https://leetcode.com/problems/delete-columns-to-make-sorted-iii/solutions/7429649/)_

```python
class Solution0960_DeleteColumnsToMakeSortedIii_Approach2:
    def minDeletionSize(self, strs: list[str]) -> int:
        m = len(strs[0])
        dp = [1] * m

        for i in range(m):
            for j in range(i):
                if all(row[j] <= row[i] for row in strs):
                    dp[i] = max(dp[i], dp[j] + 1)

        return m - max(dp)
```

### 🐍 Python 3: ✅ OPTIMAL SOLUTION ✅  — [`Solution0960_DeleteColumnsToMakeSortedIii_Approach3.py`](./Solution0960_DeleteColumnsToMakeSortedIii_Approach3.py)

```python
class Solution0960_DeleteColumnsToMakeSortedIii_Approach3(object):
    def minDeletionSize(self, strs):
        n = len(strs[0])
        m = len(strs)
        dp = [1] * n

        for i in range(1, n):
            for j in range(i):
                ok = True
                for r in range(m):
                    if strs[r][j] > strs[r][i]:
                        ok = False
                        break
                if ok:
                    dp[i] = max(dp[i], dp[j] + 1)

        mx = 0
        for v in dp:
            mx = max(mx, v)
        return n - mx
```
