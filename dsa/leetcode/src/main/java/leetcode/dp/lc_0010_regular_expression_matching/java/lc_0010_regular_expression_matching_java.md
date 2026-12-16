<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #10 — Regular Expression Matching

### *Dynamic Programming · String, Dynamic Programming, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#10** | 🔴 Hard | String, Dynamic Programming, Recursion | [`Solution0010_RegularExpressionMatching_Approach1.java`](./Solution0010_RegularExpressionMatching_Approach1.java) · [`Solution0010_RegularExpressionMatching_Approach2.java`](./Solution0010_RegularExpressionMatching_Approach2.java) · [`Solution0010_RegularExpressionMatching_Approach3.java`](./Solution0010_RegularExpressionMatching_Approach3.java) | [Open Problem](https://leetcode.com/problems/regular-expression-matching/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an input string `s` and a pattern `p`, implement regular expression matching with support for `'.'` and `'*'` where:

  * `'.'` Matches any single character.​​​​
  * `'*'` Matches zero or more of the preceding element.



Return a boolean indicating whether the matching covers the entire input string (not partial).

**Example 1:**
    
    
    **Input:** s = "aa", p = "a"
    **Output:** false
    **Explanation:** "a" does not match the entire string "aa".
    

**Example 2:**
    
    
    **Input:** s = "aa", p = "a*"
    **Output:** true
    **Explanation:** '*' means zero or more of the preceding element, 'a'. Therefore, by repeating 'a' once, it becomes "aa".
    

**Example 3:**
    
    
    **Input:** s = "ab", p = ".*"
    **Output:** true
    **Explanation:** ".*" means "zero or more (*) of any character (.)".
    

**Constraints:**

  * `1 <= s.length <= 20`
  * `1 <= p.length <= 20`
  * `s` contains only lowercase English letters.
  * `p` contains only lowercase English letters, `'.'`, and `'*'`.
  * It is guaranteed for each appearance of the character `'*'`, there will be a previous valid character to match.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0010_RegularExpressionMatching_Approach1.java`](./Solution0010_RegularExpressionMatching_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

This Solution use 2D DP. beat 90% solutions, very simple.

Here are some conditions to figure out, then the logic can be very straightforward.

    1, If p.charAt(j) == s.charAt(i) :  dp[i][j] = dp[i-1][j-1];
    2, If p.charAt(j) == '.' : dp[i][j] = dp[i-1][j-1];
    3, If p.charAt(j) == '*':
       here are two sub conditions:
                   1   if p.charAt(j-1) != s.charAt(i) : dp[i][j] = dp[i][j-2]  //in this case, a* only counts as empty
                   2   if p.charAt(i-1) == s.charAt(i) or p.charAt(i-1) == '.':
                                  dp[i][j] = dp[i-1][j]    //in this case, a* counts as multiple a
                               or dp[i][j] = dp[i][j-1]   // in this case, a* counts as single a
                               or dp[i][j] = dp[i][j-2]   // in this case, a* counts as empty

Here is the solution

    public boolean isMatch(String s, String p) {

        if (s == null || p == null) {
            return false;
        }
        boolean[][] dp = new boolean[s.length()+1][p.length()+1];
        dp[0][0] = true;
        for (int i = 0; i < p.length(); i++) {
            if (p.charAt(i) == '*' && dp[0][i-1]) {
                dp[0][i+1] = true;
            }
        }
        for (int i = 0 ; i < s.length(); i++) {
            for (int j = 0; j < p.length(); j++) {
                if (p.charAt(j) == '.') {
                    dp[i+1][j+1] = dp[i][j];
                }
                if (p.charAt(j) == s.charAt(i)) {
                    dp[i+1][j+1] = dp[i][j];
                }
                if (p.charAt(j) == '*') {
                    if (p.charAt(j-1) != s.charAt(i) && p.charAt(j-1) != '.') {
                        dp[i+1][j+1] = dp[i+1][j-1];
                    } else {
                        dp[i+1][j+1] = (dp[i+1][j] || dp[i][j+1] || dp[i+1][j-1]);
                    }
                }
            }
        }
        return dp[s.length()][p.length()];
    }

_Explanation source: [original post](https://leetcode.com/problems/regular-expression-matching/solutions/5651/)_

```java
import java.util.*;

public class Solution0010_RegularExpressionMatching_Approach1 {
    public boolean isMatch(String text, String pattern) {
        if (pattern.isEmpty()) return text.isEmpty();
        boolean first_match =
            (!text.isEmpty() &&
                (pattern.charAt(0) == text.charAt(0) ||
                    pattern.charAt(0) == '.'));

        if (pattern.length() >= 2 && pattern.charAt(1) == '*') {
            return (
                isMatch(text, pattern.substring(2)) ||
                (first_match && isMatch(text.substring(1), pattern))
            );
        } else {
            return (
                first_match && isMatch(text.substring(1), pattern.substring(1))
            );
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0010_RegularExpressionMatching_Approach2.java`](./Solution0010_RegularExpressionMatching_Approach2.java)

```java
import java.util.*;

enum Result {
    TRUE,
    FALSE,
}

public class Solution0010_RegularExpressionMatching_Approach2 {
    Result[][] memo;

    public boolean isMatch(String text, String pattern) {
        memo = new Result[text.length() + 1][pattern.length() + 1];
        return dp(0, 0, text, pattern);
    }

    public boolean dp(int i, int j, String text, String pattern) {
        if (memo[i][j] != null) {
            return memo[i][j] == Result.TRUE;
        }
        boolean ans;
        if (j == pattern.length()) {
            ans = i == text.length();
        } else {
            boolean first_match =
                (i < text.length() &&
                    (pattern.charAt(j) == text.charAt(i) ||
                        pattern.charAt(j) == '.'));

            if (j + 1 < pattern.length() && pattern.charAt(j + 1) == '*') {
                ans = (dp(i, j + 2, text, pattern) ||
                    (first_match && dp(i + 1, j, text, pattern)));
            } else {
                ans = first_match && dp(i + 1, j + 1, text, pattern);
            }
        }
        memo[i][j] = ans ? Result.TRUE : Result.FALSE;
        return ans;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0010_RegularExpressionMatching_Approach3.java`](./Solution0010_RegularExpressionMatching_Approach3.java)

```java
import java.util.*;

public class Solution0010_RegularExpressionMatching_Approach3 {
    public boolean isMatch(String text, String pattern) {
        boolean[][] dp = new boolean[text.length() + 1][pattern.length() + 1];
        dp[text.length()][pattern.length()] = true;

        for (int i = text.length(); i >= 0; i--) {
            for (int j = pattern.length() - 1; j >= 0; j--) {
                boolean first_match =
                    (i < text.length() &&
                        (pattern.charAt(j) == text.charAt(i) ||
                            pattern.charAt(j) == '.'));
                if (j + 1 < pattern.length() && pattern.charAt(j + 1) == '*') {
                    dp[i][j] = dp[i][j + 2] || (first_match && dp[i + 1][j]);
                } else {
                    dp[i][j] = first_match && dp[i + 1][j + 1];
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

- [`Solution0010_RegularExpressionMatching_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0010_regular_expression_matching/java/Solution0010_RegularExpressionMatching_Approach1Test.java)
- [`Solution0010_RegularExpressionMatching_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0010_regular_expression_matching/java/Solution0010_RegularExpressionMatching_Approach2Test.java)
- [`Solution0010_RegularExpressionMatching_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0010_regular_expression_matching/java/Solution0010_RegularExpressionMatching_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
