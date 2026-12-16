<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3176 — Find the Maximum Length of a Good Subsequence I

### *Dynamic Programming · Array, Hash Table, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3176** | 🟡 Medium | Array, Hash Table, Dynamic Programming | [`Solution3176_FindTheMaximumLengthOfAGoodSubsequenceI.java`](./Solution3176_FindTheMaximumLengthOfAGoodSubsequenceI.java) | [Open Problem](https://leetcode.com/problems/find-the-maximum-length-of-a-good-subsequence-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and a **non-negative** integer `k`. A sequence of integers `seq` is called **good** if there are **at most** `k` indices `i` in the range `[0, seq.length - 2]` such that `seq[i] != seq[i + 1]`.

Return the **maximum** possible length of a **good** subsequence of `nums`.

**Example 1:**

**Input:** nums = [1,2,1,1,3], k = 2

**Output:** 4

**Explanation:**

The maximum length subsequence is `[_1_ ,_2_ ,_1_ ,_1_ ,3]`.

**Example 2:**

**Input:** nums = [1,2,3,4,5,1], k = 0

**Output:** 2

**Explanation:**

The maximum length subsequence is `[_1_ ,2,3,4,5,_1_]`.

**Constraints:**

  * `1 <= nums.length <= 500`
  * `1 <= nums[i] <= 10^9`
  * `0 <= k <= min(nums.length, 25)`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3176_FindTheMaximumLengthOfAGoodSubsequenceI.java`](./Solution3176_FindTheMaximumLengthOfAGoodSubsequenceI.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

`res[i]` is the longest good subsequence with at most `i` different neighbours.
`dp[i][a]` means the longest good subsequence with at most `i` different neighbours,
and ending with `a`.

For each `a` in `A`,
we update the
`dp[i][a] = max(dp[i][a] + 1, res[i - 1] + 1)`.

Finally return `res[k]`
<br>

**Complexity**

Time `O(nk)`
Space `O(nk)`
<br>

**Java**

**C++**

**Python**

<br>

**More DP problems**

Here is small DP problem list.
Good luck and have fun.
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

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-length-of-a-good-subsequence-i/solutions/5280180/)_

```java
import java.util.*;

public class Solution3176_FindTheMaximumLengthOfAGoodSubsequenceI {
    public int maximumLength(int[] nums, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3176_FindTheMaximumLengthOfAGoodSubsequenceITest.java`](../../../../../../test/java/leetcode/dp/lc_3176_find_the_maximum_length_of_a_good_subsequence_i/java/Solution3176_FindTheMaximumLengthOfAGoodSubsequenceITest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
