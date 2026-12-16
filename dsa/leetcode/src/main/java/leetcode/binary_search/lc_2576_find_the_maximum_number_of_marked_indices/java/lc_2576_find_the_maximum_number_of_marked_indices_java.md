<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2576 — Find the Maximum Number of Marked Indices

### *Binary Search · Array, Two Pointers, Binary Search, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2576** | 🟡 Medium | Array, Two Pointers, Binary Search, Greedy, Sorting | [`Solution2576_FindTheMaximumNumberOfMarkedIndices.java`](./Solution2576_FindTheMaximumNumberOfMarkedIndices.java) | [Open Problem](https://leetcode.com/problems/find-the-maximum-number-of-marked-indices/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`.

Initially, all of the indices are unmarked. You are allowed to make this operation any number of times:

  * Pick two **different unmarked** indices `i` and `j` such that `2 * nums[i] <= nums[j]`, then mark `i` and `j`.



Return _the maximum possible number of marked indices in`nums` using the above operation any number of times_.

**Example 1:**
    
    
    **Input:** nums = [3,5,2,4]
    **Output:** 2
    **Explanation:** In the first operation: pick i = 2 and j = 1, the operation is allowed because 2 * nums[2] <= nums[1]. Then mark index 2 and 1.
    It can be shown that there's no other valid operation so the answer is 2.
    

**Example 2:**
    
    
    **Input:** nums = [9,2,5,4]
    **Output:** 4
    **Explanation:** In the first operation: pick i = 3 and j = 0, the operation is allowed because 2 * nums[3] <= nums[0]. Then mark index 3 and 0.
    In the second operation: pick i = 1 and j = 2, the operation is allowed because 2 * nums[1] <= nums[2]. Then mark index 1 and 2.
    Since there is no other operation, the answer is 4.
    

**Example 3:**
    
    
    **Input:** nums = [7,6,8]
    **Output:** 0
    **Explanation:** There is no valid operation to do, so the answer is 0.
    
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2576_FindTheMaximumNumberOfMarkedIndices.java`](./Solution2576_FindTheMaximumNumberOfMarkedIndices.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Intuition for this problem is tricky.

Indices `i` and `j` form a pair (if `2 * nums[i] < nums[j]`). If we want to make `m` pairs, the best strategy is to pick `m` smallest numbers as `nums[i]`.

At the same time, we cannot make more than `n / 2` pairs. Therefore, we consider `n - n / 2` largest numbers for `nums[j]`.

So, we sort the array, and greedily match smallest numbers with numbers in the second half of the sorted array.

**C++**

**Java**

**Python 3**

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-number-of-marked-indices/solutions/3231114/)_

```java
import java.util.*;

public class Solution2576_FindTheMaximumNumberOfMarkedIndices {
    public int maxNumOfMarkedIndices(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2576_FindTheMaximumNumberOfMarkedIndicesTest.java`](../../../../../../test/java/leetcode/binary_search/lc_2576_find_the_maximum_number_of_marked_indices/java/Solution2576_FindTheMaximumNumberOfMarkedIndicesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
