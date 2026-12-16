<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #3255 — Find the Power of K-Size Subarrays II

### *Sliding Window & Two Pointers · Array, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3255** | 🟡 Medium | Array, Sliding Window | [`Solution3255_FindThePowerOfKSizeSubarraysIi.java`](./Solution3255_FindThePowerOfKSizeSubarraysIi.java) | [Open Problem](https://leetcode.com/problems/find-the-power-of-k-size-subarrays-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `nums` of length `n` and a _positive_ integer `k`.

The **power** of an array is defined as:

  * Its **maximum** element if _all_ of its elements are **consecutive** and **sorted** in **ascending** order.
  * -1 otherwise.



You need to find the **power** of all subarrays of `nums` of size `k`.

Return an integer array `results` of size `n - k + 1`, where `results[i]` is the _power_ of `nums[i..(i + k - 1)]`.

**Example 1:**

**Input:** nums = [1,2,3,4,3,2,5], k = 3

**Output:** [3,4,-1,-1,-1]

**Explanation:**

There are 5 subarrays of `nums` of size 3:

  * `[1, 2, 3]` with the maximum element 3.
  * `[2, 3, 4]` with the maximum element 4.
  * `[3, 4, 3]` whose elements are **not** consecutive.
  * `[4, 3, 2]` whose elements are **not** sorted.
  * `[3, 2, 5]` whose elements are **not** consecutive.



**Example 2:**

**Input:** nums = [2,2,2,2,2], k = 4

**Output:** [-1,-1]

**Example 3:**

**Input:** nums = [3,2,3,2,3,2], k = 2

**Output:** [-1,3,-1,3,-1]

**Constraints:**

  * `1 <= n == nums.length <= 10^5`
  * `1 <= nums[i] <= 10^6`
  * `1 <= k <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3255_FindThePowerOfKSizeSubarraysIi.java`](./Solution3255_FindThePowerOfKSizeSubarraysIi.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

<!-- Describe your approach to solving the problem. -->
Whenever we encounter a consecutive element, just increment the count.
If count reaches window size \'k\' means you have good window.
If prevEL is not consecutive, just reset the counter.

_Explanation source: [original post](https://leetcode.com/problems/find-the-power-of-k-size-subarrays-ii/solutions/5650978/)_

```java
import java.util.*;

public class Solution3255_FindThePowerOfKSizeSubarraysIi {
    public int[] resultsArray(int[] nums, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3255_FindThePowerOfKSizeSubarraysIiTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_3255_find_the_power_of_k_size_subarrays_ii/java/Solution3255_FindThePowerOfKSizeSubarraysIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
