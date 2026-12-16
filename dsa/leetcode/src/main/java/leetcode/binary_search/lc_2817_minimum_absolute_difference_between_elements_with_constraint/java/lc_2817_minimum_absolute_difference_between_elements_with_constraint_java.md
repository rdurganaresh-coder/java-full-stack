<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2817 — Minimum Absolute Difference Between Elements With Constraint

### *Binary Search · Array, Binary Search, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2817** | 🟡 Medium | Array, Binary Search, Ordered Set | [`Solution2817_MinimumAbsoluteDifferenceBetweenElementsWithConstraint.java`](./Solution2817_MinimumAbsoluteDifferenceBetweenElementsWithConstraint.java) | [Open Problem](https://leetcode.com/problems/minimum-absolute-difference-between-elements-with-constraint/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and an integer `x`.

Find the **minimum absolute difference** between two elements in the array that are at least `x` indices apart.

In other words, find two indices `i` and `j` such that `abs(i - j) >= x` and `abs(nums[i] - nums[j])` is minimized.

Return _an integer denoting the**minimum** absolute difference between two elements that are at least_ `x` _indices apart_.

**Example 1:**
    
    
    **Input:** nums = [4,3,2,4], x = 2
    **Output:** 0
    **Explanation:** We can select nums[0] = 4 and nums[3] = 4. 
    They are at least 2 indices apart, and their absolute difference is the minimum, 0. 
    It can be shown that 0 is the optimal answer.
    

**Example 2:**
    
    
    **Input:** nums = [5,3,2,10,15], x = 1
    **Output:** 1
    **Explanation:** We can select nums[1] = 3 and nums[2] = 2.
    They are at least 1 index apart, and their absolute difference is the minimum, 1.
    It can be shown that 1 is the optimal answer.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,3,4], x = 3
    **Output:** 3
    **Explanation:** We can select nums[0] = 1 and nums[3] = 4.
    They are at least 3 indices apart, and their absolute difference is the minimum, 3.
    It can be shown that 3 is the optimal answer.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `0 <= x < nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2817_MinimumAbsoluteDifferenceBetweenElementsWithConstraint.java`](./Solution2817_MinimumAbsoluteDifferenceBetweenElementsWithConstraint.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

1. Add elements less than x to the multi set
2. find the upper bound of the current element in the multi set.
3. As we get the next larger number, check the diff with it and also with the previous element and take the min.

**C++**

**Java**

---

<b>Here is an article of my last interview experience - A Journey to FAANG Company, I recomand you to go through this to know which all resources I have used & how I cracked interview at Amazon:
https://leetcode.com/discuss/interview-experience/3171859/Journey-to-a-FAANG-Company-Amazon-or-SDE2-(L5)-or-Bangalore-or-Oct-2022-Accepted

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-absolute-difference-between-elements-with-constraint/solutions/3901637/)_

```java
import java.util.*;

public class Solution2817_MinimumAbsoluteDifferenceBetweenElementsWithConstraint {
    public int minAbsoluteDifference(List<Integer> nums, int x) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2817_MinimumAbsoluteDifferenceBetweenElementsWithConstraintTest.java`](../../../../../../test/java/leetcode/binary_search/lc_2817_minimum_absolute_difference_between_elements_with_constraint/java/Solution2817_MinimumAbsoluteDifferenceBetweenElementsWithConstraintTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
