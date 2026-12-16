<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1312 — Minimum Insertion Steps to Make a String Palindrome

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1312** | 🔴 Hard | String, Dynamic Programming | [`Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach1.java`](./Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach1.java) · [`Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach2.java`](./Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach2.java) · [`Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach3.java`](./Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-insertion-steps-to-make-a-string-palindrome/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`. In one step you can insert any character at any index of the string.

Return _the minimum number of steps_ to make `s` palindrome.

A **Palindrome String** is one that reads the same backward as well as forward.

**Example 1:**
    
    
    **Input:** s = "zzazz"
    **Output:** 0
    **Explanation:** The string "zzazz" is already palindrome we do not need any insertions.
    

**Example 2:**
    
    
    **Input:** s = "mbadm"
    **Output:** 2
    **Explanation:** String can be "mbdadbm" or "mdbabdm".
    

**Example 3:**
    
    
    **Input:** s = "leetcode"
    **Output:** 5
    **Explanation:** Inserting 5 characters the string becomes "leetcodocteel".
    

**Constraints:**

  * `1 <= s.length <= 500`
  * `s` consists of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach1.java`](./Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Please UPVOTE \uD83D\uDC4D**

**!! BIG ANNOUNCEMENT !!**

**Search \uD83D\uDC49`Tech Wired leetcode`**

**Search \uD83D\uDC49`Minimum Insertion Steps to Make a String Palindrome by Tech Wired`**

**OR**

**Click the Link in my Leetcode Profile**

**Approach**

The problem can be solved using dynamic programming. We can create a 2D table dp, where dp[i][j] represents the minimum number of insertions required to make the substring s[i:j+1] a palindrome. The base case is when i=j, where the substring is already a palindrome and no insertions are needed. If s[i] == s[j], then the substring is already a palindrome and we can use the result of dp[i+1][j-1]. Otherwise, we need to insert either a character at index i or j to make them equal, so we take the minimum of dp[i+1][j] and dp[i][j-1] and add 1 to it.

We can fill the table dp using a bottom-up approach. We start with the smallest substrings (length 1) and work up to the entire string. The final answer is stored in dp[0][n-1], where n is the length of the input string s.

However, we can further optimize the space complexity of the solution by using only one row of the 2D table dp at a time. We can iterate over the columns of the table in reverse order and update the row accordingly. By updating the row in reverse order and using a variable to store the previous value of dp[j], we avoid overwriting the values in the row before they are used in the current iteration.

**Intuition**

The problem requires us to find the minimum number of insertions needed to make a string palindrome. We can approach this by breaking down the string into smaller substrings and computing the minimum number of insertions needed for each substring.

If we consider a substring s[i:j+1], we can make it a palindrome by inserting characters at the beginning or end of the substring. We can use dynamic programming to solve the problem by breaking down the string into smaller substrings and computing the minimum number of insertions needed for each substring. By computing the minimum number of insertions needed for each substring, we can find the minimum number of insertions needed to make the entire string palindrome.

The dynamic programming solution uses a 2D table to store the minimum number of insertions needed for each substring. By breaking down the string into smaller substrings and using the results of the smaller substrings to compute the results of the larger substrings, we can find the minimum number of insertions needed to make the entire string palindrome.

_Explanation source: [original post](https://leetcode.com/problems/minimum-insertion-steps-to-make-a-string-palindrome/solutions/3442303/)_

```java
import java.util.*;

public class Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach1 {

    private int lcs(String s1, String s2, int m, int n, int[][] memo) {
        if (m == 0 || n == 0) {
            return 0;
        }
        if (memo[m][n] != -1) {
            return memo[m][n];
        }
        if (s1.charAt(m - 1) == s2.charAt(n - 1)) {
            return memo[m][n] = 1 + lcs(s1, s2, m - 1, n - 1, memo);
        }
        return (
            memo[m][n] = Math.max(
                lcs(s1, s2, m - 1, n, memo),
                lcs(s1, s2, m, n - 1, memo)
            )
        );
    }

    public int minInsertions(String s) {
        int n = s.length();
        String sReverse = new StringBuilder(s).reverse().toString();
        int[][] memo = new int[n + 1][n + 1];

        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= n; j++) {
                memo[i][j] = -1;
            }
        }

        return n - lcs(s, sReverse, n, n, memo);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach2.java`](./Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach2.java)

```java
import java.util.*;

public class Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach2 {

    private int lcs(String s1, String s2, int n) {
        int[][] dp = new int[n + 1][n + 1];

        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= n; j++) {
                if (i == 0 || j == 0) {
                    dp[i][j] = 0;
                } else if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return dp[n][n];
    }

    public int minInsertions(String s) {
        int n = s.length();
        String sReverse = new StringBuilder(s).reverse().toString();

        return n - lcs(s, sReverse, n);
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach3.java`](./Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach3.java)

```java
import java.util.*;

public class Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach3 {

    private int lcs(String s1, String s2, int m, int n) {
        int[] dp = new int[n + 1];
        int[] dpPrev = new int[n + 1];

        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                if (i == 0 || j == 0) {
                    // One of the two strings is empty.
                    dp[j] = 0;
                } else if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[j] = 1 + dpPrev[j - 1];
                } else {
                    dp[j] = Math.max(dpPrev[j], dp[j - 1]);
                }
            }
            dpPrev = dp.clone();
        }

        return dp[n];
    }

    public int minInsertions(String s) {
        int n = s.length();
        String sReverse = new StringBuilder(s).reverse().toString();

        return n - lcs(s, sReverse, n, n);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1312_minimum_insertion_steps_to_make_a_string_palindrome/java/Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach1Test.java)
- [`Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1312_minimum_insertion_steps_to_make_a_string_palindrome/java/Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach2Test.java)
- [`Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1312_minimum_insertion_steps_to_make_a_string_palindrome/java/Solution1312_MinimumInsertionStepsToMakeAStringPalindrome_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
