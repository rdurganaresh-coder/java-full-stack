<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3034 — Number of Subarrays That Match a Pattern I

### *Strings · Array, Rolling Hash, String Matching, Hash Function*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3034** | 🟡 Medium | Array, Rolling Hash, String Matching, Hash Function | [`Solution3034_NumberOfSubarraysThatMatchAPatternI.java`](./Solution3034_NumberOfSubarraysThatMatchAPatternI.java) | [Open Problem](https://leetcode.com/problems/number-of-subarrays-that-match-a-pattern-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` of size `n`, and a **0-indexed** integer array `pattern` of size `m` consisting of integers `-1`, `0`, and `1`.

A subarray `nums[i..j]` of size `m + 1` is said to match the `pattern` if the following conditions hold for each element `pattern[k]`:

  * `nums[i + k + 1] > nums[i + k]` if `pattern[k] == 1`.
  * `nums[i + k + 1] == nums[i + k]` if `pattern[k] == 0`.
  * `nums[i + k + 1] < nums[i + k]` if `pattern[k] == -1`.



Return _the**count** of subarrays in_ `nums` _that match the_ `pattern`.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4,5,6], pattern = [1,1]
    **Output:** 4
    **Explanation:** The pattern [1,1] indicates that we are looking for strictly increasing subarrays of size 3. In the array nums, the subarrays [1,2,3], [2,3,4], [3,4,5], and [4,5,6] match this pattern.
    Hence, there are 4 subarrays in nums that match the pattern.
    

**Example 2:**
    
    
    **Input:** nums = [1,4,4,1,3,5,5,3], pattern = [1,0,-1]
    **Output:** 2
    **Explanation:** Here, the pattern [1,0,-1] indicates that we are looking for a sequence where the first number is smaller than the second, the second is equal to the third, and the third is greater than the fourth. In the array nums, the subarrays [1,4,4,1], and [3,5,5,3] match this pattern.
    Hence, there are 2 subarrays in nums that match the pattern.
    

**Constraints:**

  * `2 <= n == nums.length <= 100`
  * `1 <= nums[i] <= 10^9`
  * `1 <= m == pattern.length < n`
  * `-1 <= pattern[i] <= 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3034_NumberOfSubarraysThatMatchAPatternI.java`](./Solution3034_NumberOfSubarraysThatMatchAPatternI.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---
**PLEASE UPVOTE IF YOU LIKE IT \u2705**

---

---
**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

The goal of the code is to count the number of subarrays in the given array nums that match a given pattern. The pattern is represented by an array of integers, where each element can be -1, 0, or 1. The pattern is matched by comparing consecutive elements in subarrays according to the rules defined for each pattern value.

---
**Approach**

<!-- Describe your approach to solving the problem. -->

The code uses two nested loops to iterate through all possible subarrays of nums.
For each subarray, it checks if the size of the subarray is equal to m + 1, where m is the size of the pattern.
If the size is correct, it iterates through the elements of the pattern and compares them with the corresponding elements in the subarray.
The comparisons are based on the values in the pattern:
If the pattern value is 1, it checks if the next element in the subarray is greater than the current element.
If the pattern value is 0, it checks if the next element in the subarray is equal to the current element.
If the pattern value is -1, it checks if the next element in the subarray is less than the current element.
If all comparisons hold true for the entire pattern, the subarray is considered a match, and the count is incremented.
The final count is returned as the result.

---

**Complexity**

- Time complexity: O(M*(N^2))
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

---

_Explanation source: [original post](https://leetcode.com/problems/number-of-subarrays-that-match-a-pattern-i/solutions/4709010/)_

```java
import java.util.*;

public class Solution3034_NumberOfSubarraysThatMatchAPatternI {
    public int countMatchingSubarrays(int[] nums, int[] pattern) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3034_NumberOfSubarraysThatMatchAPatternITest.java`](../../../../../../test/java/leetcode/strings/lc_3034_number_of_subarrays_that_match_a_pattern_i/java/Solution3034_NumberOfSubarraysThatMatchAPatternITest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
