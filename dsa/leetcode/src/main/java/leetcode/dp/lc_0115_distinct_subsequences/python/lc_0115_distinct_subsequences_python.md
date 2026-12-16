[← Back to Dynamic Programming](../../README.md)

# 🧩 #115 — Distinct Subsequences (Python)

## 📖 Problem Statement

Given two strings s and t, return _the number of distinct_ **_subsequences_** _of_ s _which equals_ t.

The test cases are generated so that the answer fits on a 32-bit signed integer.

**Example 1:**
    
    
    **Input:** s = "rabbbit", t = "rabbit"
    **Output:** 3
    **Explanation:**
    As shown below, there are 3 ways you can generate "rabbit" from s.
    **_rabb_** b** _it_**
    **_ra_** b** _bbit_**
    **_rab_** b** _bit_**
    

**Example 2:**
    
    
    **Input:** s = "babgbag", t = "bag"
    **Output:** 5
    **Explanation:**
    As shown below, there are 5 ways you can generate "bag" from s.
    **_ba_** b _**g**_ bag
    **_ba_** bgba** _g_**
    _**b**_ abgb** _ag_**
    ba _**b**_ gb _**ag**_
    babg** _bag_**

**Constraints:**

  * `1 <= s.length, t.length <= 1000`
  * `s` and `t` consist of English letters.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0115_DistinctSubsequences_Approach1_test.py`](../../../../../../test/python/dp/lc_0115_distinct_subsequences/Solution0115_DistinctSubsequences_Approach1_test.py) · [`Solution0115_DistinctSubsequences_Approach2_test.py`](../../../../../../test/python/dp/lc_0115_distinct_subsequences/Solution0115_DistinctSubsequences_Approach2_test.py) · [`Solution0115_DistinctSubsequences_Approach3_test.py`](../../../../../../test/python/dp/lc_0115_distinct_subsequences/Solution0115_DistinctSubsequences_Approach3_test.py)

### 🐍 Python 1: Dynamic Programming | O(mn) → O(n) Space | Java/Python/TS/JS/C# — [`Solution0115_DistinctSubsequences_Approach1.py`](./Solution0115_DistinctSubsequences_Approach1.py)

#### 📝 Explanation

---

**🔍 Problem Breakdown**

Given two strings `s` and `t`, count how many **distinct subsequences** of `s` are equal to `t`. A subsequence is formed by deleting zero or more characters **without changing the order** of the remaining characters.

**Key observation:** The characters must appear in order, but not necessarily contiguously. When a character in `s` matches a character in `t`, we face a **choice** — use it or skip it.

---

**💡 Intuition**

Think of two pointers scanning `s` and `t`. At each character of `s`:
- If `s[i] == t[j]`, we have **two options**: match this character (advance both pointers) or skip it (advance only `s`'s pointer).
- If `s[i] != t[j]`, we **must skip** `s[i]`.

This overlapping subproblems structure is a natural fit for **Dynamic Programming**.

---

**📐 Approach: Dynamic Programming**

**State Definition**

Let `dp[i][j]` = the number of distinct subsequences of `s[0..i-1]` that equal `t[0..j-1]`.

**Recurrence**

**Base Cases**

| Condition | Meaning |
|---|---|
| `dp[i][0] = 1` | Empty `t` can always be formed by deleting all chars of `s` (1 way). |
| `dp[0][j] = 0` for `j > 0` | Empty `s` cannot form any non-empty `t`. |

**Walkthrough (Example 1: `s = "rabbbit"`, `t = "rabbit"`)**

---

**🧑‍💻 Implementation**

**2D DP — Straightforward**

**C**

---

**1D DP — Space Optimized**

Since row `i` only depends on row `i-1`, we can compress to a single array. Traverse `j` **right to left** to avoid overwriting values we still need.

---

**⏱ Complexity Analysis**

| | Time | Space |
|---|---|---|
| 2D DP | $O(m \times n)$ | $O(m \times n)$ |
| 1D DP | $O(m \times n)$ | $O(n)$ |

Where $m = |s|$ and $n = |t|$. Both approaches visit every `(i, j)` pair once. The 1D version reduces space by only keeping one row.

_Explanation source: [original post](https://leetcode.com/problems/distinct-subsequences/solutions/8504493/)_

```python
class Solution0115_DistinctSubsequences_Approach1:
    def numDistinct(self, s: str, t: str) -> int:
        m, n = len(s), len(t)
        dp = [[0] * (n + 1) for _ in range(m + 1)]
        for i in range(m + 1):
            dp[i][0] = 1
        for i in range(1, m + 1):
            for j in range(1, n + 1):
                if s[i - 1] == t[j - 1]:
                    dp[i][j] = dp[i - 1][j - 1] + dp[i - 1][j]
                else:
                    dp[i][j] = dp[i - 1][j]
        return dp[m][n]
```

### 🐍 Python 2:  ᯓ★ Trust me it's not Hard! • (Take/NotTake) 1D DP ⚡︎ Visualization • Easy Explanation! ✈︎ — [`Solution0115_DistinctSubsequences_Approach2.py`](./Solution0115_DistinctSubsequences_Approach2.py)

#### 📝 Explanation

***Everything is hard before it is easy!***

**[ᯓ★ Jump To Code!](#code)**

**⧉ Intuition**

- We want to form `t` from `s` by **deleting characters only** — the order can't change.

- **The important point** : Every different way of choosing indices that forms t counts as a different subsequence.

**⧉ Approach With Visualization!**

**Step 1 : Why Do We Need to Count, Not Just Check?**

- We want `b a g`, but there are multiple places to pick each letter from:

- Different index choices = different subsequences.
- That is why we need to count paths, not just check whether t can be formed.

**Step 2 : Define the DP State**

**Step 3 : The Core Decision**

**Step 4 : Base Cases**

**Step 5 : Why We Need Memoization**

**Step 6 : From Recursion to Tabulation**

- Tabulation is the exact same idea, built bottom-up instead of top-down.

- We define the table so that the **last column** (`j == m`, means `t` is empty) is always `1`  there's always exactly one way to match nothing:

- Then we fill the table from the bottom-right upward:

- Same logic as recursion just filled in a fixed order instead of being called recursively.

**Step 7 : Compressing to 1D**

- Notice that to compute `dp[i][j]`, we only ever need values from **row `i+1`**  specifically `dp[i+1][j]` and `dp[i+1][j+1]`. We never need older rows.

- So instead of a full 2D grid, we can keep just **one row** and carefully overwrite it as we go.

- The tricky part: once we overwrite `dp[j]`, we lose the old value  but we still need it later for `dp[j-1]`'s calculation. So we save it first:

---
**Approach 1: Recursion + Memoization**

**Approach 2: 2D Tabulation**

**Approach 3: Space Optimized (1D)**

---

**ᯓ★ Complexity**

**Recursion + Memoization**

**2D Tabulation**

**1D Space Optimized**

---
**[English Video Solution! - Striver TUF](https://youtu.be/nVG7eTiD2bY?si=bpx1tvOE1VmQahvg)**

**[Hindi Video Solution! - CodeStoryWithMIK](https://youtu.be/CIZa4MhIoI8?si=E7PaYGtz8RE3tLX2)**

---

***If you found this article helpful!***

***follow for more HighQuality articles!***

_Explanation source: [original post](https://leetcode.com/problems/distinct-subsequences/solutions/8504554/)_

```python
class Solution0115_DistinctSubsequences_Approach2:
    def numDistinct(self, s, t):
        n, m = len(s), len(t)
        memo = {}

        def solve(i, j):
            if j == m:
                return 1
            if i == n:
                return 0
            if (i, j) in memo:
                return memo[(i, j)]

            notTake = solve(i + 1, j)
            take = 0

            if s[i] == t[j]:
                take = solve(i + 1, j + 1)

            memo[(i, j)] = take + notTake
            return memo[(i, j)]

        return solve(0, 0)
```

### 🐍 Python 3: DP, recursive & iterative|beats 100% — [`Solution0115_DistinctSubsequences_Approach3.py`](./Solution0115_DistinctSubsequences_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Done before! revise the old & resubmit.

Counting distinct subsequences using DP with state transition based on character matching.

Both recursive DP & iterative DP are made.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. declare `unsigned dp[1001][1001]` where `dp[i][j]` denotes # for t[0:j] in s[0:i]
2. declare `int m, n` as member variables
3. declare `string_view s, t` without using deep-copy for strings
4. define the recursive function `f` as follows:

5. in `int numDistinct(string& s, string& t)` set `this->s = s;
        this->t = t;
        m=s.size();
        n=t.size();`
6. Reset `dp` for needs: `memset(dp[i], -1, (n+1)*sizeof(unsigned))` for i=i..n
7. `f(m, n)` is the answer
8. Add an iterative version with reduced space
9. Add a Python version
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(mn)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(mn)\to O(n)$
**Code C++ recursion with memo|0ms**

**Iterative C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/distinct-subsequences/solutions/8504528/)_

```python
class Solution0115_DistinctSubsequences_Approach3:
    def numDistinct(self, s: str, t: str) -> int:
        m, n=len(s), len(t)
        dp=[0]*(n+1)
        dp[0]=1
        for i in range(1, m+1):
            for j in range(min(i, n), 0, -1):
                if s[i-1]==t[j-1]: dp[j]+=dp[j-1]
        return dp[n]
```
