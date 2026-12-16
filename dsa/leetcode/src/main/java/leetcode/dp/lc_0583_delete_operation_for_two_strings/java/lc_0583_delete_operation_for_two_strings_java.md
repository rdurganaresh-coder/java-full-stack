<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #583 — Delete Operation for Two Strings

### *Dynamic Programming · String, Dynamic Programming, Longest Common Subsequence*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#583** | 🟡 Medium | String, Dynamic Programming, Longest Common Subsequence | [`Solution0583_DeleteOperationForTwoStrings_Approach1.java`](./Solution0583_DeleteOperationForTwoStrings_Approach1.java) · [`Solution0583_DeleteOperationForTwoStrings_Approach2.java`](./Solution0583_DeleteOperationForTwoStrings_Approach2.java) | [Open Problem](https://leetcode.com/problems/delete-operation-for-two-strings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two strings `word1` and `word2`, return _the minimum number of**steps** required to make_ `word1` _and_ `word2` _the same_.

In one **step** , you can delete exactly one character in either string.

**Example 1:**
    
    
    **Input:** word1 = "sea", word2 = "eat"
    **Output:** 2
    **Explanation:** You need one step to make "sea" to "ea" and another step to make "eat" to "ea".
    

**Example 2:**
    
    
    **Input:** word1 = "leetcode", word2 = "etco"
    **Output:** 4
    

**Constraints:**

  * `1 <= word1.length, word2.length <= 500`
  * `word1` and `word2` consist of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: [Beats 98.39%🔥] | Beginner Friendly Explanation🚀 | Java, C++, Python, JavaScript — [`Solution0583_DeleteOperationForTwoStrings_Approach1.java`](./Solution0583_DeleteOperationForTwoStrings_Approach1.java)

#### 📝 Explanation

**🧠 Intuition**

The problem asks for the minimum number of steps to make two strings identical, where each step consists of deleting a character from either string.

The most efficient way to achieve this is to keep the **Longest Common Subsequence (LCS)** of both strings untouched and delete everything else. If the LCS has a length , then:

* We delete `word1.length - L` characters from the first string.
* We delete `word2.length - L` characters from the second string.

Total deletions = `(n - L) + (m - L)` = `n + m - 2L`.

---

**🚀 Approach**

1. **LCS Calculation:** Use a 2D DP table `dp[n+1][m+1]` where `dp[i][j]` stores the length of the LCS of `word1[0...i-1]` and `word2[0...j-1]`.
2. **Transitions:**
* If `str1[i-1] == str2[j-1]`, the characters match: `dp[i][j] = 1 + dp[i-1][j-1]`.
* Otherwise, take the maximum of excluding a character from either string: `dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1])`.

3. **Result Derivation:** Apply the formula `total_length - 2 * LCS_length` to get the minimum deletions.

---

**📈 Complexity**

* **Time complexity:**  — We fill every cell of the  DP matrix once.
* **Space complexity:**  — To store the 2D DP table.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/delete-operation-for-two-strings/solutions/7565184/)_

```java
import java.util.*;

public class Solution0583_DeleteOperationForTwoStrings_Approach1 {
    public int minDistance(String word1, String word2) {
        char[] str1 = word1.toCharArray();
        char[] str2 = word2.toCharArray();
        int n = str1.length;
        int m = str2.length;

        int[][] dp = new int[n + 1][m + 1];

        // Standard LCS DP approach
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (str1[i - 1] == str2[j - 1]) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        
        // Final Formula: n + m - 2 * LCS
        return n + m - 2 * dp[n][m];
    }
}
```

### 💡 Approach 2: From LCS to Minimum Deletions | Intuitive DP Solution (Beats 92%) — [`Solution0583_DeleteOperationForTwoStrings_Approach2.java`](./Solution0583_DeleteOperationForTwoStrings_Approach2.java)

#### 📝 Explanation

**Intuition**

We need to make both strings equal by deleting characters. Instead of directly thinking about deletions, let’s ask: what will remain after all deletions?

The part that will remain common in both strings is their Longest Common Subsequence (LCS).

A subsequence is a sequence we can form by deleting some (or no) characters without changing the order.

The LCS is the longest sequence that appears in both strings.

For example:
word1 = "sea", word2 = "eat"
LCS = "ea" (length = 2).

Now, to make both strings equal, we must delete everything except the LCS:

From word1, delete characters not in LCS → m - lcs

From word2, delete characters not in LCS → n - lcs

So, total deletions = (m - lcs) + (n - lcs).

**Approach**

1. Compute the length of the LCS using Dynamic Programming.

    Create a DP table where dp[i][j] represents the LCS length of   the   first i characters of word1 and the first j characters of word2.

    Transition:

    If word1[i-1] == word2[j-1], then this character can be part of     LCS, so:
    dp[i][j] = 1 + dp[i-1][j-1]

    Otherwise, we skip one character from either word1 or word2:
    dp[i][j] = max(dp[i-1][j], dp[i][j-1])

    Initialize dp[0][*] = 0 and dp[*][0] = 0 because LCS with an    empty string is 0.

2. After filling the table, dp[m][n] will give the length of LCS.

3. Final answer = (m - dp[m][n]) + (n - dp[m][n]).

**Complexity**

- Time complexity:
O(m * n), since we fill an m × n DP table.

- Space complexity:
O(m * n) for the DP table

_Explanation source: [original post](https://leetcode.com/problems/delete-operation-for-two-strings/solutions/7169273/)_

```java
import java.util.*;

public class Solution0583_DeleteOperationForTwoStrings_Approach2 {
    public int minDistance(String s1, String s2) {
        int m= s1.length();
        int n= s2.length();
        int dp[][]= new int[m+1][n+1];

        for(int i=1; i<m+1; i++){
            for(int j=1; j<n+1; j++){
                if(s1.charAt(i-1) == s2.charAt(j-1)){
                    dp[i][j]= dp[i-1][j-1]+1;
                }else{
                    dp[i][j]= Math.max(dp[i-1][j], dp[i][j-1]);
                }
            }
        }

        return (m-dp[m][n]) + (n-dp[m][n]);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0583_DeleteOperationForTwoStrings_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0583_delete_operation_for_two_strings/java/Solution0583_DeleteOperationForTwoStrings_Approach1Test.java)
- [`Solution0583_DeleteOperationForTwoStrings_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0583_delete_operation_for_two_strings/java/Solution0583_DeleteOperationForTwoStrings_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
