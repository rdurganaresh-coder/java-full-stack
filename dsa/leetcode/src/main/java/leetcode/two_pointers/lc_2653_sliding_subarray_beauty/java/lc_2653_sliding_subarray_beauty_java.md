<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2653 — Sliding Subarray Beauty

### *Sliding Window & Two Pointers · Array, Hash Table, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2653** | 🟡 Medium | Array, Hash Table, Sliding Window | [`Solution2653_SlidingSubarrayBeauty.java`](./Solution2653_SlidingSubarrayBeauty.java) | [Open Problem](https://leetcode.com/problems/sliding-subarray-beauty/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` containing `n` integers, find the **beauty** of each subarray of size `k`.

The **beauty** of a subarray is the `x^th`**smallest integer** in the subarray if it is **negative** , or `0` if there are fewer than `x` negative integers.

Return _an integer array containing_`n - k + 1` _integers, which denote the_**beauty** _of the subarrays**in order** from the first index in the array._

  * A subarray is a contiguous **non-empty** sequence of elements within an array.




**Example 1:**
    
    
    **Input:** nums = [1,-1,-3,-2,3], k = 3, x = 2
    **Output:** [-1,-2,-2]
    **Explanation:** There are 3 subarrays with size k = 3. 
    The first subarray is [1, -1, -3] and the 2^nd smallest negative integer is -1. 
    The second subarray is [-1, -3, -2] and the 2^nd smallest negative integer is -2. 
    The third subarray is [-3, -2, 3] and the 2^nd smallest negative integer is -2.

**Example 2:**
    
    
    **Input:** nums = [-1,-2,-3,-4,-5], k = 2, x = 2
    **Output:** [-1,-2,-3,-4]
    **Explanation:** There are 4 subarrays with size k = 2.
    For [-1, -2], the 2^nd smallest negative integer is -1.
    For [-2, -3], the 2^nd smallest negative integer is -2.
    For [-3, -4], the 2^nd smallest negative integer is -3.
    For [-4, -5], the 2^nd smallest negative integer is -4. 

**Example 3:**
    
    
    **Input:** nums = [-3,1,2,-3,0,-3], k = 2, x = 1
    **Output:** [-3,0,-3,-3,-3]
    **Explanation:** There are 5 subarrays with size k = 2**.**
    For [-3, 1], the 1^st smallest negative integer is -3.
    For [1, 2], there is no negative integer so the beauty is 0.
    For [2, -3], the 1^st smallest negative integer is -3.
    For [-3, 0], the 1^st smallest negative integer is -3.
    For [0, -3], the 1^st smallest negative integer is -3.

**Constraints:**

  * `n == nums.length `
  * `1 <= n <= 10^5`
  * `1 <= k <= n`
  * `1 <= x <= k `
  * `-50 <= nums[i] <= 50 `

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2653_SlidingSubarrayBeauty.java`](./Solution2653_SlidingSubarrayBeauty.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Since the range of numbers is small `-50 <= nums[i] <= 50`  we can use this to our advantage. Store counts of numbers smaller than 0 in a counter array and use that to find the `xth` smallest number.

**Approach**

Iterate over the counter array and sum the counts of each number. When the sum of counts is greater than or equal to `x` we have found out `xth` smallest number. If sum of counts is never greater than or equal to `x` there aren\'t enough negative numbers.
Line by line explanation:
1. `if nums[i] < 0: counter[nums[i] + 50] += 1` For negative numbers increment counter, -50 is mapped to 0, -1 is mapped to 49.
2. `if i - k >= 0 and nums[i - k] < 0: counter[nums[i - k] + 50] -= 1` Since we only have to consider a window of size k, we need to remove elements on the front of the sliding window. The front will be at  index `i - k`. Now since we only added negative numbers to the counter we\'ll remove only if `nums[i - k]` is negative.
3. `if i - k + 1 < 0: continue` This checks if the sliding window has atleast k elements
4. The rest of the code iterates over the `counter` array to find the `xth` smallest number.

**Complexity**

- Time complexity: `O(n * 50)`

- Space complexity: `O(n - k + 1 + 50)`

**Bonus**

Use `SortedList` in Python:

Time Complexity: `O(nlogk)`

_Explanation source: [original post](https://leetcode.com/problems/sliding-subarray-beauty/solutions/3445659/)_

```java
import java.util.*;

public class Solution2653_SlidingSubarrayBeauty {
    public int[] getSubarrayBeauty(int[] nums, int k, int x) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2653_SlidingSubarrayBeautyTest.java`](../../../../../../test/java/leetcode/two_pointers/lc_2653_sliding_subarray_beauty/java/Solution2653_SlidingSubarrayBeautyTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
