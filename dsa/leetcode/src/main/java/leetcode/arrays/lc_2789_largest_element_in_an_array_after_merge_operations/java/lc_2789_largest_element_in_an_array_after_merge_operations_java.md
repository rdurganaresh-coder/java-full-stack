<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2789 — Largest Element in an Array after Merge Operations

### *Arrays, Hashing & Greedy · Array, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2789** | 🟡 Medium | Array, Greedy | [`Solution2789_LargestElementInAnArrayAfterMergeOperations.java`](./Solution2789_LargestElementInAnArrayAfterMergeOperations.java) | [Open Problem](https://leetcode.com/problems/largest-element-in-an-array-after-merge-operations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `nums` consisting of positive integers.

You can do the following operation on the array **any** number of times:

  * Choose an index `i` such that `0 <= i < nums.length - 1` and `nums[i] <= nums[i + 1]`. Replace the element `nums[i + 1]` with `nums[i] + nums[i + 1]` and delete the element `nums[i]` from the array.



Return _the value of the**largest** element that you can possibly obtain in the final array._

**Example 1:**
    
    
    **Input:** nums = [2,3,7,9,3]
    **Output:** 21
    **Explanation:** We can apply the following operations on the array:
    - Choose i = 0. The resulting array will be nums = [_5_ ,7,9,3].
    - Choose i = 1. The resulting array will be nums = [5,_16_ ,3].
    - Choose i = 0. The resulting array will be nums = [_21_ ,3].
    The largest element in the final array is 21. It can be shown that we cannot obtain a larger element.
    

**Example 2:**
    
    
    **Input:** nums = [5,3,3]
    **Output:** 11
    **Explanation:** We can do the following operations on the array:
    - Choose i = 1. The resulting array will be nums = [5,_6_].
    - Choose i = 0. The resulting array will be nums = [_11_].
    There is only one element in the final array, which is 11.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2789_LargestElementInAnArrayAfterMergeOperations.java`](./Solution2789_LargestElementInAnArrayAfterMergeOperations.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Complexity**

- Time complexity: $$O(n)$$

- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/largest-element-in-an-array-after-merge-operations/solutions/3803576/)_

```java
import java.util.*;

public class Solution2789_LargestElementInAnArrayAfterMergeOperations {
    public long maxArrayValue(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2789_LargestElementInAnArrayAfterMergeOperationsTest.java`](../../../../../../test/java/leetcode/arrays/lc_2789_largest_element_in_an_array_after_merge_operations/java/Solution2789_LargestElementInAnArrayAfterMergeOperationsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
