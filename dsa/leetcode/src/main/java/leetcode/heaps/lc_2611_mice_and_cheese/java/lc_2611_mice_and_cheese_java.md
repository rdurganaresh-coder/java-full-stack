<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2611 — Mice and Cheese

### *Heaps & Priority Queues · Array, Greedy, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2611** | 🟡 Medium | Array, Greedy, Sorting, Heap (Priority Queue) | [`Solution2611_MiceAndCheese.java`](./Solution2611_MiceAndCheese.java) | [Open Problem](https://leetcode.com/problems/mice-and-cheese/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are two mice and `n` different types of cheese, each type of cheese should be eaten by exactly one mouse.

A point of the cheese with index `i` (**0-indexed**) is:

  * `reward1[i]` if the first mouse eats it.
  * `reward2[i]` if the second mouse eats it.



You are given a positive integer array `reward1`, a positive integer array `reward2`, and a non-negative integer `k`.

Return _**the maximum** points the mice can achieve if the first mouse eats exactly _`k` _types of cheese._

**Example 1:**
    
    
    **Input:** reward1 = [1,1,3,4], reward2 = [4,4,1,1], k = 2
    **Output:** 15
    **Explanation:** In this example, the first mouse eats the 2^nd (0-indexed) and the 3^rd types of cheese, and the second mouse eats the 0^th and the 1^st types of cheese.
    The total points are 4 + 4 + 3 + 4 = 15.
    It can be proven that 15 is the maximum total points that the mice can achieve.
    

**Example 2:**
    
    
    **Input:** reward1 = [1,1], reward2 = [1,1], k = 2
    **Output:** 2
    **Explanation:** In this example, the first mouse eats the 0^th (0-indexed) and 1^st types of cheese, and the second mouse does not eat any cheese.
    The total points are 1 + 1 = 2.
    It can be proven that 2 is the maximum total points that the mice can achieve.
    

**Constraints:**

  * `1 <= n == reward1.length == reward2.length <= 10^5`
  * `1 <= reward1[i], reward2[i] <= 1000`
  * `0 <= k <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2611_MiceAndCheese.java`](./Solution2611_MiceAndCheese.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

Assume take all from the second array.
Check the difference sequence:
`A[0] - B[0], A[1] - B[1], ...`

Take `k` largest from the sequence and sum up.

Return the `res = sum(B) + sum(k largest A[i]-B[i])`
<br>

**Complexity**

Java uses sort
Time `O(nlog)` Space `O(n)`

Python uses heap
Time `O(klogk)` Space `O(k)`

C++ uses quick select would be
Time `O(n)` Space `O(n)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/mice-and-cheese/solutions/3368322/)_

```java
import java.util.*;

public class Solution2611_MiceAndCheese {
    public int miceAndCheese(int[] reward1, int[] reward2, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2611_MiceAndCheeseTest.java`](../../../../../../test/java/leetcode/heaps/lc_2611_mice_and_cheese/java/Solution2611_MiceAndCheeseTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
