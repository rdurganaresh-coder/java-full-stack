<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2055 — Plates Between Candles

### *Binary Search · Array, String, Binary Search, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2055** | 🟡 Medium | Array, String, Binary Search, Prefix Sum | [`Solution2055_PlatesBetweenCandles.java`](./Solution2055_PlatesBetweenCandles.java) | [Open Problem](https://leetcode.com/problems/plates-between-candles/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a long table with a line of plates and candles arranged on top of it. You are given a **0-indexed** string `s` consisting of characters `'*'` and `'|'` only, where a `'*'` represents a **plate** and a `'|'` represents a **candle**.

You are also given a **0-indexed** 2D integer array `queries` where `queries[i] = [left_i, right_i]` denotes the **substring** `s[left_i...right_i]` (**inclusive**). For each query, you need to find the **number** of plates **between candles** that are **in the substring**. A plate is considered **between candles** if there is at least one candle to its left **and** at least one candle to its right **in the substring**.

  * For example, `s = "||**||**|*"`, and a query `[3, 8]` denotes the substring `"*||**_**_** |"`. The number of plates between candles in this substring is `2`, as each of the two plates has at least one candle **in the substring** to its left **and** right.



Return _an integer array_ `answer` _where_ `answer[i]` _is the answer to the_ `i^th` _query_.

**Example 1:**

![ex-1](./images/lc_2055_plates_between_candles_img1.png)
    
    
    **Input:** s = "**|**|***|", queries = [[2,5],[5,9]]
    **Output:** [2,3]
    **Explanation:**
    - queries[0] has two plates between candles.
    - queries[1] has three plates between candles.
    

**Example 2:**

![ex-2](./images/lc_2055_plates_between_candles_img2.png)
    
    
    **Input:** s = "***|**|*****|**||**|*", queries = [[1,17],[4,5],[14,17],[5,11],[15,16]]
    **Output:** [9,0,0,0,0]
    **Explanation:**
    - queries[0] has nine plates between candles.
    - The other queries have zero plates between candles.
    

**Constraints:**

  * `3 <= s.length <= 10^5`
  * `s` consists of `'*'` and `'|'` characters.
  * `1 <= queries.length <= 10^5`
  * `queries[i].length == 2`
  * `0 <= left_i <= right_i < s.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2055_PlatesBetweenCandles.java`](./Solution2055_PlatesBetweenCandles.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach 1: Binary Search**

We remember the position of each candle. Then, we binary-search for the leftmost (first) and rightmost (last) candle for each query.

Now, we know how many total items are between the first and last candle, and how many candles are there.

The time complexity of this solution is *O(n log m)*, where *n* is the number of queries, and *m* - the length of the string.

**C++**

**Approach 2: Prefix Sum**

We can count candles between two positions in O(1) using a prefix sum array `dp`. Before we can do that, we need to find the leftmost (first) and rightmost (last) candle for each query.

We can also do it in O(1) by tracking `next` and `prev` candle for each position on the table.

The time complexity of this solution is *O(n + m)*, where *n* is the number of queries, and *m* - the length of the string.

**C++**

**Java**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/plates-between-candles/solutions/1549223/)_

```java
import java.util.*;

public class Solution2055_PlatesBetweenCandles {
    public int[] platesBetweenCandles(String s, int[][] queries) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2055_PlatesBetweenCandlesTest.java`](../../../../../../test/java/leetcode/binary_search/lc_2055_plates_between_candles/java/Solution2055_PlatesBetweenCandlesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
