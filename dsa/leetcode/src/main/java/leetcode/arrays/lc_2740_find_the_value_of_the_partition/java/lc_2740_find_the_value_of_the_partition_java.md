<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2740 — Find the Value of the Partition

### *Arrays, Hashing & Greedy · Array, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2740** | 🟡 Medium | Array, Sorting | [`Solution2740_FindTheValueOfThePartition.java`](./Solution2740_FindTheValueOfThePartition.java) | [Open Problem](https://leetcode.com/problems/find-the-value-of-the-partition/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **positive** integer array `nums`.

Partition `nums` into two arrays, `nums1` and `nums2`, such that:

  * Each element of the array `nums` belongs to either the array `nums1` or the array `nums2`.
  * Both arrays are **non-empty**.
  * The value of the partition is **minimized**.



The value of the partition is `|max(nums1) - min(nums2)|`.

Here, `max(nums1)` denotes the maximum element of the array `nums1`, and `min(nums2)` denotes the minimum element of the array `nums2`.

Return _the integer denoting the value of such partition_.

**Example 1:**
    
    
    **Input:** nums = [1,3,2,4]
    **Output:** 1
    **Explanation:** We can partition the array nums into nums1 = [1,2] and nums2 = [3,4].
    - The maximum element of the array nums1 is equal to 2.
    - The minimum element of the array nums2 is equal to 3.
    The value of the partition is |2 - 3| = 1. 
    It can be proven that 1 is the minimum value out of all partitions.
    

**Example 2:**
    
    
    **Input:** nums = [100,1,10]
    **Output:** 9
    **Explanation:** We can partition the array nums into nums1 = [10] and nums2 = [100,1].
    - The maximum element of the array nums1 is equal to 10.
    - The minimum element of the array nums2 is equal to 1.
    The value of the partition is |10 - 1| = 9.
    It can be proven that 9 is the minimum value out of all partitions.
    

**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2740_FindTheValueOfThePartition.java`](./Solution2740_FindTheValueOfThePartition.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

Sort the input `A`
The result must be the minimum difference of 2 adjacent elements.

We put `A[0] ... A[i - 1]` in array `nums1`
We put `A[i] ... A[n - 1]` in array `nums2`

so `|max(nums1) - min(nums2)| = A[i] - A[i - 1]`,
only need to find out `min(A[i] - A[i - 1])`
<br>

**Complexity**

Time `O(sort)`
Space `O(sort)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/find-the-value-of-the-partition/solutions/3650441/)_

```java
import java.util.*;

public class Solution2740_FindTheValueOfThePartition {
    public int findValueOfPartition(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2740_FindTheValueOfThePartitionTest.java`](../../../../../../test/java/leetcode/arrays/lc_2740_find_the_value_of_the_partition/java/Solution2740_FindTheValueOfThePartitionTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
