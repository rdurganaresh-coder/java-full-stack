<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2370 — Longest Ideal Subsequence

### *Dynamic Programming · Hash Table, String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2370** | 🟡 Medium | Hash Table, String, Dynamic Programming | [`Solution2370_LongestIdealSubsequence_Approach1.java`](./Solution2370_LongestIdealSubsequence_Approach1.java) · [`Solution2370_LongestIdealSubsequence_Approach2.java`](./Solution2370_LongestIdealSubsequence_Approach2.java) | [Open Problem](https://leetcode.com/problems/longest-ideal-subsequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` consisting of lowercase letters and an integer `k`. We call a string `t` **ideal** if the following conditions are satisfied:

  * `t` is a **subsequence** of the string `s`.
  * The absolute difference in the alphabet order of every two **adjacent** letters in `t` is less than or equal to `k`.



Return _the length of the**longest** ideal string_.

A **subsequence** is a string that can be derived from another string by deleting some or no characters without changing the order of the remaining characters.

**Note** that the alphabet order is not cyclic. For example, the absolute difference in the alphabet order of `'a'` and `'z'` is `25`, not `1`.

**Example 1:**
    
    
    **Input:** s = "acfgbd", k = 2
    **Output:** 4
    **Explanation:** The longest ideal string is "acbd". The length of this string is 4, so 4 is returned.
    Note that "acfgbd" is not ideal because 'c' and 'f' have a difference of 3 in alphabet order.

**Example 2:**
    
    
    **Input:** s = "abcd", k = 3
    **Output:** 4
    **Explanation:** The longest ideal string is "abcd". The length of this string is 4, so 4 is returned.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `0 <= k <= 25`
  * `s` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2370_LongestIdealSubsequence_Approach1.java`](./Solution2370_LongestIdealSubsequence_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

`dp[c]` means the length of the longest ideal subsequence
ending with character `c`.

Iterate the character `i` in string `s`,
`c` can be the next character for string ending from `i - k` to `i + k`.
So that `dp[i] = max(dp[i-k], dp[i-k+1] ... , dp[i+k]) + 1`.

return the `max(dp)` as result.
<br>

**Complexity**

Time `O(n)`
Space `O(128)`
<br>

**Java**

**C++**

**Python**
Can be improved to O(128) space.

_Explanation source: [original post](https://leetcode.com/problems/longest-ideal-subsequence/solutions/2390512/)_

```java
import java.util.*;

public class Solution2370_LongestIdealSubsequence_Approach1 {
    public int longestIdealString(String s, int k) {
        int N = s.length();

        // Initialize all dp values to -1 to indicate non-visited states
        int[][] dp = new int[N][26];
        for (int i = 0; i < N; i++) {
            Arrays.fill(dp[i], -1);
        }

        // Find the maximum dp[N-1][c] and return the result
        int res = 0;
        for (int c = 0; c < 26; c++) {
            res = Math.max(res, dfs(N - 1, c, dp, s, k));
        }
        return res;
    }

    public int dfs(int i, int c, int[][] dp, String s, int k) {
        // Memoized value
        if (dp[i][c] != -1) {
            return dp[i][c];
        }

        // State is not visited yet
        dp[i][c] = 0;
        boolean match = c == (s.charAt(i) - 'a');
        if (match) {
            dp[i][c] = 1;
        }

        // Non base case handling
        if (i > 0) {
            dp[i][c] = dfs(i - 1, c, dp, s, k);
            if (match) {
                for (int p = 0; p < 26; p++) {
                    if (Math.abs(c - p) <= k) {
                        dp[i][c] = Math.max(dp[i][c], dfs(i - 1, p, dp, s, k) + 1);
                    }
                }
            }
        }
        return dp[i][c];
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2370_LongestIdealSubsequence_Approach2.java`](./Solution2370_LongestIdealSubsequence_Approach2.java)

```java
import java.util.*;

public class Solution2370_LongestIdealSubsequence_Approach2 {
    public int longestIdealString(String s, int k) {
        int N = s.length();
        int[] dp = new int[26];

        int res = 0;
        // Updating dp with the i-th character
        for (int i = 0; i < N; i++) {
            int curr = s.charAt(i) - 'a';
            int best = 0;
            for (int prev = Math.max(0, curr - k); prev < Math.min(26, curr + k + 1); prev++) {
                best = Math.max(best, dp[prev]);
            }

            // Append s[i] to the previous longest ideal subsequence
            dp[curr] = best + 1;
            res = Math.max(res, dp[curr]);
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2370_LongestIdealSubsequence_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2370_longest_ideal_subsequence/java/Solution2370_LongestIdealSubsequence_Approach1Test.java)
- [`Solution2370_LongestIdealSubsequence_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2370_longest_ideal_subsequence/java/Solution2370_LongestIdealSubsequence_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
