<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2811 — Check if it is Possible to Split Array

### *Dynamic Programming · Array, Dynamic Programming, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2811** | 🟡 Medium | Array, Dynamic Programming, Greedy | [`Solution2811_CheckIfItIsPossibleToSplitArray.java`](./Solution2811_CheckIfItIsPossibleToSplitArray.java) | [Open Problem](https://leetcode.com/problems/check-if-it-is-possible-to-split-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` of length `n` and an integer `m`. You need to determine if it is possible to split the array into `n` arrays of size 1 by performing a series of steps.

An array is called **good** if:

  * The length of the array is **one** , or
  * The sum of the elements of the array is **greater than or equal** to `m`.



In each step, you can select an existing array (which may be the result of previous steps) with a length of **at least two** and split it into **two** arrays, if both resulting arrays are good.

Return true if you can split the given array into `n` arrays, otherwise return false.

**Example 1:**

**Input:** nums = [2, 2, 1], m = 4

**Output:** true

**Explanation:**

  * Split `[2, 2, 1]` to `[2, 2]` and `[1]`. The array `[1]` has a length of one, and the array `[2, 2]` has the sum of its elements equal to `4 >= m`, so both are good arrays.
  * Split `[2, 2]` to `[2]` and `[2]`. both arrays have the length of one, so both are good arrays.



**Example 2:**

**Input:** nums = [2, 1, 3], m = 5

**Output:** false

**Explanation:**

The first move has to be either of the following:

  * Split `[2, 1, 3]` to `[2, 1]` and `[3]`. The array `[2, 1]` has neither length of one nor sum of elements greater than or equal to `m`.
  * Split `[2, 1, 3]` to `[2]` and `[1, 3]`. The array `[1, 3]` has neither length of one nor sum of elements greater than or equal to `m`.



So as both moves are invalid (they do not divide the array into two good arrays), we are unable to split `nums` into `n` arrays of size 1.

**Example 3:**

**Input:** nums = [2, 3, 3, 2, 3], m = 6

**Output:** true

**Explanation:**

  * Split `[2, 3, 3, 2, 3]` to `[2]` and `[3, 3, 2, 3]`.
  * Split `[3, 3, 2, 3]` to `[3, 3, 2]` and `[3]`.
  * Split `[3, 3, 2]` to `[3, 3]` and `[2]`.
  * Split `[3, 3]` to `[3]` and `[3]`.



**Constraints:**

  * `1 <= n == nums.length <= 100`
  * `1 <= nums[i] <= 100`
  * `1 <= m <= 200`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2811_CheckIfItIsPossibleToSplitArray.java`](./Solution2811_CheckIfItIsPossibleToSplitArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Up vote if you like the solution**

**Approach**

- This case is only possible if there are two consecutive number whose sum is greater than or equal to m. Because if we have this case then we can simply remove all previous and post numbers one by one. But if this is not present then there is no way we can devide all the elements as at some point we arrive at point where we have three numbers left and non of the two consicutive sum greater than or equal to m.

Note : corner case  - if we have less than or equal  2 elements then it is always possible to divide it into two as each have a length of 1.

**C++**

**Java**

---

<b>Here is an article of my last interview experience - A Journey to FAANG Company, I recomand you to go through this to know which all resources I have used & how I cracked interview at Amazon:
https://leetcode.com/discuss/interview-experience/3171859/Journey-to-a-FAANG-Company-Amazon-or-SDE2-(L5)-or-Bangalore-or-Oct-2022-Accepted

---

_Explanation source: [original post](https://leetcode.com/problems/check-if-it-is-possible-to-split-array/solutions/3869991/)_

```java
import java.util.*;

public class Solution2811_CheckIfItIsPossibleToSplitArray {
    public boolean canSplitArray(List<Integer> nums, int m) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2811_CheckIfItIsPossibleToSplitArrayTest.java`](../../../../../../test/java/leetcode/dp/lc_2811_check_if_it_is_possible_to_split_array/java/Solution2811_CheckIfItIsPossibleToSplitArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
