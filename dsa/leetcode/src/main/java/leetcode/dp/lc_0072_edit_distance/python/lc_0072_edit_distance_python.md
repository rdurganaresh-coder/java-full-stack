[← Back to Dynamic Programming](../../README.md)

# 🧩 #72 — Edit Distance (Python)

## 📖 Problem Statement

Given two strings `word1` and `word2`, return _the minimum number of operations required to convert`word1` to `word2`_.

You have the following three operations permitted on a word:

  * Insert a character
  * Delete a character
  * Replace a character



**Example 1:**
    
    
    **Input:** word1 = "horse", word2 = "ros"
    **Output:** 3
    **Explanation:** 
    horse -> rorse (replace 'h' with 'r')
    rorse -> rose (remove 'r')
    rose -> ros (remove 'e')
    

**Example 2:**
    
    
    **Input:** word1 = "intention", word2 = "execution"
    **Output:** 5
    **Explanation:** 
    intention -> inention (remove 't')
    inention -> enention (replace 'i' with 'e')
    enention -> exention (replace 'n' with 'x')
    exention -> exection (replace 'n' with 'c')
    exection -> execution (insert 'u')
    

**Constraints:**

  * `0 <= word1.length, word2.length <= 500`
  * `word1` and `word2` consist of lowercase English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0072_EditDistance_Approach1_test.py`](../../../../../../test/python/dp/lc_0072_edit_distance/Solution0072_EditDistance_Approach1_test.py) · [`Solution0072_EditDistance_Approach2_test.py`](../../../../../../test/python/dp/lc_0072_edit_distance/Solution0072_EditDistance_Approach2_test.py)

### 🐍 Python 1: 【Video】Edit Distance Explained: Insert, Delete, or Replace? — [`Solution0072_EditDistance_Approach1.py`](./Solution0072_EditDistance_Approach1.py)

#### 📝 Explanation

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

Given two strings, word1 and word2, the goal is to transform word1 into word2 using the minimum number of operations, where each operation is one of the following:

Insert a character
Delete a character
Replace a character

**1. The Naive Approach: Brute-force Recursion**

**The problem is that we don't know whether the next action to get the optimal solution should be an insert, a delete, or a replace.**

A natural first approach is to compare characters at the current position and recursively try all valid operations if they don’t match.

This leads to a full search of the decision tree. However, because each step has three branches, the number of recursive calls grows exponentially: O(3^(m+n))

This quickly becomes infeasible for even modest string lengths.

**2. Discovery of Overlapping Subproblems**

As we trace the recursive tree, we notice the same subproblems being solved repeatedly, just via different paths.

Here, the subproblem edit("orse", "os") appears multiple times.

This redundancy signals that the problem has overlapping subproblems, making it an ideal candidate for memoization or dynamic programming.

**3. Dynamic Programming Approach**

**4.1 Why Use DP?**

Since the same subproblems recur in different branches, storing their results allows us to avoid redundant computation — the essence of dynamic programming.

**4.2 State Definition**

We define the DP state as:

**4.3 Three Transitions and Their Meaning**

Now let’s break down each possible operation and understand why the transition goes in the direction it does.

① Delete

・Why remove from word1?
Our goal is to edit word1 to become word2, so if there’s an extra character in word1, it must be removed.

② Insert

・Why insert word2[j-1] into word1?
We're building word1 up to match word2, so if word2 has a character missing in word1, we need to add it.

③ Replace

・Why move both pointers?
Whether characters match or are replaced, we consume one character from each string.

**4.4 Base Cases**

→ Convert empty string to first j characters of word2 via j insertions

→ Convert first i characters of word1 to empty string via i deletions

---

**Complexity**

Based on Python. Other languages might be different.

- Time complexity: $$O(m * n)$$
・Where m = len(word1) and n = len(word2)
・Each unique subproblem (i, j) is computed only once due to memoization
・There are (m+1) × (n+1) possible states for (i, j) where 0 ≤ i ≤ m and 0 ≤ j ≤ n
Each subproblem takes O(1) time to compute (after memoization)

- Space complexity: $$O(m * n)$$
・Memoization cache: Stores up to (m+1) × (n+1) entries in the cache dictionary
・Recursive call stack: In the worst case, the recursion depth can go up to O(m + n) when we keep deleting from one string and inserting into another
・Total space: O(m × n) + O(m + n) = O(m × n)

_Explanation source: [original post](https://leetcode.com/problems/edit-distance/solutions/7017810/)_

```python
class Solution0072_EditDistance_Approach1:
    def minDistance(self, word1: str, word2: str) -> int:
        cache = {}

        def dp(i, j):
            if (i, j) in cache:
                return cache[(i, j)]

            if i == 0:
                return j
            if j == 0:
                return i

            if word1[i - 1] == word2[j - 1]:
                res = dp(i - 1, j - 1)
            else:
                res = 1 + min(
                    dp(i - 1, j),      # Delete
                    dp(i, j - 1),      # Insert
                    dp(i - 1, j - 1)   # Replace
                )

            cache[(i, j)] = res
            return res

        return dp(len(word1), len(word2))
```

### 🐍 Python 2: NeetCode Python — [`Solution0072_EditDistance_Approach2.py`](./Solution0072_EditDistance_Approach2.py)

```python
class Solution0072_EditDistance_Approach2:
    def minDistance(self, word1: str, word2: str) -> int:
        dp = [[float("inf")] * (len(word2) + 1) for i in range(len(word1) + 1)]

        for j in range(len(word2) + 1):
            dp[len(word1)][j] = len(word2) - j
        for i in range(len(word1) + 1):
            dp[i][len(word2)] = len(word1) - i

        for i in range(len(word1) - 1, -1, -1):
            for j in range(len(word2) - 1, -1, -1):
                if word1[i] == word2[j]:
                    dp[i][j] = dp[i + 1][j + 1]
                else:
                    dp[i][j] = 1 + min(dp[i + 1][j], dp[i][j + 1], dp[i + 1][j + 1])
        return dp[0][0]
```
