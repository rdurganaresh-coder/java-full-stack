<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #996 — Number of Squareful Arrays

### *Dynamic Programming · Array, Hash Table, Math, Dynamic Programming, Backtracking, Bit Manipulation, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#996** | 🔴 Hard | Array, Hash Table, Math, Dynamic Programming, Backtracking, Bit Manipulation, Bitmask | [`Solution0996_NumberOfSquarefulArrays.java`](./Solution0996_NumberOfSquarefulArrays.java) | [Open Problem](https://leetcode.com/problems/number-of-squareful-arrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

An array is **squareful** if the sum of every pair of adjacent elements is a **perfect square**.

Given an integer array nums, return _the number of permutations of_`nums` _that are**squareful**_.

Two permutations `perm1` and `perm2` are different if there is some index `i` such that `perm1[i] != perm2[i]`.

**Example 1:**
    
    
    **Input:** nums = [1,17,8]
    **Output:** 2
    **Explanation:** [1,8,17] and [17,8,1] are the valid permutations.
    

**Example 2:**
    
    
    **Input:** nums = [2,2,2]
    **Output:** 1
    

**Constraints:**

  * `1 <= nums.length <= 12`
  * `0 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0996_NumberOfSquarefulArrays.java`](./Solution0996_NumberOfSquarefulArrays.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

1. Avoid duplicate numbers in recursion by sorting
    and use the  trick while iterating

2. Before entering another recursion level check to make sure you are forming a square <-- this part I figured out post-contest

\t
\t

Full code below
For you:

_Explanation source: [original post](https://leetcode.com/problems/number-of-squareful-arrays/solutions/238593/)_

```java
import java.util.*;

public class Solution0996_NumberOfSquarefulArrays {
    public int numSquarefulPerms(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0996_NumberOfSquarefulArraysTest.java`](../../../../../../test/java/leetcode/dp/lc_0996_number_of_squareful_arrays/java/Solution0996_NumberOfSquarefulArraysTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
