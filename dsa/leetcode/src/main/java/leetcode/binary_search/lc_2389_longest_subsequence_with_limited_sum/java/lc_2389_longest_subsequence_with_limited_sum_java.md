<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2389 — Longest Subsequence With Limited Sum

### *Binary Search · Array, Binary Search, Greedy, Sorting, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2389** | 🟢 Easy | Array, Binary Search, Greedy, Sorting, Prefix Sum | [`Solution2389_LongestSubsequenceWithLimitedSum.java`](./Solution2389_LongestSubsequenceWithLimitedSum.java) | [Open Problem](https://leetcode.com/problems/longest-subsequence-with-limited-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` of length `n`, and an integer array `queries` of length `m`.

Return _an array_`answer` _of length_`m` _where_`answer[i]`_is the**maximum** size of a **subsequence** that you can take from _`nums` _such that the**sum** of its elements is less than or equal to _`queries[i]`.

A **subsequence** is an array that can be derived from another array by deleting some or no elements without changing the order of the remaining elements.

**Example 1:**
    
    
    **Input:** nums = [4,5,2,1], queries = [3,10,21]
    **Output:** [2,3,4]
    **Explanation:** We answer the queries as follows:
    - The subsequence [2,1] has a sum less than or equal to 3. It can be proven that 2 is the maximum size of such a subsequence, so answer[0] = 2.
    - The subsequence [4,5,1] has a sum less than or equal to 10. It can be proven that 3 is the maximum size of such a subsequence, so answer[1] = 3.
    - The subsequence [4,5,2,1] has a sum less than or equal to 21. It can be proven that 4 is the maximum size of such a subsequence, so answer[2] = 4.
    

**Example 2:**
    
    
    **Input:** nums = [2,3,4,5], queries = [1]
    **Output:** [0]
    **Explanation:** The empty subsequence is the only subsequence that has a sum less than or equal to 1, so answer[0] = 0.

**Constraints:**

  * `n == nums.length`
  * `m == queries.length`
  * `1 <= n, m <= 1000`
  * `1 <= nums[i], queries[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2389_LongestSubsequenceWithLimitedSum.java`](./Solution2389_LongestSubsequenceWithLimitedSum.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

1. Sort input `A`, since we care the `sum` and doesn\'t care the order.
2. Calukate the prefix sum of `A`, since we want to know the accumulate sum.
3. Binary seach each query `q` in `query`, and the index is the result.
4. return result `res`.
<br>

**Complexity**

Time `O(mlogn + n)`
Space `O(n)`
`n = A.size(), m = queries.size()`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/longest-subsequence-with-limited-sum/solutions/2493409/)_

```java
import java.util.*;

public class Solution2389_LongestSubsequenceWithLimitedSum {
    public int[] answerQueries(int[] nums, int[] queries) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2389_LongestSubsequenceWithLimitedSumTest.java`](../../../../../../test/java/leetcode/binary_search/lc_2389_longest_subsequence_with_limited_sum/java/Solution2389_LongestSubsequenceWithLimitedSumTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
