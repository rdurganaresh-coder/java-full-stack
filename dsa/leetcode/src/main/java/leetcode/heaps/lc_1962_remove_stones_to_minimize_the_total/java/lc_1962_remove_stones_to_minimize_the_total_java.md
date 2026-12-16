<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1962 — Remove Stones to Minimize the Total

### *Heaps & Priority Queues · Array, Greedy, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1962** | 🟡 Medium | Array, Greedy, Heap (Priority Queue) | [`Solution1962_RemoveStonesToMinimizeTheTotal.java`](./Solution1962_RemoveStonesToMinimizeTheTotal.java) | [Open Problem](https://leetcode.com/problems/remove-stones-to-minimize-the-total/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `piles`, where `piles[i]` represents the number of stones in the `i^th` pile, and an integer `k`. You should apply the following operation **exactly** `k` times:

  * Choose any `piles[i]` and **remove** `floor(piles[i] / 2)` stones from it.



**Notice** that you can apply the operation on the **same** pile more than once.

Return _the**minimum** possible total number of stones remaining after applying the _`k` _operations_.

`floor(x)` is the **largest** integer that is **smaller** than or **equal** to `x` (i.e., rounds `x` down).

**Example 1:**
    
    
    **Input:** piles = [5,4,9], k = 2
    **Output:** 12
    **Explanation:** Steps of a possible scenario are:
    - Apply the operation on pile 2. The resulting piles are [5,4,_5_].
    - Apply the operation on pile 0. The resulting piles are [_3_ ,4,5].
    The total number of stones in [3,4,5] is 12.
    

**Example 2:**
    
    
    **Input:** piles = [4,3,6,7], k = 3
    **Output:** 12
    **Explanation:** Steps of a possible scenario are:
    - Apply the operation on pile 2. The resulting piles are [4,3,_3_ ,7].
    - Apply the operation on pile 3. The resulting piles are [4,3,3,_4_].
    - Apply the operation on pile 0. The resulting piles are [_2_ ,3,3,4].
    The total number of stones in [2,3,3,4] is 12.
    

**Constraints:**

  * `1 <= piles.length <= 10^5`
  * `1 <= piles[i] <= 10^4`
  * `1 <= k <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1962_RemoveStonesToMinimizeTheTotal.java`](./Solution1962_RemoveStonesToMinimizeTheTotal.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Algorithm:**

Think Greedily \u2013 if we remove stones from the biggest piles first, we will get the optimal result, so the data structure that comes to mind is Max Heap.

1.\tCreate a max heap.
2.\tPush all the piles [i] into the heap.
3.\tIterate until k > 0.
4.\tPop from the heap and decrement the value by floor (val / 2) and push the resultant value back in to the heap.
5.\tFinally, pop all the remaining elements in the heap and total them and return the sum.

_Explanation source: [original post](https://leetcode.com/problems/remove-stones-to-minimize-the-total/solutions/1390274/)_

```java
import java.util.*;

public class Solution1962_RemoveStonesToMinimizeTheTotal {
    public int minStoneSum(int[] piles, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1962_RemoveStonesToMinimizeTheTotalTest.java`](../../../../../../test/java/leetcode/heaps/lc_1962_remove_stones_to_minimize_the_total/java/Solution1962_RemoveStonesToMinimizeTheTotalTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
