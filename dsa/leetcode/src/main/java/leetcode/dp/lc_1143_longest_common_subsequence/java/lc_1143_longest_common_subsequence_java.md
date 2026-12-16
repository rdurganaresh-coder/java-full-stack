<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1143 — Longest Common Subsequence

### *Dynamic Programming · String, Dynamic Programming, Longest Common Subsequence*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1143** | 🟡 Medium | String, Dynamic Programming, Longest Common Subsequence | [`Solution1143_LongestCommonSubsequence.java`](./Solution1143_LongestCommonSubsequence.java) | [Open Problem](https://leetcode.com/problems/longest-common-subsequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two strings `text1` and `text2`, return _the length of their longest**common subsequence**. _If there is no **common subsequence** , return `0`.

A **subsequence** of a string is a new string generated from the original string with some characters (can be none) deleted without changing the relative order of the remaining characters.

  * For example, `"ace"` is a subsequence of `"abcde"`.



A **common subsequence** of two strings is a subsequence that is common to both strings.

**Example 1:**
    
    
    **Input:** text1 = "abcde", text2 = "ace" 
    **Output:** 3  
    **Explanation:** The longest common subsequence is "ace" and its length is 3.
    

**Example 2:**
    
    
    **Input:** text1 = "abc", text2 = "abc"
    **Output:** 3
    **Explanation:** The longest common subsequence is "abc" and its length is 3.
    

**Example 3:**
    
    
    **Input:** text1 = "abc", text2 = "def"
    **Output:** 0
    **Explanation:** There is no such common subsequence, so the result is 0.
    

**Constraints:**

  * `1 <= text1.length, text2.length <= 1000`
  * `text1` and `text2` consist of only lowercase English characters.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution1143_LongestCommonSubsequence.java`](./Solution1143_LongestCommonSubsequence.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Update:**
**Q & A:**

Q1: What is the difference between `[[0] * m] * n` and `[[0] * m for _ in range(n)]`? Why does the former update all the rows of that column when I try to update one particular cell ?
A1: `[[0] * m] * n` creates `n` references to the exactly same list objet: `[0] * m`; In contrast: `[[0] * m for _ in range(n)]` creates `n` different list objects that have same value of `[0] * m`.

**End of Q & A**

----

Please refer to my solution [Java/Python 3 2 Clean DP codes of O(m * n) & O(min(m, n)) space w/ breif explanation and analysis](https://leetcode.com/problems/max-dot-product-of-two-subsequences/discuss/649858/JavaPython-3-2-Clean-DP-codes-of-O(mn)-and-O(min(m-n))-space-w-breif-explanation-and-analysis.) of a similar problem: [1458. Max Dot Product of Two Subsequences](https://leetcode.com/problems/max-dot-product-of-two-subsequences/description/)

More similar LCS problems:
[1092. Shortest Common Supersequence](https://leetcode.com/problems/shortest-common-supersequence/) and [Solution](https://leetcode.com/problems/shortest-common-supersequence/discuss/312757/JavaPython-3-O(mn)-clean-DP-code-w-picture-comments-and-analysis.)
[1062. Longest Repeating Substring](https://leetcode.com/problems/longest-repeating-substring/) (Premium).
[516. Longest Palindromic  Subsequence](https://leetcode.com/problems/longest-palindromic-subsequence/)
[1312. Minimum Insertion Steps to Make a String Palindrome](https://leetcode.com/problems/minimum-insertion-steps-to-make-a-string-palindrome/discuss/470709/JavaPython-3-DP-longest-common-subsequence-w-brief-explanation-and-analysis)

----

Find LCS;
Let `X` be `\u201CXMJYAUZ\u201D` and `Y` be `\u201CMZJAWXU\u201D`. The longest common subsequence between `X` and `Y` is `\u201CMJAU\u201D`. The following table shows the lengths of the longest common subsequences between prefixes of `X` and `Y`. The `ith` row and `jth` column shows the length of the LCS between `X_{1..i}` and `Y_{1..j}`.

you can refer to [here](https://en.m.wikipedia.org/wiki/Longest_common_subsequence_problem) for more details.

**Method 1:**

**Analysis:**

Time & space: O(m * n)

---

**Method 2:**

***Space Optimization***

credit to **@FunBam** for the following picture.

Obviously, the code in method 1 only needs information of previous row to update current row. So we just use a **two-row** 2D array to save and update the matching results for chars in `s1` and `s2`.

Note: use `k ^ 1` and `k ^= 1` to switch between `dp[0] (row 0)` and `dp[1] (row 1)`.

Note: use `1 - i % 2` and `i % 2` to switch between `dp[0] (row 0)` and `dp[1] (row 1)`.

***Further Space Optimization to save half space*** - credit to **@survive and @lenchen1112**.

Obviously, the above code in method 2 only needs information of previous and current columns of previous row to update current row. So we just use a **1-row** 1D array and `2` variables to save and update the matching results for chars in `text1` and `text2`.

**Analysis:**

 Time: O(m * n). space: O(min(m, n)).

_Explanation source: [original post](https://leetcode.com/problems/longest-common-subsequence/solutions/351689/)_

```java
import java.util.*;

//memoized version

public class Solution1143_LongestCommonSubsequence {

    public int longestCommonSubsequence(String text1, String text2) {
        int[][] dp = new int[text1.length()][text2.length()];
        return LCS(text1, text2, 0, 0, dp);
    }

    public int LCS(String s1, String s2, int i, int j, int[][] dp) {
        if (i >= s1.length() || j >= s2.length()) return 0; else if (
            dp[i][j] != 0
        ) return dp[i][j]; else if (s1.charAt(i) == s2.charAt(j)) return (
            1 + LCS(s1, s2, i + 1, j + 1, dp)
        ); else {
            dp[i][j] =
                Math.max(LCS(s1, s2, i + 1, j, dp), LCS(s1, s2, i, j + 1, dp));
            return dp[i][j];
        }
    }
}

// Iterative version
class Solution {
    
    public int longestCommonSubsequence(String text1, String text2) {
        int[][] dp = new int[text1.length() + 1][text2.length() + 1];    

        for (int i = text1.length() - 1; i >= 0; i--) {
            for (int j = text2.length() - 1; j >= 0; j--) {
                if (text1.charAt(i) == text2.charAt(j)) {
                    dp[i][j] = 1 + dp[i + 1][j + 1];
                } else {
                    dp[i][j] = Math.max(dp[i][j + 1], dp[i + 1][j]);
                }
            }
        }

        return dp[0][0];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1143_LongestCommonSubsequenceTest.java`](../../../../../../test/java/leetcode/dp/lc_1143_longest_common_subsequence/java/Solution1143_LongestCommonSubsequenceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
