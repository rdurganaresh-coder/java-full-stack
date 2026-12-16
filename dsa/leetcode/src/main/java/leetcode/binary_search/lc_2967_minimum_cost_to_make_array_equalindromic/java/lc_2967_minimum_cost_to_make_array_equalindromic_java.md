<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2967 — Minimum Cost to Make Array Equalindromic

### *Binary Search · Array, Math, Binary Search, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2967** | 🟡 Medium | Array, Math, Binary Search, Greedy, Sorting | [`Solution2967_MinimumCostToMakeArrayEqualindromic.java`](./Solution2967_MinimumCostToMakeArrayEqualindromic.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-to-make-array-equalindromic/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`.

In one **operation** , you may choose an index `i` and either increment or decrement `nums[i]` by 1.

Return the **minimum** number of operations required to make every element in `nums` **equal** to the **same** positive palindromic integer.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5]
    **Output:** 6
    **Explanation:** Increment nums[0] twice and nums[1] once, then decrement nums[3] once and nums[4] twice. After 6 operations, nums becomes [3,3,3,3,3], and 3 is a positive palindromic integer.
    It can be shown that this is the minimum number of operations required.
    

**Example 2:**
    
    
    **Input:** nums = [10,12,13,14,15]
    **Output:** 11
    **Explanation:** Increment nums[0] once, then decrement nums[1], nums[2], nums[3], and nums[4] by 1, 2, 3, and 4, respectively. After 11 operations, nums becomes [11,11,11,11,11], and 11 is a positive palindromic integer.
    It can be shown that this is the minimum number of operations required.
    

**Example 3:**
    
    
    **Input:** nums = [22,33,22,33,22]
    **Output:** 22
    **Explanation:** Decrement nums[1] and nums[3] by 11 each. After 22 operations, nums becomes [22,22,22,22,22], and 22 is a positive palindromic integer.
    It can be shown that this is the minimum number of operations required.
    

**Constraints:**

  * `1 <= n <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2967_MinimumCostToMakeArrayEqualindromic.java`](./Solution2967_MinimumCostToMakeArrayEqualindromic.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Complexity**

- Time complexity: $$O(n log n)$$

- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-make-array-equalindromic/solutions/4414721/)_

```java
import java.util.*;

public class Solution2967_MinimumCostToMakeArrayEqualindromic {
    public long minimumCost(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2967_MinimumCostToMakeArrayEqualindromicTest.java`](../../../../../../test/java/leetcode/binary_search/lc_2967_minimum_cost_to_make_array_equalindromic/java/Solution2967_MinimumCostToMakeArrayEqualindromicTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
