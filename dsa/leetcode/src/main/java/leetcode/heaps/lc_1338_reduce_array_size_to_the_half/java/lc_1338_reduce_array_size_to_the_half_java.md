<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #1338 — Reduce Array Size to The Half

### *Heaps & Priority Queues · Array, Hash Table, Greedy, Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1338** | 🟡 Medium | Array, Hash Table, Greedy, Sorting, Heap (Priority Queue) | [`Solution1338_ReduceArraySizeToTheHalf.java`](./Solution1338_ReduceArraySizeToTheHalf.java) | [Open Problem](https://leetcode.com/problems/reduce-array-size-to-the-half/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `arr`. You can choose a set of integers and remove all the occurrences of these integers in the array.

Return _the minimum size of the set so that**at least** half of the integers of the array are removed_.

**Example 1:**
    
    
    **Input:** arr = [3,3,3,3,5,5,5,2,2,7]
    **Output:** 2
    **Explanation:** Choosing {3,7} will make the new array [5,5,5,2,2] which has size 5 (i.e equal to half of the size of the old array).
    Possible sets of size 2 are {3,5},{3,2},{5,2}.
    Choosing set {2,7} is not possible as it will make the new array [3,3,3,3,5,5,5] which has a size greater than half of the size of the old array.
    

**Example 2:**
    
    
    **Input:** arr = [7,7,7,7,7,7]
    **Output:** 1
    **Explanation:** The only possible set you can choose is {7}. This will make the new array empty.
    

**Constraints:**

  * `2 <= arr.length <= 10^5`
  * `arr.length` is even.
  * `1 <= arr[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1338_ReduceArraySizeToTheHalf.java`](./Solution1338_ReduceArraySizeToTheHalf.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Watch this video \uD83E\uDC83 for the better explanation of the code.**

https://t.me/dsacoder  \u2B05\u2B05 **Telegram link** to discuss leetcode daily questions and other dsa problems

**C++**

**PYTHON**(copied)- https://leetcode.com/problems/reduce-array-size-to-the-half/discuss/496703/Python-Simple-Greedy-Solution-using-Counter-and-Sorting

**JAVA**(copied)-https://leetcode.com/problems/reduce-array-size-to-the-half/discuss/496714/Java-O(N)-solution

_Explanation source: [original post](https://leetcode.com/problems/reduce-array-size-to-the-half/solutions/2442400/)_

```java
import java.util.*;

public class Solution1338_ReduceArraySizeToTheHalf {
    public int minSetSize(int[] arr) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1338_ReduceArraySizeToTheHalfTest.java`](../../../../../../test/java/leetcode/heaps/lc_1338_reduce_array_size_to_the_half/java/Solution1338_ReduceArraySizeToTheHalfTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
