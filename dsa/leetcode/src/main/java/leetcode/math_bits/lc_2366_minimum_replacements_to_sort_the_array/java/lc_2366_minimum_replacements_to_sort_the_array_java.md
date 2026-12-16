<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2366 — Minimum Replacements to Sort the Array

### *Bit Manipulation & Math · Array, Math, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2366** | 🔴 Hard | Array, Math, Greedy | [`Solution2366_MinimumReplacementsToSortTheArray.java`](./Solution2366_MinimumReplacementsToSortTheArray.java) | [Open Problem](https://leetcode.com/problems/minimum-replacements-to-sort-the-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. In one operation you can replace any element of the array with **any two** elements that **sum** to it.

  * For example, consider `nums = [5,6,7]`. In one operation, we can replace `nums[1]` with `2` and `4` and convert `nums` to `[5,2,4,7]`.



Return _the minimum number of operations to make an array that is sorted in**non-decreasing** order_.

**Example 1:**
    
    
    **Input:** nums = [3,9,3]
    **Output:** 2
    **Explanation:** Here are the steps to sort the array in non-decreasing order:
    - From [3,9,3], replace the 9 with 3 and 6 so the array becomes [3,3,6,3]
    - From [3,3,6,3], replace the 6 with 3 and 3 so the array becomes [3,3,3,3,3]
    There are 2 steps to sort the array in non-decreasing order. Therefore, we return 2.
    
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4,5]
    **Output:** 0
    **Explanation:** The array is already in non-decreasing order. Therefore, we return 0. 
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2366_MinimumReplacementsToSortTheArray.java`](./Solution2366_MinimumReplacementsToSortTheArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Problem Understanding**

The problem requires us to determine the **minimum number of operations** needed to make an array **sorted** in non-decreasing order. Each operation involves **replacing** an element with **two elements** that sum to it.

**Logic Used in the problem**

The logic revolves around the idea of iteratively choosing the **optimal replacement strategy** for each element to ensure non-decreasing order while **minimizing the number of operations**. The division operation is used to determine how many times an element needs to be divided to fit within the constraints of non-decreasing order. This approach **cleverly balances the need for replacement operations** with the goal of keeping the array sorted with minimal changes.
<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

1. **Traverse** the array in reverse order.
2. For each element, check if it is **greater** than the **previously** encountered element (last).
3. If the current element is greater, **calculate the number of times** it needs to be divided to become less than or equal to the last element.
4. **Update** the last element to the value that the **current element** needs to be divided by.
5.**Add** the calculated number of operations (divisions - 1) to the **total count** of operations.
6. **Repeat** these steps for all elements in the array.
<!-- Describe your approach to solving the problem. -->

**SMALL REQUEST : If you found this post even remotely helpful, be kind enough to smash a upvote. I will be grateful.I will be motivated\uD83D\uDE0A\uD83D\uDE0A**

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**SMALL REQUEST : If you found this post even remotely helpful, be kind enough to smash a upvote. I will be grateful.I will be motivated\uD83D\uDE0A\uD83D\uDE0A**

_Explanation source: [original post](https://leetcode.com/problems/minimum-replacements-to-sort-the-array/solutions/3978548/)_

```java
import java.util.*;

public class Solution2366_MinimumReplacementsToSortTheArray {
    public long minimumReplacement(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2366_MinimumReplacementsToSortTheArrayTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2366_minimum_replacements_to_sort_the_array/java/Solution2366_MinimumReplacementsToSortTheArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
