<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #899 — Orderly Queue

### *Bit Manipulation & Math · Math, String, Sorting, Lexicographically Minimal String Rotation*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#899** | 🔴 Hard | Math, String, Sorting, Lexicographically Minimal String Rotation | [`Solution0899_OrderlyQueue.java`](./Solution0899_OrderlyQueue.java) | [Open Problem](https://leetcode.com/problems/orderly-queue/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` and an integer `k`. You can choose one of the first `k` letters of `s` and append it at the end of the string.

Return _the lexicographically smallest string you could have after applying the mentioned step any number of moves_.

**Example 1:**
    
    
    **Input:** s = "cba", k = 1
    **Output:** "acb"
    **Explanation:** 
    In the first move, we move the 1^st character 'c' to the end, obtaining the string "bac".
    In the second move, we move the 1^st character 'b' to the end, obtaining the final result "acb".
    

**Example 2:**
    
    
    **Input:** s = "baaca", k = 3
    **Output:** "aaabc"
    **Explanation:** 
    In the first move, we move the 1^st character 'b' to the end, obtaining the string "aacab".
    In the second move, we move the 3^rd character 'c' to the end, obtaining the final result "aaabc".
    

**Constraints:**

  * `1 <= k <= s.length <= 1000`
  * `s` consist of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0899_OrderlyQueue.java`](./Solution0899_OrderlyQueue.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

When K>=2, any permutation is possible. So I used counting sort.
When K==1, find the lexicographically smallest rotated sequence. And I found an O(n) solution for this case. Quite similar to the KMP method.
Any comment or counter-example is welcome.

_Explanation source: [original post](https://leetcode.com/problems/orderly-queue/solutions/541497/)_

```java
import java.util.*;

public class Solution0899_OrderlyQueue {
    public String orderlyQueue(String s, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0899_OrderlyQueueTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0899_orderly_queue/java/Solution0899_OrderlyQueueTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
