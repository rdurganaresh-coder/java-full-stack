<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1092 — Shortest Common Supersequence

### *Dynamic Programming · String, Dynamic Programming, Longest Common Subsequence*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1092** | 🔴 Hard | String, Dynamic Programming, Longest Common Subsequence | [`Solution1092_ShortestCommonSupersequence_Approach1.java`](./Solution1092_ShortestCommonSupersequence_Approach1.java) · [`Solution1092_ShortestCommonSupersequence_Approach2.java`](./Solution1092_ShortestCommonSupersequence_Approach2.java) · [`Solution1092_ShortestCommonSupersequence_Approach3.java`](./Solution1092_ShortestCommonSupersequence_Approach3.java) | [Open Problem](https://leetcode.com/problems/shortest-common-supersequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two strings `str1` and `str2`, return _the shortest string that has both_`str1` _and_`str2` _as**subsequences**_. If there are multiple valid strings, return **any** of them.

A string `s` is a **subsequence** of string `t` if deleting some number of characters from `t` (possibly `0`) results in the string `s`.

**Example 1:**
    
    
    **Input:** str1 = "abac", str2 = "cab"
    **Output:** "cabac"
    **Explanation:** 
    str1 = "abac" is a subsequence of "cabac" because we can delete the first "c".
    str2 = "cab" is a subsequence of "cabac" because we can delete the last "ac".
    The answer provided is the shortest such string that satisfies these properties.
    

**Example 2:**
    
    
    **Input:** str1 = "aaaaaaaa", str2 = "aaaaaaaa"
    **Output:** "aaaaaaaa"
    

**Constraints:**

  * `1 <= str1.length, str2.length <= 1000`
  * `str1` and `str2` consist of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1092_ShortestCommonSupersequence_Approach1.java`](./Solution1092_ShortestCommonSupersequence_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

When I first saw this problem, I realized that we need to find a string that contains both input strings as subsequences. The naive approach would be to simply concatenate the two strings, but that's inefficient. A better approach would be to find the common parts between the two strings and avoid duplicating them.

**Approach**

1. First, I find the Longest Common Subsequence (LCS) of the two strings using dynamic programming. The LCS represents characters that appear in both strings in the same order.
2. Then, I construct the Shortest Common Supersequence by:
    - Starting from the end of both strings and working backwards
    - If the characters from both strings match, I include it only once
    - If they differ, I include characters from both strings
    - Finally, I add any remaining characters from either string
3. Reverse the constructed string to get the final answer.

**For example, with "abac" and "cab"**

- Build a DP table to find the LCS
- Trace back through the table to build the supersequence
- The result is "cabac" which contains both "abac" and "cab" as subsequences

**Complexity**

- Time complexity: O(m*n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(m*n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/shortest-common-supersequence/solutions/6475874/)_

```java
import java.util.*;

public class Solution1092_ShortestCommonSupersequence_Approach1 {

    public String shortestCommonSupersequence(String str1, String str2) {
        // Base case: both strings are empty
        if (str1.isEmpty() && str2.isEmpty()) {
            return "";
        }

        // Base case: one string is empty, append the other string
        if (str1.isEmpty()) {
            return str2;
        }

        if (str2.isEmpty()) {
            return str1;
        }

        // If the first characters match, include it in the supersequence
        if (str1.charAt(0) == str2.charAt(0)) {
            return (
                str1.charAt(0) +
                shortestCommonSupersequence(
                    str1.substring(1),
                    str2.substring(1)
                )
            );
        } else {
            // Try both options: picking from str1 or str2, and choose the shorter one
            String pickStr1 =
                str1.charAt(0) +
                shortestCommonSupersequence(str1.substring(1), str2);
            String pickStr2 =
                str2.charAt(0) +
                shortestCommonSupersequence(str1, str2.substring(1));

            return (pickStr1.length() < pickStr2.length())
                ? pickStr1
                : pickStr2;
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1092_ShortestCommonSupersequence_Approach2.java`](./Solution1092_ShortestCommonSupersequence_Approach2.java)

```java
import java.util.*;

public class Solution1092_ShortestCommonSupersequence_Approach2 {

    public String shortestCommonSupersequence(String str1, String str2) {
        Map<String, String> memo = new HashMap<>();
        return helper(str1, str2, memo);
    }

    private String helper(String str1, String str2, Map<String, String> memo) {
        String memoKey = str1 + " " + str2;

        // Check if result is already computed
        if (memo.containsKey(memoKey)) {
            return memo.get(memoKey);
        }

        // Base case: both strings are empty
        if (str1.isEmpty() && str2.isEmpty()) {
            return "";
        }

        // Base case: one string is empty, append the other string
        if (str1.isEmpty()) {
            return str2;
        }
        if (str2.isEmpty()) {
            return str1;
        }

        // If the first characters match, include it in the supersequence
        if (str1.charAt(0) == str2.charAt(0)) {
            String result =
                str1.charAt(0) +
                helper(str1.substring(1), str2.substring(1), memo);
            memo.put(memoKey, result);
            return result;
        }

        // Try both options: picking from str1 or str2, and choose the shorter one
        String pickStr1 =
            str1.charAt(0) + helper(str1.substring(1), str2, memo);
        String pickStr2 =
            str2.charAt(0) + helper(str1, str2.substring(1), memo);

        String result = (pickStr1.length() < pickStr2.length())
            ? pickStr1
            : pickStr2;
        memo.put(memoKey, result);
        return result;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1092_ShortestCommonSupersequence_Approach3.java`](./Solution1092_ShortestCommonSupersequence_Approach3.java)

```java
import java.util.*;

public class Solution1092_ShortestCommonSupersequence_Approach3 {

    public String shortestCommonSupersequence(String str1, String str2) {
        int str1Length = str1.length();
        int str2Length = str2.length();

        // Initialize the first row (when str1 is empty, the supersequence is str2's prefix)
        String[] prevRow = new String[str2Length + 1];
        for (int col = 0; col <= str2Length; col++) {
            prevRow[col] = str2.substring(0, col);
        }

        // Fill the DP table row by row
        for (int row = 1; row <= str1Length; row++) {
            // Initialize the first column (when str2 is empty, the supersequence is str1's prefix)
            String[] currRow = new String[str2Length + 1];
            currRow[0] = str1.substring(0, row);

            for (int col = 1; col <= str2Length; col++) {
                // If characters match, extend the supersequence from the diagonal value
                if (str1.charAt(row - 1) == str2.charAt(col - 1)) {
                    currRow[col] = prevRow[col - 1] + str1.charAt(row - 1);
                } else {
                    // If characters do not match, choose the shorter supersequence
                    // From previous row (exclude current str1 char)
                    String pickS1 = prevRow[col];
                    // From previous column (exclude current str2 char)
                    String pickS2 = currRow[col - 1];

                    currRow[col] = (pickS1.length() < pickS2.length())
                        ? pickS1 + str1.charAt(row - 1)
                        : pickS2 + str2.charAt(col - 1);
                }
            }
            // Move to the next row (update previous row reference)
            prevRow = currRow;
        }

        // Return the shortest common supersequence from the last cell
        return prevRow[str2Length];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1092_ShortestCommonSupersequence_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1092_shortest_common_supersequence/java/Solution1092_ShortestCommonSupersequence_Approach1Test.java)
- [`Solution1092_ShortestCommonSupersequence_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1092_shortest_common_supersequence/java/Solution1092_ShortestCommonSupersequence_Approach2Test.java)
- [`Solution1092_ShortestCommonSupersequence_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1092_shortest_common_supersequence/java/Solution1092_ShortestCommonSupersequence_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
