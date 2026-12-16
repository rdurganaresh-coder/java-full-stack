<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2407 — Longest Increasing Subsequence II

### *Trees & Tries · Array, Divide and Conquer, Dynamic Programming, Binary Indexed Tree, Segment Tree, Queue, Monotonic Queue*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2407** | 🔴 Hard | Array, Divide and Conquer, Dynamic Programming, Binary Indexed Tree, Segment Tree, Queue, Monotonic Queue | [`Solution2407_LongestIncreasingSubsequenceIi.java`](./Solution2407_LongestIncreasingSubsequenceIi.java) | [Open Problem](https://leetcode.com/problems/longest-increasing-subsequence-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and an integer `k`.

Find the longest subsequence of `nums` that meets the following requirements:

  * The subsequence is **strictly increasing** and
  * The difference between adjacent elements in the subsequence is **at most** `k`.



Return _the length of the**longest** **subsequence** that meets the requirements._

A **subsequence** is an array that can be derived from another array by deleting some or no elements without changing the order of the remaining elements.

**Example 1:**
    
    
    **Input:** nums = [4,2,1,4,3,4,5,8,15], k = 3
    **Output:** 5
    **Explanation:**
    The longest subsequence that meets the requirements is [1,3,4,5,8].
    The subsequence has a length of 5, so we return 5.
    Note that the subsequence [1,3,4,5,8,15] does not meet the requirements because 15 - 8 = 7 is larger than 3.
    

**Example 2:**
    
    
    **Input:** nums = [7,4,5,1,8,12,4,7], k = 5
    **Output:** 4
    **Explanation:**
    The longest subsequence that meets the requirements is [4,5,8,12].
    The subsequence has a length of 4, so we return 4.
    

**Example 3:**
    
    
    **Input:** nums = [1,5], k = 1
    **Output:** 1
    **Explanation:**
    The longest subsequence that meets the requirements is [1].
    The subsequence has a length of 1, so we return 1.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i], k <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2407_LongestIncreasingSubsequenceIi.java`](./Solution2407_LongestIncreasingSubsequenceIi.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

1. Think of the brute-force solution for this problem: for each element `nums[i]`, you compare it with all previous elements `nums[j]`. If `nums[i]` is greater than `nums[j]` and the difference between them is less than or equal to k, you can extend the subsequence. To keep track of the length of subsequences, you store the results in a temp array. Initially, each element has a subsequence length of 1 (itself). As you check each pair of elements, you update the length of the subsequence by adding 1 to the value in `temp[j]` and storing it in `temp[i]`. This way, for the next element, you already know the length of the longest subsequence ending at each point, and you can build on that result. Finally, you keep track of the maximum subsequence length found so far.

_Explanation source: [original post](https://leetcode.com/problems/longest-increasing-subsequence-ii/solutions/5949034/)_

```java
import java.util.*;

public class Solution2407_LongestIncreasingSubsequenceIi {
    public int lengthOfLIS(int[] nums, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2407_LongestIncreasingSubsequenceIiTest.java`](../../../../../../test/java/leetcode/trees/lc_2407_longest_increasing_subsequence_ii/java/Solution2407_LongestIncreasingSubsequenceIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
