<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1567 — Maximum Length of Subarray With Positive Product

### *Dynamic Programming · Array, Dynamic Programming, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1567** | 🟡 Medium | Array, Dynamic Programming, Greedy | [`Solution1567_MaximumLengthOfSubarrayWithPositiveProduct.java`](./Solution1567_MaximumLengthOfSubarrayWithPositiveProduct.java) | [Open Problem](https://leetcode.com/problems/maximum-length-of-subarray-with-positive-product/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `nums`, find the maximum length of a subarray where the product of all its elements is positive.

A subarray of an array is a consecutive sequence of zero or more values taken out of that array.

Return _the maximum length of a subarray with positive product_.

**Example 1:**
    
    
    **Input:** nums = [1,-2,-3,4]
    **Output:** 4
    **Explanation:** The array nums already has a positive product of 24.
    

**Example 2:**
    
    
    **Input:** nums = [0,1,-2,-3,-4]
    **Output:** 3
    **Explanation:** The longest subarray with positive product is [1,-2,-3] which has a product of 6.
    Notice that we cannot include 0 in the subarray since that'll make the product 0 which is not positive.

**Example 3:**
    
    
    **Input:** nums = [-1,-2,-3,0,1]
    **Output:** 2
    **Explanation:** The longest subarray with positive product is [-1,-2] or [-2,-3].
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^9 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1567_MaximumLengthOfSubarrayWithPositiveProduct.java`](./Solution1567_MaximumLengthOfSubarrayWithPositiveProduct.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**
At every iteration, tracking maximum length of positive multiplicative result and negative multiplicative result can help.
Multiplicative Result : result(+ve/-ve) of multiplication of bunch of numbers(some of which can be +ve/-ve)

**Algorithm**
1. If we see a 0, we gotta start off things again
2. If we see a positive number :
\t\t2.1. Increase length of positive mutilpicative result till now.
\t\t2.2. Increase length of negative  mutilpicative result till now, unless we had not encountered any negative before.
3. If we see a negative number:
\t\t3.1. It\'s time to swap positive and negative multiplicative results\' lengths and do similar task as we did in above case.
4. In each iteration, use the length of positive mutilpicative result to compute answer.

**Dry Run**

Answer : Max(all these positive_len values) => 7

_Explanation source: [original post](https://leetcode.com/problems/maximum-length-of-subarray-with-positive-product/solutions/820072/)_

```java
import java.util.*;

public class Solution1567_MaximumLengthOfSubarrayWithPositiveProduct {
    public int getMaxLen(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1567_MaximumLengthOfSubarrayWithPositiveProductTest.java`](../../../../../../test/java/leetcode/dp/lc_1567_maximum_length_of_subarray_with_positive_product/java/Solution1567_MaximumLengthOfSubarrayWithPositiveProductTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
