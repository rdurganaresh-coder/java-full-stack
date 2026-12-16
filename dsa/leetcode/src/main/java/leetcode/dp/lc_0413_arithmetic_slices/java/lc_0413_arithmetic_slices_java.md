<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #413 — Arithmetic Slices

### *Dynamic Programming · Array, Dynamic Programming, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#413** | 🟡 Medium | Array, Dynamic Programming, Sliding Window | [`Solution0413_ArithmeticSlices.java`](./Solution0413_ArithmeticSlices.java) | [Open Problem](https://leetcode.com/problems/arithmetic-slices/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

An integer array is called arithmetic if it consists of **at least three elements** and if the difference between any two consecutive elements is the same.

  * For example, `[1,3,5,7,9]`, `[7,7,7,7]`, and `[3,-1,-5,-9]` are arithmetic sequences.



Given an integer array `nums`, return _the number of arithmetic**subarrays** of_ `nums`.

A **subarray** is a contiguous subsequence of the array.

**Example 1:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** 3
    **Explanation:** We have 3 arithmetic slices in nums: [1, 2, 3], [2, 3, 4] and [1,2,3,4] itself.
    

**Example 2:**
    
    
    **Input:** nums = [1]
    **Output:** 0
    

**Constraints:**

  * `1 <= nums.length <= 5000`
  * `-1000 <= nums[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Java | 3 liner | Explained — [`Solution0413_ArithmeticSlices.java`](./Solution0413_ArithmeticSlices.java)

#### 📝 Explanation

**Idea:**
* An Arithmetic Slice (AS) is at least 3 ints long, s.t. for a1, a2, a3, they're in arithmetic progression (AP), i.e. `a3 - a2 = a2 - a1`
* If there's an AS forming at any index, then it'll be 1 longer than the AS forming at the previous index. Why?
	* Let a[i], ..., a[j] form an AS of size k, and
	* a[j + 1] - a[j] = a[j] - a[j - 1], then a[j + 1] becomes a part of the previous AS, i.e. it extends the AS by 1
* Total AS = sum of all count of AS ending at each index
* Example: `nums: [1, 2, 3, 8, 9, 10]`

>**T/S:** O(n)/O(1), where n = size(nums)

**Note:**

is just a 1 liner for

_Explanation source: [original post](https://leetcode.com/problems/arithmetic-slices/solutions/1814356/)_

```java
import java.util.*;

public class Solution0413_ArithmeticSlices {
    public int numberOfArithmeticSlices(int[] nums) {
    	var prev = 0;
        var slices = 0;
    	
    	for (var i = 2; i < nums.length; i++)
    		slices += (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) 
    				? ++prev 
    				: (prev = 0);
    	
    	return slices;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0413_ArithmeticSlicesTest.java`](../../../../../../test/java/leetcode/dp/lc_0413_arithmetic_slices/java/Solution0413_ArithmeticSlicesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
