<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2248 — Intersection of Multiple Arrays

### *Arrays, Hashing & Greedy · Array, Hash Table, Sorting, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2248** | 🟢 Easy | Array, Hash Table, Sorting, Counting | [`Solution2248_IntersectionOfMultipleArrays.java`](./Solution2248_IntersectionOfMultipleArrays.java) | [Open Problem](https://leetcode.com/problems/intersection-of-multiple-arrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a 2D integer array `nums` where `nums[i]` is a non-empty array of **distinct** positive integers, return _the list of integers that are present in**each array** of_ `nums` _sorted in**ascending order**_. 

**Example 1:**
    
    
    **Input:** nums = [[_**3**_ ,1,2,_**4**_ ,5],[1,2,_**3**_ ,_**4**_],[_**3**_ ,_**4**_ ,5,6]]
    **Output:** [3,4]
    **Explanation:** 
    The only integers present in each of nums[0] = [_**3**_ ,1,2,_**4**_ ,5], nums[1] = [1,2,_**3**_ ,_**4**_], and nums[2] = [_**3**_ ,_**4**_ ,5,6] are 3 and 4, so we return [3,4].

**Example 2:**
    
    
    **Input:** nums = [[1,2,3],[4,5,6]]
    **Output:** []
    **Explanation:** 
    There does not exist any integer present both in nums[0] and nums[1], so we return an empty list [].
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= sum(nums[i].length) <= 1000`
  * `1 <= nums[i][j] <= 1000`
  * All the values of `nums[i]` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2248_IntersectionOfMultipleArrays.java`](./Solution2248_IntersectionOfMultipleArrays.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Java**

**C++**

**+ 3-Line Java**

My repositories with leetcode problems solving - [Java](https://github.com/FLlGHT/algorithms/tree/master/j-algorithms/src/main/java),  [C++](https://github.com/FLlGHT/algorithms/tree/master/c-algorithms/src/main/c%2B%2B)

_Explanation source: [original post](https://leetcode.com/problems/intersection-of-multiple-arrays/solutions/1977345/)_

```java
import java.util.*;

public class Solution2248_IntersectionOfMultipleArrays {
    public List<Integer> intersection(int[][] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2248_IntersectionOfMultipleArraysTest.java`](../../../../../../test/java/leetcode/arrays/lc_2248_intersection_of_multiple_arrays/java/Solution2248_IntersectionOfMultipleArraysTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
