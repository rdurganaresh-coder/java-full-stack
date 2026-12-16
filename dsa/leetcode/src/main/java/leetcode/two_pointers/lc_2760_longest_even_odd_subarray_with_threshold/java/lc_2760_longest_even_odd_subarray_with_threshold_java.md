<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2760 — Longest Even Odd Subarray With Threshold

### *Sliding Window & Two Pointers · Array, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2760** | 🟢 Easy | Array, Sliding Window | [`Solution2760_LongestEvenOddSubarrayWithThreshold.java`](./Solution2760_LongestEvenOddSubarrayWithThreshold.java) | [Open Problem](https://leetcode.com/problems/longest-even-odd-subarray-with-threshold/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and an integer `threshold`.

Find the length of the **longest subarray** of `nums` starting at index `l` and ending at index `r` `(0 <= l <= r < nums.length)` that satisfies the following conditions:

  * `nums[l] % 2 == 0`
  * For all indices `i` in the range `[l, r - 1]`, `nums[i] % 2 != nums[i + 1] % 2`
  * For all indices `i` in the range `[l, r]`, `nums[i] <= threshold`



Return _an integer denoting the length of the longest such subarray._

**Note:** A **subarray** is a contiguous non-empty sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [3,2,5,4], threshold = 5
    **Output:** 3
    **Explanation:** In this example, we can select the subarray that starts at l = 1 and ends at r = 3 => [2,5,4]. This subarray satisfies the conditions.
    Hence, the answer is the length of the subarray, 3. We can show that 3 is the maximum possible achievable length.

**Example 2:**
    
    
    **Input:** nums = [1,2], threshold = 2
    **Output:** 1
    **Explanation:** In this example, we can select the subarray that starts at l = 1 and ends at r = 1 => [2]. 
    It satisfies all the conditions and we can show that 1 is the maximum possible achievable length.
    

**Example 3:**
    
    
    **Input:** nums = [2,3,4,5], threshold = 4
    **Output:** 3
    **Explanation:** In this example, we can select the subarray that starts at l = 0 and ends at r = 2 => [2,3,4]. 
    It satisfies all the conditions.
    Hence, the answer is the length of the subarray, 3. We can show that 3 is the maximum possible achievable length.
    

**Constraints:**

  * `1 <= nums.length <= 100 `
  * `1 <= nums[i] <= 100 `
  * `1 <= threshold <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2760_LongestEvenOddSubarrayWithThreshold.java`](./Solution2760_LongestEvenOddSubarrayWithThreshold.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Connect with me on LinkedIn : https://www.linkedin.com/in/aditya-jhunjhunwala-51b586195/**

**Complexity**

**Please Upvote if u found it useful\uD83E\uDD17**

**C++ Code:-**

**JAVA Code :-**

**Python3 Code:-**

_Explanation source: [original post](https://leetcode.com/problems/longest-even-odd-subarray-with-threshold/solutions/3706650/)_

```java
import java.util.*;

public class Solution2760_LongestEvenOddSubarrayWithThreshold {
    public int longestAlternatingSubarray(int[] nums, int threshold) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2760_LongestEvenOddSubarrayWithThresholdTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_2760_longest_even_odd_subarray_with_threshold/java/Solution2760_LongestEvenOddSubarrayWithThresholdTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
