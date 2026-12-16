<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3316 — Find Maximum Removals From Source String

### *Dynamic Programming · Array, Hash Table, Two Pointers, String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3316** | 🟡 Medium | Array, Hash Table, Two Pointers, String, Dynamic Programming | [`Solution3316_FindMaximumRemovalsFromSourceString.java`](./Solution3316_FindMaximumRemovalsFromSourceString.java) | [Open Problem](https://leetcode.com/problems/find-maximum-removals-from-source-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `source` of size `n`, a string `pattern` that is a subsequence of `source`, and a **sorted** integer array `targetIndices` that contains **distinct** numbers in the range `[0, n - 1]`.

We define an **operation** as removing a character at an index `idx` from `source` such that:

  * `idx` is an element of `targetIndices`.
  * `pattern` remains a subsequence of `source` after removing the character.



Performing an operation **does not** change the indices of the other characters in `source`. For example, if you remove `'c'` from `"acb"`, the character at index 2 would still be `'b'`.

Return the **maximum** number of _operations_ that can be performed.

**Example 1:**

**Input:** source = "abbaa", pattern = "aba", targetIndices = [0,1,2]

**Output:** 1

**Explanation:**

We can't remove `source[0]` but we can do either of these two operations:

  * Remove `source[1]`, so that `source` becomes `"a_baa"`.
  * Remove `source[2]`, so that `source` becomes `"ab_aa"`.



**Example 2:**

**Input:** source = "bcda", pattern = "d", targetIndices = [0,3]

**Output:** 2

**Explanation:**

We can remove `source[0]` and `source[3]` in two operations.

**Example 3:**

**Input:** source = "dda", pattern = "dda", targetIndices = [0,1,2]

**Output:** 0

**Explanation:**

We can't remove any character from `source`.

**Example 4:**

**Input:** source = "yeyeykyded", pattern = "yeyyd", targetIndices = [0,2,3,4]

**Output:** 2

**Explanation:**

We can remove `source[2]` and `source[3]` in two operations.

**Constraints:**

  * `1 <= n == source.length <= 3 * 10^3`
  * `1 <= pattern.length <= n`
  * `1 <= targetIndices.length <= n`
  * `targetIndices` is sorted in ascending order.
  * The input is generated such that `targetIndices` contains distinct elements in the range `[0, n - 1]`.
  * `source` and `pattern` consist only of lowercase English letters.
  * The input is generated such that `pattern` appears as a subsequence in `source`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3316_FindMaximumRemovalsFromSourceString.java`](./Solution3316_FindMaximumRemovalsFromSourceString.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

`dp[i][j]` means the result from `A[i]` and `B[j]`.
(result for A[i:] and B[j:])

We can remove/skip `A[i]`,
`dp[i][j] = dp[i + 1][j] + (i in target)`,
If `A[i] == B[j]`
`dp[i][j] = max(dp[i][j], dp[i + 1][j + 1])`

return `dp[0][0]` for result.
<br>

**Complexity**

Time `O(nm)`
Space `O(n)`
<br>

**Java**

**C++**

**Python**

<br>

**More DP problems**

Here is small DP problem list.
Good luck and have fun.
- 3202. [Find the Maximum Length of Valid Subsequence II](https://leetcode.com/problems/find-the-maximum-length-of-valid-subsequence-ii/discuss/5389350/JavaC%2B%2BPython-1d-DP)
- 3193. [Count the Number of Inversions](https://leetcode.com/problems/count-the-number-of-inversions/discuss/5353127/Python-DP)
- 3177. [Find the Maximum Length of a Good Subsequence II](https://leetcode.com/problems/find-the-maximum-length-of-a-good-subsequence-ii/discuss/5280172/JavaC%2B%2BPython-DP-Solution)
- 3148. [Maximum Difference Score in a Grid](https://leetcode.com/problems/maximum-difference-score-in-a-grid/discuss/5145704/JavaC%2B%2BPython-Minimum-on-Top-Left)
- 3147. [Taking Maximum Energy From the Mystic Dungeon](https://leetcode.com/problems/taking-maximum-energy-from-the-mystic-dungeon/discuss/5145723/JavaC%2B%2BPython-DP)
- 2920. [Maximum Points After Collecting Coins From All Nodes](https://leetcode.com/problems/maximum-points-after-collecting-coins-from-all-nodes/discuss/4220643/JavaC%2B%2BPython-DP)
- 2919. [Minimum Increment Operations to Make Array Beautiful](https://leetcode.com/problems/minimum-increment-operations-to-make-array-beautiful/discuss/4220717/JavaC%2B%2BPython-Easy-and-Concise-DP-O(1)-Space)
- 2896. [Apply Operations to Make Two Strings Equal](https://leetcode.com/problems/apply-operations-to-make-two-strings-equal/discuss/4144041/JavaC%2B%2BPython-DP-One-Pass-O(1)-Space)
- 2830. [Maximize the Profit as the Salesman](https://leetcode.com/problems/maximize-the-profit-as-the-salesman/discuss/3934188/JavaC%2B%2BPython-DP)
- 2008. [Maximum Earnings From Taxi](https://leetcode.com/problems/maximum-earnings-from-taxi/discuss/1470941/JavaC%2B%2BPython-DP-solution)
- 1751. [Maximum Number of Events That Can Be Attended II](https://leetcode.com/problems/maximum-number-of-events-that-can-be-attended-ii/discuss/1052581/Python-DP)
- 1235. [Maximum Profit in Job Scheduling](https://leetcode.com/problems/maximum-profit-in-job-scheduling/discuss/409009/Python-DP-Solution)
<br>

_Explanation source: [original post](https://leetcode.com/problems/find-maximum-removals-from-source-string/solutions/5904277/)_

```java
import java.util.*;

public class Solution3316_FindMaximumRemovalsFromSourceString {
    public int maxRemovals(String source, String pattern, int[] targetIndices) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3316_FindMaximumRemovalsFromSourceStringTest.java`](../../../../../../test/java/leetcode/dp/lc_3316_find_maximum_removals_from_source_string/java/Solution3316_FindMaximumRemovalsFromSourceStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
