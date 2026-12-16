<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2541 — Minimum Operations to Make Array Equal II

### *Bit Manipulation & Math · Array, Math, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2541** | 🟡 Medium | Array, Math, Greedy | [`Solution2541_MinimumOperationsToMakeArrayEqualIi.java`](./Solution2541_MinimumOperationsToMakeArrayEqualIi.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-make-array-equal-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integer arrays `nums1` and `nums2` of equal length `n` and an integer `k`. You can perform the following operation on `nums1`:

  * Choose two indexes `i` and `j` and increment `nums1[i]` by `k` and decrement `nums1[j]` by `k`. In other words, `nums1[i] = nums1[i] + k` and `nums1[j] = nums1[j] - k`.



`nums1` is said to be **equal** to `nums2` if for all indices `i` such that `0 <= i < n`, `nums1[i] == nums2[i]`.

Return _the**minimum** number of operations required to make _`nums1` _equal to_`nums2`. If it is impossible to make them equal, return `-1`.

**Example 1:**
    
    
    **Input:** nums1 = [4,3,1,4], nums2 = [1,3,7,1], k = 3
    **Output:** 2
    **Explanation:** In 2 operations, we can transform nums1 to nums2.
    1^st operation: i = 2, j = 0. After applying the operation, nums1 = [1,3,4,4].
    2^nd operation: i = 2, j = 3. After applying the operation, nums1 = [1,3,7,1].
    One can prove that it is impossible to make arrays equal in fewer operations.

**Example 2:**
    
    
    **Input:** nums1 = [3,8,5,2], nums2 = [2,4,1,6], k = 1
    **Output:** -1
    **Explanation:** It can be proved that it is impossible to make the two arrays equal.
    

**Constraints:**

  * `n == nums1.length == nums2.length`
  * `2 <= n <= 10^5`
  * `0 <= nums1[i], nums2[j] <= 10^9`
  * `0 <= k <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2541_MinimumOperationsToMakeArrayEqualIi.java`](./Solution2541_MinimumOperationsToMakeArrayEqualIi.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

1. Traverse `nums1` and `nums2` and check if each of the corresponding difference is divisible by `k`;  If not, impossible to make the two arrays equal;
2. If yes, accumulate the difference to `bal`, which will be `0` after traversal if it is possible to make the two arrays equal;
3. Accumulate the times of the positive difference of `k`, and return it if `bal == 0`.

**Analysis**

Time: `O(n)`, space: `O(1)`.

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-array-equal-ii/solutions/3082021/)_

```java
import java.util.*;

public class Solution2541_MinimumOperationsToMakeArrayEqualIi {
    public long minOperations(int[] nums1, int[] nums2, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2541_MinimumOperationsToMakeArrayEqualIiTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2541_minimum_operations_to_make_array_equal_ii/java/Solution2541_MinimumOperationsToMakeArrayEqualIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
