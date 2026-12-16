<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2765 — Longest Alternating Subarray

### *Arrays, Hashing & Greedy · Array, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2765** | 🟢 Easy | Array, Enumeration | [`Solution2765_LongestAlternatingSubarray.java`](./Solution2765_LongestAlternatingSubarray.java) | [Open Problem](https://leetcode.com/problems/longest-alternating-subarray/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. A subarray `s` of length `m` is called **alternating** if:

  * `m` is greater than `1`.
  * `s_1 = s_0 + 1`.
  * The **0-indexed** subarray `s` looks like `[s_0, s_1, s_0, s_1,...,s_(m-1) % 2]`. In other words, `s_1 - s_0 = 1`, `s_2 - s_1 = -1`, `s_3 - s_2 = 1`, `s_4 - s_3 = -1`, and so on up to `s[m - 1] - s[m - 2] = (-1)^m`.



Return _the maximum length of all**alternating** subarrays present in _`nums` _or_`-1` _if no such subarray exists_ _._

A subarray is a contiguous **non-empty** sequence of elements within an array.

**Example 1:**

**Input:** nums = [2,3,4,3,4]

**Output:** 4

**Explanation:**

The alternating subarrays are `[2, 3]`, `[3,4]`, `[3,4,3]`, and `[3,4,3,4]`. The longest of these is `[3,4,3,4]`, which is of length 4.

**Example 2:**

**Input:** nums = [4,5,6]

**Output:** 2

**Explanation:**

`[4,5]` and `[5,6]` are the only two alternating subarrays. They are both of length 2.

**Constraints:**

  * `2 <= nums.length <= 100`
  * `1 <= nums[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2765_LongestAlternatingSubarray.java`](./Solution2765_LongestAlternatingSubarray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Solution 0: Brute Force Check**

Sum up the equations
`s1 - s0 = 1`
`s2 - s1 = -1,`
`s3 - s2 = 1`
we can have
`si - s0 = i % 2`

So for each `A[i]`,
find the longest alternating subarray where `A[j] == A[i] + (j - i) % 2`

The length of alternating subarray is `j - i + 1`

Time `O(n^2)`
Space `O(1)`

**Java**

**C++**

<br>

**Solution 1, Two Pointers**

In solution above,
`A[i], A[i + 1], ... , A[j - 1]` is alternating subarray
we check subarray startting at `A[i + 1]` after `A[i]`.

Noticed that two alternating arrays won\'t overlap with more than 2 element:
For example in `[1,2,1,2,3,2,3]`,
`[1,2,1,2]` and `[2,3,2,3]` overlap 2 elements.

So we don\'t need to check subarray starting at `A[i + 1], A[i + 2]... A[j - 2]`
we can start to check subarray from the last element in the alternating subarray.

For example,
`1,2,1,2,1,2,3`
we can directly check the last `2` in the array.
So we can solve this problem with 2 pointers.

Time `O(n)`
Space `O(1)`

**Java**

**C++**

<br>

**Solution 3, DP-like Solution**

If `A[i] == A[i - 2]` and `dp[i - 1] > 0`
extends the alternatice subarray
then `dp[i] = dp[i - 1] + 1`

else if `A[i] == A[i - 1] + 1`,
starts the alternatice subarray
`dp[i] = 2`

else
not in the alternatice subarray
`dp[i] = -1`

Time `O(n)`
Space `O(1)`

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/longest-alternating-subarray/solutions/3737191/)_

```java
import java.util.*;

public class Solution2765_LongestAlternatingSubarray {
    public int alternatingSubarray(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2765_LongestAlternatingSubarrayTest.java`](../../../../../../test/java/leetcode/arrays/lc_2765_longest_alternating_subarray/java/Solution2765_LongestAlternatingSubarrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
