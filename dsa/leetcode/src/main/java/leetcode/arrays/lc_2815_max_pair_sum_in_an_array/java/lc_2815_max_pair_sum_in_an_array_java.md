<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2815 — Max Pair Sum in an Array

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2815** | 🟢 Easy | Array, Hash Table | [`Solution2815_MaxPairSumInAnArray.java`](./Solution2815_MaxPairSumInAnArray.java) | [Open Problem](https://leetcode.com/problems/max-pair-sum-in-an-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`. You have to find the **maximum** sum of a pair of numbers from `nums` such that the **largest digit** in both numbers is equal.

For example, 2373 is made up of three distinct digits: 2, 3, and 7, where 7 is the largest among them.

Return the **maximum** sum or -1 if no such pair exists.

**Example 1:**

**Input:** nums = [112,131,411]

**Output:** -1

**Explanation:**

Each numbers largest digit in order is [2,3,4].

**Example 2:**

**Input:** nums = [2536,1613,3366,162]

**Output:** 5902

**Explanation:**

All the numbers have 6 as their largest digit, so the answer is 2536 + 3366 = 5902.

**Example 3:**

**Input:** nums = [51,71,17,24,42]

**Output:** 88

**Explanation:**

Each number's largest digit in order is [5,7,7,4,4].

So we have only two possible pairs, 71 + 17 = 88 and 24 + 42 = 66.

**Constraints:**

  * `2 <= nums.length <= 100`
  * `1 <= nums[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2815_MaxPairSumInAnArray.java`](./Solution2815_MaxPairSumInAnArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**C++**

**Java**

---

<b>Here is an article of my last interview experience - A Journey to FAANG Company, I recomand you to go through this to know which all resources I have used & how I cracked interview at Amazon:
https://leetcode.com/discuss/interview-experience/3171859/Journey-to-a-FAANG-Company-Amazon-or-SDE2-(L5)-or-Bangalore-or-Oct-2022-Accepted

---

_Explanation source: [original post](https://leetcode.com/problems/max-pair-sum-in-an-array/solutions/3901813/)_

```java
import java.util.*;

public class Solution2815_MaxPairSumInAnArray {
    public int maxSum(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2815_MaxPairSumInAnArrayTest.java`](../../../../../../test/java/leetcode/arrays/lc_2815_max_pair_sum_in_an_array/java/Solution2815_MaxPairSumInAnArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
