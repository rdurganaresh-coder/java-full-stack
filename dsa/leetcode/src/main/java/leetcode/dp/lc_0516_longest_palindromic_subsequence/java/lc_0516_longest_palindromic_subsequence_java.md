<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #516 — Longest Palindromic Subsequence

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#516** | 🟡 Medium | String, Dynamic Programming | [`Solution0516_LongestPalindromicSubsequence_Approach1.java`](./Solution0516_LongestPalindromicSubsequence_Approach1.java) · [`Solution0516_LongestPalindromicSubsequence_Approach2.java`](./Solution0516_LongestPalindromicSubsequence_Approach2.java) | [Open Problem](https://leetcode.com/problems/longest-palindromic-subsequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, find _the longest palindromic**subsequence** 's length in_ `s`.

A **subsequence** is a sequence that can be derived from another sequence by deleting some or no elements without changing the order of the remaining elements.

**Example 1:**
    
    
    **Input:** s = "bbbab"
    **Output:** 4
    **Explanation:** One possible longest palindromic subsequence is "bbbb".
    

**Example 2:**
    
    
    **Input:** s = "cbbd"
    **Output:** 2
    **Explanation:** One possible longest palindromic subsequence is "bb".
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s` consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: [Using DP🔥] | Easiest Explanation so far🚀 | Java, C++, Python, JavaScript — [`Solution0516_LongestPalindromicSubsequence_Approach1.java`](./Solution0516_LongestPalindromicSubsequence_Approach1.java)

#### 📝 Explanation

**🧠 Intuition**

The problem asks for the length of the longest subsequence in a string `s` that reads the same forwards and backwards.

The brilliant insight here is that the **Longest Palindromic Subsequence (LPS)** of a string `s` is exactly the same as the **Longest Common Subsequence (LCS)** of string `s` and its **reverse**. Since a palindrome is identical when reversed, any palindromic subsequence found in `s` will also appear in its reverse, making it a "common" subsequence between the two.

---

**🚀 Approach**

1. **Reverse the String:** Create a second string `rev` which is the reverse of the input string `s`.
2. **LCS Calculation:** Use the standard 2D Dynamic Programming approach to find the LCS between `s` and `rev`.
3. **DP Table Setup:** Initialize `dp[n+1][n+1]` where `n` is the length of the string.
4. **Transitions:**
* If `s[i-1] == rev[j-1]`, we found a matching character: `dp[i][j] = 1 + dp[i-1][j-1]`.
* If they don't match, we take the maximum from the previous states: `dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1])`.

5. **Result:** The value in `dp[n][n]` is our answer.

---

**📈 Complexity**

* **Time complexity:**  — Where  is the length of the string. We fill an  matrix.
* **Space complexity:**  — To store the 2D DP table.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/longest-palindromic-subsequence/solutions/7565234/)_

```java
import java.util.*;

public class Solution0516_LongestPalindromicSubsequence_Approach1 {
    public int longestPalindromeSubseq(String s) {
        // Reverse the original string
        String rev = new StringBuilder(s).reverse().toString();
        
        char[] str1 = s.toCharArray();
        char[] str2 = rev.toCharArray();
        int n = str1.length;

        // DP table for LCS
        int[][] dp = new int[n + 1][n + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (str1[i - 1] == str2[j - 1]) {
                    // Characters match
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    // Mismatch: take max of excluding one char from either string
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[n][n];
    }
}
```

### 💡 Approach 2: Direct DP Solution (No Reverse String Needed) | Memoization | C++/Java/Python/C/JS ⭐ — [`Solution0516_LongestPalindromicSubsequence_Approach2.java`](./Solution0516_LongestPalindromicSubsequence_Approach2.java)

#### 📝 Explanation

**Intuition**

Instead of converting the problem into Longest Common Subsequence (LCS) by reversing the string, I solved it directly using the properties of a palindrome.

For any substring s[l...r]:

If s[l] == s[r], both characters can be part of the longest palindromic subsequence, so we add 2 (or 1 when l == r) and solve for the remaining substring.
Otherwise, one of the two boundary characters cannot belong to the optimal answer, so we try excluding either the left or the right character and take the maximum.

To avoid recalculating overlapping subproblems, I used memoization.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Define a recursive function solve(l, r) that returns the length of the longest palindromic subsequence in the substring s[l...r].

2. Base cases:

If l > r, return 0.
If l == r, return 1.

3. Use a 2D DP table (dp[l][r]) to store already computed results.

4. If s[l] == s[r], include both characters:
      2 + solve(l + 1, r - 1)

5. Otherwise, exclude one character at a time:
    max(solve(l + 1, r), solve(l, r - 1))

6. The final answer is solve(0, n - 1).

Note: This approach solves the problem directly without creating a reversed copy of the string, saving O(n) auxiliary space compared to the common LCS-based solution.

**Complexity**

- Time complexity:
Time complexity: O(n²)

There are n × n possible states (l, r), and each state is computed only once.

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
Space complexity: O(n²)

O(n²) for the memoization table.
O(n) recursion stack in the worst case.

**DO UP-VOTE PLEASE**

_Explanation source: [original post](https://leetcode.com/problems/longest-palindromic-subsequence/solutions/8380400/)_

```java
import java.util.*;

public class Solution0516_LongestPalindromicSubsequence_Approach2 {
    private int solve(int l, int r, String s, int[][] dp) {
        if (r < l) {
            return 0;
        }

        if (dp[l][r] != -1) {
            return dp[l][r];
        }

        if (s.charAt(l) == s.charAt(r)) {
            if (l == r) {
                return dp[l][r] = 1 + solve(l + 1, r - 1, s, dp);
            }
            return dp[l][r] = 2 + solve(l + 1, r - 1, s, dp);
        }

        return dp[l][r] = Math.max(
            solve(l + 1, r, s, dp),
            solve(l, r - 1, s, dp)
        );
    }

    public int longestPalindromeSubseq(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }

        return solve(0, n - 1, s, dp);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0516_LongestPalindromicSubsequence_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0516_longest_palindromic_subsequence/java/Solution0516_LongestPalindromicSubsequence_Approach1Test.java)
- [`Solution0516_LongestPalindromicSubsequence_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0516_longest_palindromic_subsequence/java/Solution0516_LongestPalindromicSubsequence_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
