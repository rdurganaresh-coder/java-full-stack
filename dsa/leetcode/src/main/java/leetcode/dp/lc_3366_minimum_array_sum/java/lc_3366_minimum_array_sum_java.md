<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3366 — Minimum Array Sum

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3366** | 🟡 Medium | Array, Dynamic Programming | [`Solution3366_MinimumArraySum.java`](./Solution3366_MinimumArraySum.java) | [Open Problem](https://leetcode.com/problems/minimum-array-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and three integers `k`, `op1`, and `op2`.

You can perform the following operations on `nums`:

  * **Operation 1** : Choose an index `i` and divide `nums[i]` by 2, **rounding up** to the nearest whole number. You can perform this operation at most `op1` times, and not more than **once** per index.
  * **Operation 2** : Choose an index `i` and subtract `k` from `nums[i]`, but only if `nums[i]` is greater than or equal to `k`. You can perform this operation at most `op2` times, and not more than **once** per index.



**Note:** Both operations can be applied to the same index, but at most once each.

Return the **minimum** possible **sum** of all elements in `nums` after performing any number of operations.

**Example 1:**

**Input:** nums = [2,8,3,19,3], k = 3, op1 = 1, op2 = 1

**Output:** 23

**Explanation:**

  * Apply Operation 2 to `nums[1] = 8`, making `nums[1] = 5`.
  * Apply Operation 1 to `nums[3] = 19`, making `nums[3] = 10`.
  * The resulting array becomes `[2, 5, 3, 10, 3]`, which has the minimum possible sum of 23 after applying the operations.



**Example 2:**

**Input:** nums = [2,4,3], k = 3, op1 = 2, op2 = 1

**Output:** 3

**Explanation:**

  * Apply Operation 1 to `nums[0] = 2`, making `nums[0] = 1`.
  * Apply Operation 1 to `nums[1] = 4`, making `nums[1] = 2`.
  * Apply Operation 2 to `nums[2] = 3`, making `nums[2] = 0`.
  * The resulting array becomes `[1, 2, 0]`, which has the minimum possible sum of 3 after applying the operations.



**Constraints:**

  * `1 <= nums.length <= 100`
  * `0 <= nums[i] <= 10^5`
  * `0 <= k <= 10^5`
  * `0 <= op1, op2 <= nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3366_MinimumArraySum.java`](./Solution3366_MinimumArraySum.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

For any given index **we have 5 possibilities** :
1. Apply only Operation-1
2. Apply only Operation-2
3. Apply Opertation-1 ===> Then ===> Apply Operation-2
4. Apply Operation-2  ===> Then ===> Apply Operation-1
5. Don\'t apply any operation

**RECURSION (TLE)**

====================================================================================================================
**3-D Dynamic Programming  (Accepted)**

_Explanation source: [original post](https://leetcode.com/problems/minimum-array-sum/solutions/6077183/)_

```java
import java.util.*;

public class Solution3366_MinimumArraySum {
    public int minArraySum(int[] nums, int k, int op1, int op2) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3366_MinimumArraySumTest.java`](../../../../../../test/java/leetcode/dp/lc_3366_minimum_array_sum/java/Solution3366_MinimumArraySumTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
