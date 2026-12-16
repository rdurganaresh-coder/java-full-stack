<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3077 — Maximum Strength of K Disjoint Subarrays

### *Dynamic Programming · Array, Dynamic Programming, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3077** | 🔴 Hard | Array, Dynamic Programming, Prefix Sum | [`Solution3077_MaximumStrengthOfKDisjointSubarrays.java`](./Solution3077_MaximumStrengthOfKDisjointSubarrays.java) | [Open Problem](https://leetcode.com/problems/maximum-strength-of-k-disjoint-subarrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `nums` with length `n`, and a positive **odd** integer `k`.

Select exactly **`k`** disjoint subarrays **`sub_1, sub_2, ..., sub_k`** from `nums` such that the last element of `sub_i` appears before the first element of `sub_{i+1}` for all `1 <= i <= k-1`. The goal is to maximize their combined strength.

The strength of the selected subarrays is defined as:

`strength = k * sum(sub_1)- (k - 1) * sum(sub_2) + (k - 2) * sum(sub_3) - ... - 2 * sum(sub_{k-1}) + sum(sub_k)`

where **`sum(sub_i)`** is the sum of the elements in the `i`-th subarray.

Return the **maximum** possible strength that can be obtained from selecting exactly **`k`** disjoint subarrays from `nums`.

**Note** that the chosen subarrays **don't** need to cover the entire array.

**Example 1:**

**Input:** nums = [1,2,3,-1,2], k = 3

**Output:** 22

**Explanation:**

The best possible way to select 3 subarrays is: nums[0..2], nums[3..3], and nums[4..4]. The strength is calculated as follows:

`strength = 3 * (1 + 2 + 3) - 2 * (-1) + 2 = 22`

**Example 2:**

**Input:** nums = [12,-2,-2,-2,-2], k = 5

**Output:** 64

**Explanation:**

The only possible way to select 5 disjoint subarrays is: nums[0..0], nums[1..1], nums[2..2], nums[3..3], and nums[4..4]. The strength is calculated as follows:

`strength = 5 * 12 - 4 * (-2) + 3 * (-2) - 2 * (-2) + (-2) = 64`

**Example 3:**

**Input:** nums = [-1,-2,-3], k = 1

**Output:** -1

**Explanation:**

The best possible way to select 1 subarray is: nums[0..0]. The strength is -1.

**Constraints:**

  * `1 <= n <= 10^4`
  * `-10^9 <= nums[i] <= 10^9`
  * `1 <= k <= n`
  * `1 <= n * k <= 10^6`
  * `k` is odd.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3077_MaximumStrengthOfKDisjointSubarrays.java`](./Solution3077_MaximumStrengthOfKDisjointSubarrays.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

<!-- Describe your approach to solving the problem. -->
We will be implementing a dynamic programming approach to find the **maximum strength** based on the given list of integers (nums) and an integer parameter (k) that indicates we need to choose **k disjoint subarrays**.

We will then iterate through the elements of `nums` and calculates the `maximum strength` at each step, storing intermediate results in the `dp` array. The final result is obtained from the last cell of the dp array.

**Explaination**

**Here\'s a step-by-step explanation of the code**

- Initialize a 2D list dp with dimensions (`k + 1`) x (`len(nums) + 1`) and fill it with zeros. This list will be used for dynamic programming to store intermediate results.
- Use nested loops to iterate over the possible values of `i` and `j`. `i` ranges from `1 to k` (inclusive), and `j` ranges from `i - 1` to the length of `nums - 1`.
- Inside the loops, calculate the **maximum strength** using the following logic:

    - Initialize `maxsum` to negative infinity and curr to negative infinity, *so that we can calculate the max value later without adding extra edge cases*.
    - Calculate the `multiplier` based on the parity of i. If i is odd, set multiplier to `k + 1 - i`; otherwise, set it to `i - 1 - k`. (For some who were asking: `i - 1 - k` is just `-1 * (k + 1 - i)`).
    - Iterate over the elements in `nums` starting from `index i - 1`.
    - Update `curr` by taking the maximum of two values: the sum of the current element multiplied by multiplier and the corresponding value from the previous row in the dp array added to the current element multiplied by multiplier.
    - Update `maxsum` to be the maximum of its current value and `curr`.
    - Update the dp array at position `[i][j + 1]` with the calculated `maxsum`.

- After completing the loops, return the value stored in `dp[-1][-1]`, which represents the **maximum strength**.

_Explanation source: [original post](https://leetcode.com/problems/maximum-strength-of-k-disjoint-subarrays/solutions/4851566/)_

```java
import java.util.*;

public class Solution3077_MaximumStrengthOfKDisjointSubarrays {
    public long maximumStrength(int[] nums, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3077_MaximumStrengthOfKDisjointSubarraysTest.java`](../../../../../../test/java/leetcode/dp/lc_3077_maximum_strength_of_k_disjoint_subarrays/java/Solution3077_MaximumStrengthOfKDisjointSubarraysTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
