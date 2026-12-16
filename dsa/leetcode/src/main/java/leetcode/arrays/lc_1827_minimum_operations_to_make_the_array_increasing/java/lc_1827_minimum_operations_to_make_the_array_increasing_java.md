<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1827 — Minimum Operations to Make the Array Increasing

### *Arrays, Hashing & Greedy · Array, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1827** | 🟢 Easy | Array, Greedy | [`Solution1827_MinimumOperationsToMakeTheArrayIncreasing.java`](./Solution1827_MinimumOperationsToMakeTheArrayIncreasing.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-make-the-array-increasing/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` (**0-indexed**). In one operation, you can choose an element of the array and increment it by `1`.

  * For example, if `nums = [1,2,3]`, you can choose to increment `nums[1]` to make `nums = [1,_**3**_ ,3]`.



Return _the**minimum** number of operations needed to make_ `nums` _**strictly** **increasing**._

An array `nums` is **strictly increasing** if `nums[i] < nums[i+1]` for all `0 <= i < nums.length - 1`. An array of length `1` is trivially strictly increasing.

**Example 1:**
    
    
    **Input:** nums = [1,1,1]
    **Output:** 3
    **Explanation:** You can do the following operations:
    1) Increment nums[2], so nums becomes [1,1,_**2**_].
    2) Increment nums[1], so nums becomes [1,_**2**_ ,2].
    3) Increment nums[2], so nums becomes [1,2,_**3**_].
    

**Example 2:**
    
    
    **Input:** nums = [1,5,2,4,1]
    **Output:** 14
    

**Example 3:**
    
    
    **Input:** nums = [8]
    **Output:** 0
    

**Constraints:**

  * `1 <= nums.length <= 5000`
  * `1 <= nums[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1827_MinimumOperationsToMakeTheArrayIncreasing.java`](./Solution1827_MinimumOperationsToMakeTheArrayIncreasing.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Using num as the latest value to compare with next nums[i], instead of increasing nums[i] and using it to compare with nums[i+1]. Changing the value of nums[i] costs more time than changing the value of the variable num.

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-the-array-increasing/solutions/1232997/)_

```java
import java.util.*;

public class Solution1827_MinimumOperationsToMakeTheArrayIncreasing {
    public int minOperations(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1827_MinimumOperationsToMakeTheArrayIncreasingTest.java`](../../../../../../test/java/leetcode/arrays/lc_1827_minimum_operations_to_make_the_array_increasing/java/Solution1827_MinimumOperationsToMakeTheArrayIncreasingTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
