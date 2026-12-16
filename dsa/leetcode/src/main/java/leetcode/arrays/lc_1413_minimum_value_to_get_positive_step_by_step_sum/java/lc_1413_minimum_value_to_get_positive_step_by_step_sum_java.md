<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1413 — Minimum Value to Get Positive Step by Step Sum

### *Arrays, Hashing & Greedy · Array, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1413** | 🟢 Easy | Array, Prefix Sum | [`Solution1413_MinimumValueToGetPositiveStepByStepSum.java`](./Solution1413_MinimumValueToGetPositiveStepByStepSum.java) | [Open Problem](https://leetcode.com/problems/minimum-value-to-get-positive-step-by-step-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `nums`, you start with an initial **positive** value _startValue_ _._

In each iteration, you calculate the step by step sum of _startValue_ plus elements in `nums` (from left to right).

Return the minimum **positive** value of  _startValue_ such that the step by step sum is never less than 1.

**Example 1:**
    
    
    **Input:** nums = [-3,2,-3,4,2]
    **Output:** 5
    **Explanation:** If you choose startValue = 4, in the third iteration your step by step sum is less than 1.
    **step by step sum**
    **startValue = 4 | startValue = 5 | nums**
      (4 **-3** ) = 1  | (5 **-3** ) = 2    |  -3
      (1 **+2** ) = 3  | (2 **+2** ) = 4    |   2
      (3 **-3** ) = 0  | (4 **-3** ) = 1    |  -3
      (0 **+4** ) = 4  | (1 **+4** ) = 5    |   4
      (4 **+2** ) = 6  | (5 **+2** ) = 7    |   2
    

**Example 2:**
    
    
    **Input:** nums = [1,2]
    **Output:** 1
    **Explanation:** Minimum start value should be positive. 
    

**Example 3:**
    
    
    **Input:** nums = [1,-2,-3]
    **Output:** 5
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `-100 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1413_MinimumValueToGetPositiveStepByStepSum.java`](./Solution1413_MinimumValueToGetPositiveStepByStepSum.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Given data:
1) The value of `startValue` is **positive**
2) Minimum value of step by step sum is 1
3) To return to minimum postive `startValue` which gives step sum greater than 1

Assume the minimum `startValue` to be `x`.
Considering the example `nums = [-3,2,-3,4,2]`, the working is as follows:
x - 3 >=1                                             same as  x >= (1 - 3)
(x - 3) + 2 >=1                                    same as  x >= ((1 - ( -3 )) - 2)
((x - 3) + 2) - 3) >=1                           same as  x >= ((1 - ( -3 )) - 2) + 3)
.
.
.
(((((x - 3) + 2) - 3) + 4) + 2) >= 1       same as  x >= (((((1 - ( -3 )) -2) + 3) - 4) -2)

Starting with the `max` value as 1, since the sum is greater than 1 always
Maximum of step by step sum is taken, the final answer is the value of `max`

_Explanation source: [original post](https://leetcode.com/problems/minimum-value-to-get-positive-step-by-step-sum/solutions/585806/)_

```java
import java.util.*;

public class Solution1413_MinimumValueToGetPositiveStepByStepSum {
    public int minStartValue(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1413_MinimumValueToGetPositiveStepByStepSumTest.java`](../../../../../../test/java/leetcode/arrays/lc_1413_minimum_value_to_get_positive_step_by_step_sum/java/Solution1413_MinimumValueToGetPositiveStepByStepSumTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
