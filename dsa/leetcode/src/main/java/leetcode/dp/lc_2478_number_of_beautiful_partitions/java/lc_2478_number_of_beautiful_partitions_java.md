<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2478 — Number of Beautiful Partitions

### *Dynamic Programming · String, Dynamic Programming, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2478** | 🔴 Hard | String, Dynamic Programming, Prefix Sum | [`Solution2478_NumberOfBeautifulPartitions.java`](./Solution2478_NumberOfBeautifulPartitions.java) | [Open Problem](https://leetcode.com/problems/number-of-beautiful-partitions/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` that consists of the digits `'1'` to `'9'` and two integers `k` and `minLength`.

A partition of `s` is called **beautiful** if:

  * `s` is partitioned into `k` non-intersecting substrings.
  * Each substring has a length of **at least** `minLength`.
  * Each substring starts with a **prime** digit and ends with a **non-prime** digit. Prime digits are `'2'`, `'3'`, `'5'`, and `'7'`, and the rest of the digits are non-prime.



Return _the number of**beautiful** partitions of _`s`. Since the answer may be very large, return it **modulo** `10^9 + 7`.

A **substring** is a contiguous sequence of characters within a string.

**Example 1:**
    
    
    **Input:** s = "23542185131", k = 3, minLength = 2
    **Output:** 3
    **Explanation:** There exists three ways to create a beautiful partition:
    "2354 | 218 | 5131"
    "2354 | 21851 | 31"
    "2354218 | 51 | 31"
    

**Example 2:**
    
    
    **Input:** s = "23542185131", k = 3, minLength = 3
    **Output:** 1
    **Explanation:** There exists one way to create a beautiful partition: "2354 | 218 | 5131".
    

**Example 3:**
    
    
    **Input:** s = "3312958", k = 3, minLength = 1
    **Output:** 1
    **Explanation:** There exists one way to create a beautiful partition: "331 | 29 | 58".
    

**Constraints:**

  * `1 <= k, minLength <= s.length <= 1000`
  * `s` consists of the digits `'1'` to `'9'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2478_NumberOfBeautifulPartitions.java`](./Solution2478_NumberOfBeautifulPartitions.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**DFS+MEMO**

- First we identify all the indices that you can make a cut, a non-prime number followed by a prime number
\t- Save these indices to a separate list.
- It becomes a question of which combination of indices you want to select to satisify the two conditions:
\t-  each partition has a length >= minLength
\t-  Total number of partitions are exactly k
\t\t-  This means you select k-1 valid begin indices within the array, 1st begin is always 0
-  Complexity, where m is the number of valid indices for making a cut
\t-  TC: O(k * m)
\t-  SC:  O(k * m)
**[18ms 100% DP](https://leetcode.com/submissions/detail/847896444/)**

- dp[i-1][j] means number of Beautiful Partitions for partitioning substring [0, j) into i-1 partitions
\t- when j is a valid end, dp[i][j] will come from sum of dp[i-1][pre], where pre is a good previous cut and at least minLength apart from j
\t- There you go with dp[k][n]
- TC: O(k * (n - minLength)
- SC: O(n * k)

**[16ms DP, over engineering](https://leetcode.com/submissions/detail/847721032/)**

[17ms](https://leetcode.com/submissions/detail/847753735/)
16ms and 17ms are using the same logic, very minor implementation difference

_Explanation source: [original post](https://leetcode.com/problems/number-of-beautiful-partitions/solutions/2834170/)_

```java
import java.util.*;

public class Solution2478_NumberOfBeautifulPartitions {
    public int beautifulPartitions(String s, int k, int minLength) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2478_NumberOfBeautifulPartitionsTest.java`](../../../../../../test/java/leetcode/dp/lc_2478_number_of_beautiful_partitions/java/Solution2478_NumberOfBeautifulPartitionsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
