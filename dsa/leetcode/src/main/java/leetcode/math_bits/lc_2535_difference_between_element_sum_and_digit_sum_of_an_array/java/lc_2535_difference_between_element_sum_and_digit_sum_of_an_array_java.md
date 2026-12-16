<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2535 — Difference Between Element Sum and Digit Sum of an Array

### *Bit Manipulation & Math · Array, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2535** | 🟢 Easy | Array, Math | [`Solution2535_DifferenceBetweenElementSumAndDigitSumOfAnArray.java`](./Solution2535_DifferenceBetweenElementSumAndDigitSumOfAnArray.java) | [Open Problem](https://leetcode.com/problems/difference-between-element-sum-and-digit-sum-of-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a positive integer array `nums`.

  * The **element sum** is the sum of all the elements in `nums`.
  * The **digit sum** is the sum of all the digits (not necessarily distinct) that appear in `nums`.



Return _the**absolute** difference between the **element sum** and **digit sum** of _`nums`.

**Note** that the absolute difference between two integers `x` and `y` is defined as `|x - y|`.

**Example 1:**
    
    
    **Input:** nums = [1,15,6,3]
    **Output:** 9
    **Explanation:** 
    The element sum of nums is 1 + 15 + 6 + 3 = 25.
    The digit sum of nums is 1 + 1 + 5 + 6 + 3 = 16.
    The absolute difference between the element sum and digit sum is |25 - 16| = 9.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** 0
    **Explanation:**
    The element sum of nums is 1 + 2 + 3 + 4 = 10.
    The digit sum of nums is 1 + 2 + 3 + 4 = 10.
    The absolute difference between the element sum and digit sum is |10 - 10| = 0.
    

**Constraints:**

  * `1 <= nums.length <= 2000`
  * `1 <= nums[i] <= 2000`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2535_DifferenceBetweenElementSumAndDigitSumOfAnArray.java`](./Solution2535_DifferenceBetweenElementSumAndDigitSumOfAnArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

The absolute value condition is a red herring. The sum of digits (`digitSum`) is always no greater than `sum(nums)`.

[https://leetcode.com/problems/difference-between-element-sum-and-digit-sum-of-an-array/submissions/1450875576/?submissionId=1450875753](https://leetcode.com/problems/difference-between-element-sum-and-digit-sum-of-an-array/submissions/1450875576/?submissionId=1450875753)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(*N*), in which *N* ~ `len(nums)`.

_Explanation source: [original post](https://leetcode.com/problems/difference-between-element-sum-and-digit-sum-of-an-array/solutions/3053953/)_

```java
import java.util.*;

public class Solution2535_DifferenceBetweenElementSumAndDigitSumOfAnArray {
    public int differenceOfSum(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2535_DifferenceBetweenElementSumAndDigitSumOfAnArrayTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2535_difference_between_element_sum_and_digit_sum_of_an_array/java/Solution2535_DifferenceBetweenElementSumAndDigitSumOfAnArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
