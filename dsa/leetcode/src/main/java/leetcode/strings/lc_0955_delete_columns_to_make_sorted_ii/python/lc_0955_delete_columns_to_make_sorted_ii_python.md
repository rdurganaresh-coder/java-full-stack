[← Back to Strings](../../README.md)

# 🧩 #955 — Delete Columns to Make Sorted II (Python)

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

## 🐍 Python Solutions

**Python tests:** [`Solution0955_DeleteColumnsToMakeSortedIi_Approach1_test.py`](../../../../../../test/python/strings/lc_0955_delete_columns_to_make_sorted_ii/Solution0955_DeleteColumnsToMakeSortedIi_Approach1_test.py) · [`Solution0955_DeleteColumnsToMakeSortedIi_Approach2_test.py`](../../../../../../test/python/strings/lc_0955_delete_columns_to_make_sorted_ii/Solution0955_DeleteColumnsToMakeSortedIi_Approach2_test.py) · [`Solution0955_DeleteColumnsToMakeSortedIi_Approach3_test.py`](../../../../../../test/python/strings/lc_0955_delete_columns_to_make_sorted_ii/Solution0955_DeleteColumnsToMakeSortedIi_Approach3_test.py)

### 🐍 Python 1: Greedy + Lexicographic Ordering | Python | With illustration — [`Solution0955_DeleteColumnsToMakeSortedIi_Approach1.py`](./Solution0955_DeleteColumnsToMakeSortedIi_Approach1.py)

#### 📝 Explanation

**Problem Recap**

You are given **n strings**, all of the **same length**.

You are allowed to:

* choose some **column indices**
* delete those columns from **every string**

After deleting, the list of strings must be **lexicographically sorted**
(`strs[0] ≤ strs[1] ≤ strs[2] ...`)

Our task:
**Delete as few columns as possible** to make this happen.

**First Key Observation**

Since all strings have the same length, imagine them like this:

Each **column** represents characters at the same index across all strings.

When we delete a column, we remove that character from *every* string.

So this is not a row problem.
This is a **column-by-column decision problem**.

**How Lexicographic Order Really Works**

When comparing two strings, we compare characters **from left to right**.

The moment we find the **first different character**, the decision is made.
Characters after that point no longer matter.

**Example**

Compare them step by step:

* `"ca"` vs `"bb"`
  → compare `'c'` and `'b'`
  → since `c > b`, the order is **wrong**

Notice something important here.

We already know `"ca" > "bb"` just by looking at the **first column**.
The second column (`'a'` and `'b'`) is **never even considered**.

That’s how lexicographic order works.

![New Project 96 \[3813E5D\].png](https://assets.leetcode.com/users/images/21b847cf-3e16-4b42-8e01-67d04409536b_1766286094.0326517.png)

**What this means for our problem**

If a column causes:

then keeping this column will **break the order**, no matter what comes later.

So that column **must be deleted**.

Once a column makes:

the order between those two strings is **locked forever**, and future columns cannot change it.

This simple rule is the backbone of the entire solution.

**Greedy Strategy (Intuition)**

We scan columns **from left to right**.

For every column:

1. Check adjacent string pairs (`strs[i]` and `strs[i+1]`)
2. If this column causes **any pair** to go out of order →
   ❌ **we must delete this column**
3. Otherwise:

   * keep the column
   * mark pairs whose order is now *permanently decided*

Once a pair is decided, we **stop checking it in future columns**.

This is what makes the solution efficient.

**Core Insight (Very Important)**

We only delete a column **when keeping it would break the order**.

We never delete “just in case”.

This greedy choice is **safe and optimal**.

**Final Code**

**Complexity Analysis**

* **Time Complexity:** `O(n × m)`
* **Space Complexity:** `O(n)`

Efficient enough

**Final Thought**

This problem teaches something subtle and beautiful:

> Don’t delete everything that feels risky.
> Delete only what **actually causes harm**.

That’s good algorithm design.

---
> ***“Be less curious about people and more curious about ideas”***
*— Marie Curie*

_Explanation source: [original post](https://leetcode.com/problems/delete-columns-to-make-sorted-ii/solutions/7427453/)_

```python
class Solution0955_DeleteColumnsToMakeSortedIi_Approach1:
    def minDeletionSize(self, strs):
        n, m = len(strs), len(strs[0])
        sorted_pairs = [False] * (n - 1)
        delCount = 0

        for col in range(m):
            bad = False
            for i in range(n - 1):
                if not sorted_pairs[i] and strs[i][col] > strs[i + 1][col]:
                    bad = True
                    break

            if bad:
                delCount += 1
                continue

            for i in range(n - 1):
                if not sorted_pairs[i] and strs[i][col] < strs[i + 1][col]:
                    sorted_pairs[i] = True

            if all(sorted_pairs):
                break

        return delCount
```

### 🐍 Python 2: ✅ OPTIMAL APPROACH ✅ ⚡ CODE WITH EXPLANATION ⚡ — [`Solution0955_DeleteColumnsToMakeSortedIi_Approach2.py`](./Solution0955_DeleteColumnsToMakeSortedIi_Approach2.py)

```python
class Solution0955_DeleteColumnsToMakeSortedIi_Approach2(object):
    def minDeletionSize(self, strs):
        n = len(strs)
        m = len(strs[0])

        # resolved[i] means strs[i] < strs[i+1] is already fixed
        resolved = [False] * (n - 1)
        unresolved = n - 1
        deletions = 0

        for col in range(m):
            if unresolved == 0:
                break

            need_delete = False

            # Check for violation
            for row in range(n - 1):
                if not resolved[row] and strs[row][col] > strs[row + 1][col]:
                    need_delete = True
                    break

            if need_delete:
                deletions += 1
                continue

            # Update resolved pairs
            for row in range(n - 1):
                if not resolved[row] and strs[row][col] < strs[row + 1][col]:
                    resolved[row] = True
                    unresolved -= 1

        return deletions
```

### 🐍 Python 3: 🌟 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0955_DeleteColumnsToMakeSortedIi_Approach3.py`](./Solution0955_DeleteColumnsToMakeSortedIi_Approach3.py)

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

```python
class Solution0955_DeleteColumnsToMakeSortedIi_Approach3:
    def minDeletionSize(self, strs):
        n = len(strs)
        m = len(strs[0])

        sorted_rows = [False] * (n - 1)
        deletions = 0

        for col in range(m):
            need_delete = False

            for row in range(n - 1):
                if not sorted_rows[row] and strs[row][col] > strs[row + 1][col]:
                    need_delete = True
                    break

            if need_delete:
                deletions += 1
                continue

            for row in range(n - 1):
                if not sorted_rows[row] and strs[row][col] < strs[row + 1][col]:
                    sorted_rows[row] = True

        return deletions
```
