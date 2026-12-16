<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #132 — Palindrome Partitioning II

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#132** | 🔴 Hard | String, Dynamic Programming | [`Solution0132_PalindromePartitioningIi.java`](./Solution0132_PalindromePartitioningIi.java) | [Open Problem](https://leetcode.com/problems/palindrome-partitioning-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, partition `s` such that every substring of the partition is a palindrome.

Return _the**minimum** cuts needed for a palindrome partitioning of_ `s`.

**Example 1:**
    
    
    **Input:** s = "aab"
    **Output:** 1
    **Explanation:** The palindrome partitioning ["aa","b"] could be produced using 1 cut.
    

**Example 2:**
    
    
    **Input:** s = "a"
    **Output:** 0
    

**Example 3:**
    
    
    **Input:** s = "ab"
    **Output:** 1
    

**Constraints:**

  * `1 <= s.length <= 2000`
  * `s` consists of lowercase English letters only.

---

## ☕ Java Solutions

### 💡 Approach 1: [Using DP🔥] | Beginner Friendly Explanation🚀 | Java, C++, Python, JavaScript — [`Solution0132_PalindromePartitioningIi.java`](./Solution0132_PalindromePartitioningIi.java)

#### 📝 Explanation

**🧠 Intuition**

The problem asks for the minimum number of cuts needed to partition a string such that every resulting substring is a palindrome.

To solve this efficiently, we use a two-step Dynamic Programming approach:

1. **Palindrome Check:** We need to quickly know if any substring `s[i...j]` is a palindrome. We precompute this in a 2D boolean table to avoid redundant  checks.
2. **Minimum Cut Calculation:** We define `dp[i]` as the minimum cuts needed for the prefix `s[0...i]`. To find `dp[i]`, we look for a position `j` such that `s[j+1...i]` is a palindrome. If it is, then the total cuts could be `dp[j] + 1`.

---

**🚀 Approach**

1. **Palindrome Precomputation (`isPal`):**
* A substring `s[start...end]` is a palindrome if:
* The characters at `start` and `end` are the same.
* The inner substring `s[start+1...end-1]` is also a palindrome (or the length is ).

2. **Cut DP (`dp`):**
* Iterate through the string from `i = 0` to `n-1`.
* **Case 1:** If `s[0...i]` is already a palindrome, `dp[i] = 0` (no cuts needed).
* **Case 2:** If not, initialize `dp[i]` with the maximum possible cuts (`i`). Then, check every possible split point `j < i`. If the suffix `s[j+1...i]` is a palindrome, update:
`dp[i] = Math.min(dp[i], dp[j] + 1)`

3. **Result:** Return `dp[n-1]`.

**⚙️ Dry Run Analogy**

Imagine you are cutting a long chocolate bar. You want to cut it into pieces that are all "symmetrical" (palindromes). Before making the last cut to separate the end piece, you check if that end piece is symmetrical. If it is, you look at the minimum cuts you already made for the rest of the bar and just add one more cut.

---

**📈 Complexity**

* **Time complexity:**  — We use  to precompute the palindrome table and  to fill the `dp` array.
* **Space complexity:**  — Required to store the `isPal` boolean matrix.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/palindrome-partitioning-ii/solutions/7579649/)_

```java
import java.util.*;

public class Solution0132_PalindromePartitioningIi {
    public int minCut(String s) {
        int n = s.length();
        if (n <= 1) return 0;

        boolean[][] isPal = new boolean[n][n];
        // Precompute palindrome table using DP
        for (int end = 0; end < n; end++) {
            for (int start = 0; start <= end; start++) {
                if (s.charAt(start) == s.charAt(end) && 
                   (end - start <= 2 || isPal[start + 1][end - 1])) {
                    isPal[start][end] = true;
                }
            }
        }

        int[] dp = new int[n];
        for (int i = 0; i < n; i++) {
            if (isPal[0][i]) {
                dp[i] = 0; // No cut needed if s[0...i] is a palindrome
            } else {
                dp[i] = i; // Max cuts: one for each character
                for (int j = 0; j < i; j++) {
                    if (isPal[j + 1][i]) {
                        // If suffix is palindrome, total = cuts for prefix + 1
                        dp[i] = Math.min(dp[i], dp[j] + 1);
                    }
                }
            }
        }
        return dp[n - 1];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0132_PalindromePartitioningIiTest.java`](../../../../../../test/java/leetcode/dp/lc_0132_palindrome_partitioning_ii/java/Solution0132_PalindromePartitioningIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
