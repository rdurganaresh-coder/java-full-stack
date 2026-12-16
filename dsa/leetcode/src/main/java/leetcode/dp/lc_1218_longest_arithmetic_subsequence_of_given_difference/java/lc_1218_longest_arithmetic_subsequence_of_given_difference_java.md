<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1218 — Longest Arithmetic Subsequence of Given Difference

### *Dynamic Programming · Array, Hash Table, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1218** | 🟡 Medium | Array, Hash Table, Dynamic Programming | [`Solution1218_LongestArithmeticSubsequenceOfGivenDifference.java`](./Solution1218_LongestArithmeticSubsequenceOfGivenDifference.java) | [Open Problem](https://leetcode.com/problems/longest-arithmetic-subsequence-of-given-difference/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `arr` and an integer `difference`, return the length of the longest subsequence in `arr` which is an arithmetic sequence such that the difference between adjacent elements in the subsequence equals `difference`.

A **subsequence** is a sequence that can be derived from `arr` by deleting some or no elements without changing the order of the remaining elements.

**Example 1:**
    
    
    **Input:** arr = [1,2,3,4], difference = 1
    **Output:** 4
    **Explanation:** The longest arithmetic subsequence is [1,2,3,4].

**Example 2:**
    
    
    **Input:** arr = [1,3,5,7], difference = 1
    **Output:** 1
    **Explanation:** The longest arithmetic subsequence is any single element.
    

**Example 3:**
    
    
    **Input:** arr = [1,5,7,8,5,3,4,2,1], difference = -2
    **Output:** 4
    **Explanation:** The longest arithmetic subsequence is [7,5,3,1].
    

**Constraints:**

  * `1 <= arr.length <= 10^5`
  * `-10^4 <= arr[i], difference <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1218_LongestArithmeticSubsequenceOfGivenDifference.java`](./Solution1218_LongestArithmeticSubsequenceOfGivenDifference.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The Intuition is to iterate through the array and uses dynamic programming to find the length of the longest subsequence with a given difference. It maintains a map to store the maximum length of subsequences ending at each number. By leveraging this map and updating the maximum length seen so far, it efficiently computes the desired result.

**Recursion: (TLE)**

Tried converting to Memoization but still TLE
**Tabulation**

**Explanation**

1. Iterate through the array:
2. For each index `i` from 0 to `n-1`, do the following:
3. Retrieve the number at the current index: `num = arr[i]`.
4. Check if there exists a number `num - difference` in the `dp` map. If it does, it means we can extend the subsequence ending at `num - difference` by including the current number `num`. So, we set `dp[num]` to be `dp[num - difference] + 1`, indicating that the length of the subsequence ending at `num` is one greater than the length of the subsequence ending at `num - difference`.
5. If there is no `num - difference` in the `dp` map, it means we have found a new subsequence starting at `num`. So, we set `dp[num]` to 1, indicating the start of a new subsequence.
6 Update the `ans` variable with the maximum length seen so far by comparing `ans` with `dp[num]`.

**Complexity**

**Time Complexity:** $$ O(n) $$
**Space Complexity:** $$ O(n) $$

_Explanation source: [original post](https://leetcode.com/problems/longest-arithmetic-subsequence-of-given-difference/solutions/3761477/)_

```java
import java.util.*;

public class Solution1218_LongestArithmeticSubsequenceOfGivenDifference {
    public int longestSubsequence(int[] arr, int difference) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1218_LongestArithmeticSubsequenceOfGivenDifferenceTest.java`](../../../../../../test/java/leetcode/dp/lc_1218_longest_arithmetic_subsequence_of_given_difference/java/Solution1218_LongestArithmeticSubsequenceOfGivenDifferenceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
