<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2835 — Minimum Operations to Form Subsequence With Target Sum

### *Bit Manipulation & Math · Array, Greedy, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2835** | 🔴 Hard | Array, Greedy, Bit Manipulation | [`Solution2835_MinimumOperationsToFormSubsequenceWithTargetSum.java`](./Solution2835_MinimumOperationsToFormSubsequenceWithTargetSum.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-form-subsequence-with-target-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `nums` consisting of **non-negative** powers of `2`, and an integer `target`.

In one operation, you must apply the following changes to the array:

  * Choose any element of the array `nums[i]` such that `nums[i] > 1`.
  * Remove `nums[i]` from the array.
  * Add **two** occurrences of `nums[i] / 2` to the **end** of `nums`.



Return the _**minimum number of operations** you need to perform so that _`nums` _contains a**subsequence** whose elements sum to_ `target`. If it is impossible to obtain such a subsequence, return `-1`.

A **subsequence** is an array that can be derived from another array by deleting some or no elements without changing the order of the remaining elements.

**Example 1:**
    
    
    **Input:** nums = [1,2,8], target = 7
    **Output:** 1
    **Explanation:** In the first operation, we choose element nums[2]. The array becomes equal to nums = [1,2,4,4].
    At this stage, nums contains the subsequence [1,2,4] which sums up to 7.
    It can be shown that there is no shorter sequence of operations that results in a subsequence that sums up to 7.
    

**Example 2:**
    
    
    **Input:** nums = [1,32,1,2], target = 12
    **Output:** 2
    **Explanation:** In the first operation, we choose element nums[1]. The array becomes equal to nums = [1,1,2,16,16].
    In the second operation, we choose element nums[3]. The array becomes equal to nums = [1,1,2,16,8,8]
    At this stage, nums contains the subsequence [1,1,2,8] which sums up to 12.
    It can be shown that there is no shorter sequence of operations that results in a subsequence that sums up to 12.

**Example 3:**
    
    
    **Input:** nums = [1,32,1], target = 35
    **Output:** -1
    **Explanation:** It can be shown that no sequence of operations results in a subsequence that sums up to 35.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 2^30`
  * `nums` consists only of non-negative powers of two.
  * `1 <= target < 2^31`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2835_MinimumOperationsToFormSubsequenceWithTargetSum.java`](./Solution2835_MinimumOperationsToFormSubsequenceWithTargetSum.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Preword**

I noticed most solution will check from small to big,
which is also good.

Here I add another solution,
where we can check from big to small.
<br>

**Intuition**

If total `sum < taregt`, return `-1`.
If the some `sum >= target`,
we can always make up `target`.
<br>

**Explanation**

Check if `sum >= taregt`,
we can return `-1` directly if not.

Then sort the `A` from small to big.
This step can use counting sort with `O(n)`.

Then check the biggest element `a`:

If `tot - a >= target`,
we can skip `a` and make up `target` with smaller integers.
For example, `A = [1,2,16]` and `taregt = 3`, we don\'t need `16`.

If `a <= target`,
we will pick `a`,
we update `tot -= a ` and `target -= a`.

Otherwise,
we need `a` and `a > target`,
we need to split `a` into two `a / 2`.
the operation `res++`.

We keep doing the above checks,
until `target = 0`,
which means we find all integers we need,
finally we return `res`.
<br>

**Complexity**

Time `O(sort)`, can improve to `O(n + 30)` by counting sort.
Space `O(sort)` extra space for quick sort.
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-form-subsequence-with-target-sum/solutions/3965489/)_

```java
import java.util.*;

public class Solution2835_MinimumOperationsToFormSubsequenceWithTargetSum {
    public int minOperations(List<Integer> nums, int target) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2835_MinimumOperationsToFormSubsequenceWithTargetSumTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2835_minimum_operations_to_form_subsequence_with_target_sum/java/Solution2835_MinimumOperationsToFormSubsequenceWithTargetSumTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
