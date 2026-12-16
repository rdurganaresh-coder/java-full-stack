<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #115 — Distinct Subsequences

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#115** | 🔴 Hard | String, Dynamic Programming | [`Solution0115_DistinctSubsequences_Approach1.java`](./Solution0115_DistinctSubsequences_Approach1.java) · [`Solution0115_DistinctSubsequences_Approach2.java`](./Solution0115_DistinctSubsequences_Approach2.java) · [`Solution0115_DistinctSubsequences_Approach3.java`](./Solution0115_DistinctSubsequences_Approach3.java) | [Open Problem](https://leetcode.com/problems/distinct-subsequences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Dynamic Programming | O(mn) → O(n) Space | Java/Python/TS/JS/C# — [`Solution0115_DistinctSubsequences_Approach1.java`](./Solution0115_DistinctSubsequences_Approach1.java)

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

```java
import java.util.*;

public class Solution0115_DistinctSubsequences_Approach1 {
    public int numDistinct(String s, String t) {
        int m = s.length(), n = t.length();
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 0; i <= m; i++) dp[i][0] = 1;
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s.charAt(i - 1) == t.charAt(j - 1))
                    dp[i][j] = dp[i - 1][j - 1] + dp[i - 1][j];
                else
                    dp[i][j] = dp[i - 1][j];
            }
        }
        return dp[m][n];
    }
}
```

### 💡 Approach 2:  ᯓ★ Trust me it's not Hard! • (Take/NotTake) 1D DP ⚡︎ Visualization • Easy Explanation! ✈︎ — [`Solution0115_DistinctSubsequences_Approach2.java`](./Solution0115_DistinctSubsequences_Approach2.java)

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

```java
import java.util.*;

public class Solution0115_DistinctSubsequences_Approach2 {
    public int solve(int i, int j, String s, String t, int[][] memo) {
        if (j == t.length())
            return 1;

        if (i == s.length())
            return 0;

        if (memo[i][j] != -1)
            return memo[i][j];

        int notTake = solve(i + 1, j, s, t, memo);
        int take = 0;

        if (s.charAt(i) == t.charAt(j)) {
            take = solve(i + 1, j + 1, s, t, memo);
        }

        return memo[i][j] = take + notTake;
    }

    public int numDistinct(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[][] memo = new int[n][m];
        for (int[] row : memo)
            java.util.Arrays.fill(row, -1);

        return solve(0, 0, s, t, memo);
    }
}
```

### 💡 Approach 3: ⚡️All in one Solution || 🎯99.77% Beats || ✅Dynamic Programming ||👍 JS, TS, C#, C++, Java, Python — [`Solution0115_DistinctSubsequences_Approach3.java`](./Solution0115_DistinctSubsequences_Approach3.java)

#### 📝 Explanation

**Approach : Bottom-Up Dynamic Programming**

**1. Creating the DP Array**

- To use **dynamic programming**, we'll create a two-dimensional DP array, **dp**. The size of dp will be **(n+1) x (m+1)**, where **n** is the length of string **s** and **m** is the length of string **t**.

- In our DP array, **dp[i][j]** will represent the number of distinct subsequences of the first **i** characters in string **s** that match the first **j** characters in string **t**.

**2. Initializing the DP Array**

- We'll start by initializing the DP array. The base cases are as follows:

- dp[i][0] = 1 for all i. This means that there is only one way to form an empty string from any non-empty string.
dp[0][j] = 0 for all j > 0. This means that it's impossible to form a non-empty string t from an empty string s.
**3. Filling in the DP Array**

- Now, we'll iterate over the characters of both strings s and t using two nested loops:

- For each i and j, we'll check if s[i-1] is equal to t[j-1]. If they are equal, we have two choices:

- We can consider the current characters as a match and move on to the next characters in both strings. In this case, dp[i][j] will be incremented by dp[i-1][j-1].
- We can ignore the current character in s and move on to the next character in s. In this case, dp[i][j] will be incremented by dp[i-1][j].

**4. Final Result**

- After filling in the entire DP array, the value dp[n][m] will represent the number of distinct subsequences of string s that match string t.

**Complexity**

- Time complexity:
O(n x m)

- Space complexity:
 O(n x m).

_Explanation source: [original post](https://leetcode.com/problems/distinct-subsequences/solutions/7329112/)_

```java
import java.util.*;

public class Solution0115_DistinctSubsequences_Approach3 {
    public int numDistinct(String B, String A) {
         int lenA= A.length();
        int lenB = B.length();
        Integer [][] memo = new Integer [lenA][lenB];

        return solve(A,B,lenA-1,lenB-1,memo);

    }

    private int solve(String A, String B, int i, int j, Integer[][]memo){

        if(i<0) return 1;

        if(j<0) return 0;

        if(j<i) return 0;

        if(memo [i][j] != null) return memo [i][j];

        if(A.charAt(i) == B.charAt(j)){
            return memo [i][j] = solve(A,B,i-1,j-1,memo) + solve(A,B,i,j-1,memo);
        }
        return memo[i][j] = solve(A,B,i,j-1,memo);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0115_DistinctSubsequences_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0115_distinct_subsequences/java/Solution0115_DistinctSubsequences_Approach1Test.java)
- [`Solution0115_DistinctSubsequences_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0115_distinct_subsequences/java/Solution0115_DistinctSubsequences_Approach2Test.java)
- [`Solution0115_DistinctSubsequences_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0115_distinct_subsequences/java/Solution0115_DistinctSubsequences_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
