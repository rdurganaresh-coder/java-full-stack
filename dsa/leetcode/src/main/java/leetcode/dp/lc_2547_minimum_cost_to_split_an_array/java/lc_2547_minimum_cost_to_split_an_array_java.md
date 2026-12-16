<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2547 — Minimum Cost to Split an Array

### *Dynamic Programming · Array, Hash Table, Dynamic Programming, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2547** | 🔴 Hard | Array, Hash Table, Dynamic Programming, Counting | [`Solution2547_MinimumCostToSplitAnArray.java`](./Solution2547_MinimumCostToSplitAnArray.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-to-split-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`.

Split the array into some number of non-empty subarrays. The **cost** of a split is the sum of the **importance value** of each subarray in the split.

Let `trimmed(subarray)` be the version of the subarray where all numbers which appear only once are removed.

  * For example, `trimmed([3,1,2,4,3,4]) = [3,4,3,4].`



The **importance value** of a subarray is `k + trimmed(subarray).length`.

  * For example, if a subarray is `[1,2,3,3,3,4,4]`, then trimmed(`[1,2,3,3,3,4,4]) = [3,3,3,4,4].`The importance value of this subarray will be `k + 5`.



Return _the minimum possible cost of a split of_`nums`.

A **subarray** is a contiguous **non-empty** sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [1,2,1,2,1,3,3], k = 2
    **Output:** 8
    **Explanation:** We split nums to have two subarrays: [1,2], [1,2,1,3,3].
    The importance value of [1,2] is 2 + (0) = 2.
    The importance value of [1,2,1,3,3] is 2 + (2 + 2) = 6.
    The cost of the split is 2 + 6 = 8. It can be shown that this is the minimum possible cost among all the possible splits.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,1,2,1], k = 2
    **Output:** 6
    **Explanation:** We split nums to have two subarrays: [1,2], [1,2,1].
    The importance value of [1,2] is 2 + (0) = 2.
    The importance value of [1,2,1] is 2 + (2) = 4.
    The cost of the split is 2 + 4 = 6. It can be shown that this is the minimum possible cost among all the possible splits.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,1,2,1], k = 5
    **Output:** 10
    **Explanation:** We split nums to have one subarray: [1,2,1,2,1].
    The importance value of [1,2,1,2,1] is 5 + (3 + 2) = 10.
    The cost of the split is 10. It can be shown that this is the minimum possible cost among all the possible splits.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `0 <= nums[i] < nums.length`
  * `1 <= k <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2547_MinimumCostToSplitAnArray.java`](./Solution2547_MinimumCostToSplitAnArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
see comment in code

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(n^2)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
DP or DFS+memo are pretty much the same thing, left to right or right to left

**[dp without optimization, 422ms](https://leetcode.com/problems/minimum-cost-to-split-an-array/submissions/884045466/)**

**[82ms dfs+memo](https://leetcode.com/problems/minimum-cost-to-split-an-array/submissions/884041186/)**

**[35 ms dp, 100%](https://leetcode.com/problems/minimum-cost-to-split-an-array/submissions/884031284/)**

same as 1st dp solution, but optimize the use of map to int array, which speeds up significantly in this problem.

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-split-an-array/solutions/3092167/)_

```java
import java.util.*;

public class Solution2547_MinimumCostToSplitAnArray {
    public int minCost(int[] nums, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2547_MinimumCostToSplitAnArrayTest.java`](../../../../../../test/java/leetcode/dp/lc_2547_minimum_cost_to_split_an_array/java/Solution2547_MinimumCostToSplitAnArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
