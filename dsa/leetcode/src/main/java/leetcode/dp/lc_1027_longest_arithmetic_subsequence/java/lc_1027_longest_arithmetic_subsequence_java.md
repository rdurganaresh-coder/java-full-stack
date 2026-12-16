<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1027 — Longest Arithmetic Subsequence

### *Dynamic Programming · Array, Hash Table, Binary Search, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1027** | 🟡 Medium | Array, Hash Table, Binary Search, Dynamic Programming | [`Solution1027_LongestArithmeticSubsequence.java`](./Solution1027_LongestArithmeticSubsequence.java) | [Open Problem](https://leetcode.com/problems/longest-arithmetic-subsequence/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `nums` of integers, return _the length of the longest arithmetic subsequence in_ `nums`.

**Note** that:

  * A **subsequence** is an array that can be derived from another array by deleting some or no elements without changing the order of the remaining elements.
  * A sequence `seq` is arithmetic if `seq[i + 1] - seq[i]` are all the same value (for `0 <= i < seq.length - 1`).



**Example 1:**

**Input:** nums = [3, 6, 9, 12]

**Output:** 4

**Explanation:** The whole array is already an arithmetic sequence with a common difference of 3, so the longest arithmetic subsequence is `[3, 6, 9, 12]`, of length 4.

**Example 2:**

**Input:** nums = [9, 4, 7, 2, 10]

**Output:** 3

**Explanation:** The longest arithmetic subsequence is `[4, 7, 10]` (indices `1`, `2`, `4`), with a common difference of 3. There is no arithmetic subsequence of length 4.

**Example 3:**

**Input:** nums = [20, 1, 15, 3, 10, 5, 8]

**Output:** 4

**Explanation:** The longest arithmetic subsequence is `[20, 15, 10, 5]` (indices `0`, `2`, `4`, `5`), with a common difference of -5.

**Constraints:**

  * `2 <= nums.length <= 1500`
  * `0 <= nums[i] <= 500`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1027_LongestArithmeticSubsequence.java`](./Solution1027_LongestArithmeticSubsequence.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The intuition behind this solution is to use dynamic programming to find the length of the longest arithmetic subsequence in the given array. We iterate through each pair of indices (i, j), where i > j, and check if we can extend the arithmetic subsequence ending at index i by including the element at index j. We update the dynamic programming values based on the common difference between the elements at indices i and j. By keeping track of the maximum length encountered, we can find the length of the longest arithmetic subsequence in the array.

**Approach**

- If `n` is less than or equal to 2, we can immediately return `n` as the answer since any two elements form a valid arithmetic subsequence.
- We initialize the variable `longest` to 2, as explained earlier, the minimum length of an arithmetic subsequence is 2.
- We create a 2D vector `dp` of size `n`, where each element is an unordered map. The purpose of `dp` is to store the dynamic programming values for the lengths of the arithmetic subsequences ending at each index with different common differences.
- We iterate through each index `i` in the range `[0, n-1]`. This represents the current ending index of the arithmetic subsequences we are considering.
- For each `i`, we iterate through all previous indices `j` in the range `[0, i-1]`. This allows us to check all the potential elements that can form an arithmetic subsequence with the element at index `i`.
- We calculate the difference between the elements at indices `i` and `j` and store it in the variable `diff`. This difference represents the common difference of the potential arithmetic subsequence.
- Next, we update `dp[i][diff]` based on whether we have seen a previous arithmetic subsequence ending at index `j` with a common difference of `diff`.
  - If `dp[j].count(diff)` returns true, it means we have encountered an arithmetic subsequence ending at index `j` with the common difference `diff`. In this case, we update `dp[i][diff]` to be `dp[j][diff] + 1`, which extends the subsequence and increments its length by 1.
  - If `dp[j].count(diff)` returns false, it means we haven\'t seen an arithmetic subsequence ending at index `j` with the common difference `diff`. In this case, we initialize `dp[i][diff]` to 2 because we have found a new arithmetic subsequence of length 2 (nums[j], nums[i]).
- After updating `dp[i][diff]`, we check if the current length `dp[i][diff]` is greater than the current longest arithmetic subsequence length `longest`. If so, we update `longest` to the new maximum length.
- Once we finish iterating through all pairs of indices, we have computed the lengths of all possible arithmetic subsequences ending at each index. The maximum length among these subsequences is stored in `longest`, so we return it as the result.

_Explanation source: [original post](https://leetcode.com/problems/longest-arithmetic-subsequence/solutions/3671662/)_

```java
import java.util.*;

public class Solution1027_LongestArithmeticSubsequence {
    public int longestArithSeqLength(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1027_LongestArithmeticSubsequenceTest.java`](../../../../../../test/java/leetcode/dp/lc_1027_longest_arithmetic_subsequence/java/Solution1027_LongestArithmeticSubsequenceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
