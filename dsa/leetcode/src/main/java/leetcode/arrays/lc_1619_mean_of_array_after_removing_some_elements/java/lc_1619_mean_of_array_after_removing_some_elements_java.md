<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1619 — Mean of Array After Removing Some Elements

### *Arrays, Hashing & Greedy · Array, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1619** | 🟢 Easy | Array, Sorting | [`Solution1619_MeanOfArrayAfterRemovingSomeElements.java`](./Solution1619_MeanOfArrayAfterRemovingSomeElements.java) | [Open Problem](https://leetcode.com/problems/mean-of-array-after-removing-some-elements/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `arr`, return _the mean of the remaining integers after removing the smallest`5%` and the largest `5%` of the elements._

Answers within `10^-5` of the **actual answer** will be considered accepted.

**Example 1:**
    
    
    **Input:** arr = [1,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,3]
    **Output:** 2.00000
    **Explanation:** After erasing the minimum and the maximum values of this array, all elements are equal to 2, so the mean is 2.
    

**Example 2:**
    
    
    **Input:** arr = [6,2,7,5,1,2,0,3,10,2,5,0,5,5,0,8,7,6,8,0]
    **Output:** 4.00000
    

**Example 3:**
    
    
    **Input:** arr = [6,0,7,0,7,5,7,8,3,4,0,7,8,1,6,8,1,1,2,4,8,1,9,5,4,3,8,5,10,8,6,6,1,0,6,10,8,2,3,4]
    **Output:** 4.77778
    

**Constraints:**

  * `20 <= arr.length <= 1000`
  * `arr.length`******is a multiple** of `20`.
  * `0 <= arr[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1619_MeanOfArrayAfterRemovingSomeElements.java`](./Solution1619_MeanOfArrayAfterRemovingSomeElements.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Bruteforce O(n log(n)) is obvious. Let\'s find something more interesting:

O(n) logic - we actually do not need neither values of upper nor lower 5% bounds, as well any specific order for the rest of the array. How can we partition our array in the way that left part of the array will be always smaller than right? - Quick Select!

As step 1 we partition first 5% of smallest numbers, as step 2 we partitioning 90%  (in original array size terms) starting from 5% index, so the final partitioning looks like [5% smallest, 90% mid, 5% of largest entries]

_Explanation source: [original post](https://leetcode.com/problems/mean-of-array-after-removing-some-elements/solutions/899277/)_

```java
import java.util.*;

public class Solution1619_MeanOfArrayAfterRemovingSomeElements {
    public double trimMean(int[] arr) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1619_MeanOfArrayAfterRemovingSomeElementsTest.java`](../../../../../../test/java/leetcode/arrays/lc_1619_mean_of_array_after_removing_some_elements/java/Solution1619_MeanOfArrayAfterRemovingSomeElementsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
