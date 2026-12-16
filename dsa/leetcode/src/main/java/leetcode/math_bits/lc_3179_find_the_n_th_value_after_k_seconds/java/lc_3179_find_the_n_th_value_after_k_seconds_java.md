<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3179 — Find the N-th Value After K Seconds

### *Bit Manipulation & Math · Array, Math, Simulation, Combinatorics, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3179** | 🟡 Medium | Array, Math, Simulation, Combinatorics, Prefix Sum | [`Solution3179_FindTheNThValueAfterKSeconds.java`](./Solution3179_FindTheNThValueAfterKSeconds.java) | [Open Problem](https://leetcode.com/problems/find-the-n-th-value-after-k-seconds/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integers `n` and `k`.

Initially, you start with an array `a` of `n` integers where `a[i] = 1` for all `0 <= i <= n - 1`. After each second, you simultaneously update each element to be the sum of all its preceding elements plus the element itself. For example, after one second, `a[0]` remains the same, `a[1]` becomes `a[0] + a[1]`, `a[2]` becomes `a[0] + a[1] + a[2]`, and so on.

Return the **value** of `a[n - 1]` after `k` seconds.

Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

**Input:** n = 4, k = 5

**Output:** 56

**Explanation:**

Second | State After  
---|---  
0 | [1,1,1,1]  
1 | [1,2,3,4]  
2 | [1,3,6,10]  
3 | [1,4,10,20]  
4 | [1,5,15,35]  
5 | [1,6,21,56]  
  
**Example 2:**

**Input:** n = 5, k = 3

**Output:** 35

**Explanation:**

Second | State After  
---|---  
0 | [1,1,1,1,1]  
1 | [1,2,3,4,5]  
2 | [1,3,6,10,15]  
3 | [1,4,10,20,35]  
  
**Constraints:**

  * `1 <= n, k <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3179_FindTheNThValueAfterKSeconds.java`](./Solution3179_FindTheNThValueAfterKSeconds.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Easy Video Explanation**

**Code (Space O(N*N))**

**Code (Space O(N))**

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
    O(N*N)

**If you like the solution Please Upvote and subscribe to my youtube channel**

***It Motivates me to record more videos***

*Thank you* \uD83D\uDE00

_Explanation source: [original post](https://leetcode.com/problems/find-the-n-th-value-after-k-seconds/solutions/5282084/)_

```java
import java.util.*;

public class Solution3179_FindTheNThValueAfterKSeconds {
    public int valueAfterKSeconds(int n, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3179_FindTheNThValueAfterKSecondsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_3179_find_the_n_th_value_after_k_seconds/java/Solution3179_FindTheNThValueAfterKSecondsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
