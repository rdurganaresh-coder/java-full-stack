<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2919 — Minimum Increment Operations to Make Array Beautiful

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2919** | 🟡 Medium | Array, Dynamic Programming | [`Solution2919_MinimumIncrementOperationsToMakeArrayBeautiful.java`](./Solution2919_MinimumIncrementOperationsToMakeArrayBeautiful.java) | [Open Problem](https://leetcode.com/problems/minimum-increment-operations-to-make-array-beautiful/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` having length `n`, and an integer `k`.

You can perform the following **increment** operation **any** number of times (**including zero**):

  * Choose an index `i` in the range `[0, n - 1]`, and increase `nums[i]` by 1.



An array is considered **beautiful** if, for **every** **subarray** with a size of 3 or **more** , its **maximum** element is **greater than or equal** to `k`.

Return an integer denoting the **minimum** number of increment operations needed to make `nums` **beautiful**.

A subarray is a contiguous **non-empty** sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [2,3,0,0,2], k = 4
    **Output:** 3
    **Explanation:** We can perform the following increment operations to make nums beautiful:
    Choose index i = 1 and increase nums[1] by 1 -> [2,4,0,0,2].
    Choose index i = 4 and increase nums[4] by 1 -> [2,4,0,0,3].
    Choose index i = 4 and increase nums[4] by 1 -> [2,4,0,0,4].
    The subarrays with a size of 3 or more are: [2,4,0], [4,0,0], [0,0,4], [2,4,0,0], [4,0,0,4], [2,4,0,0,4].
    In all the subarrays, the maximum element is equal to k = 4, so nums is now beautiful.
    It can be shown that nums cannot be made beautiful with fewer than 3 increment operations.
    Hence, the answer is 3.
    

**Example 2:**
    
    
    **Input:** nums = [0,1,3,3], k = 5
    **Output:** 2
    **Explanation:** We can perform the following increment operations to make nums beautiful:
    Choose index i = 2 and increase nums[2] by 1 -> [0,1,4,3].
    Choose index i = 2 and increase nums[2] by 1 -> [0,1,5,3].
    The subarrays with a size of 3 or more are: [0,1,5], [1,5,3], [0,1,5,3].
    In all the subarrays, the maximum element is equal to k = 5, so nums is now beautiful.
    It can be shown that nums cannot be made beautiful with fewer than 2 increment operations.
    Hence, the answer is 2.
    

**Example 3:**
    
    
    **Input:** nums = [1,1,2], k = 1
    **Output:** 0
    **Explanation:** The only subarray with a size of 3 or more in this example is [1,1,2].
    The maximum element, 2, is already greater than k = 1, so we don't need any increment operation.
    Hence, the answer is 0.
    

**Constraints:**

  * `3 <= n == nums.length <= 10^5`
  * `0 <= nums[i] <= 10^9`
  * `0 <= k <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2919_MinimumIncrementOperationsToMakeArrayBeautiful.java`](./Solution2919_MinimumIncrementOperationsToMakeArrayBeautiful.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

`dp1` means to increment `A[i - 3]`
`dp2` means to increment `A[i - 2]`
`dp3` means to increment `A[i - 1]`

If increment current `A[i]`,
we need cost `max(k - A[i], 0)`,
`dp3 = min(dp1, dp2, dp3) + max(k - a, 0)`
<br>

**Complexity**

Time `O(n)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

<br>

**More DP problems**

Here is small DP problem list.
Good luck and have fun.
- 2920. [Maximum Points After Collecting Coins From All Nodes](https://leetcode.com/problems/maximum-points-after-collecting-coins-from-all-nodes/discuss/4220643/JavaC%2B%2BPython-DP)
- 2919. [Minimum Increment Operations to Make Array Beautiful](https://leetcode.com/problems/minimum-increment-operations-to-make-array-beautiful/discuss/4220717/JavaC%2B%2BPython-Easy-and-Concise-DP-O(1)-Space)
- 2896. [Apply Operations to Make Two Strings Equal](https://leetcode.com/problems/apply-operations-to-make-two-strings-equal/discuss/4144041/JavaC%2B%2BPython-DP-One-Pass-O(1)-Space)
- 2830. [Maximize the Profit as the Salesman](https://leetcode.com/problems/maximize-the-profit-as-the-salesman/discuss/3934188/JavaC%2B%2BPython-DP)
- 2008. [Maximum Earnings From Taxi](https://leetcode.com/problems/maximum-earnings-from-taxi/discuss/1470941/JavaC%2B%2BPython-DP-solution)
- 1751. [Maximum Number of Events That Can Be Attended II](https://leetcode.com/problems/maximum-number-of-events-that-can-be-attended-ii/discuss/1052581/Python-DP)
- 1235. [Maximum Profit in Job Scheduling](https://leetcode.com/problems/maximum-profit-in-job-scheduling/discuss/409009/Python-DP-Solution)
<br>

_Explanation source: [original post](https://leetcode.com/problems/minimum-increment-operations-to-make-array-beautiful/solutions/4220717/)_

```java
import java.util.*;

public class Solution2919_MinimumIncrementOperationsToMakeArrayBeautiful {
    public long minIncrementOperations(int[] nums, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2919_MinimumIncrementOperationsToMakeArrayBeautifulTest.java`](../../../../../../test/java/leetcode/dp/lc_2919_minimum_increment_operations_to_make_array_beautiful/java/Solution2919_MinimumIncrementOperationsToMakeArrayBeautifulTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
