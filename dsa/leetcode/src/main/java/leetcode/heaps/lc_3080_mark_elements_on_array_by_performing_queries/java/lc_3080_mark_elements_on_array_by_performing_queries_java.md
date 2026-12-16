<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #3080 — Mark Elements on Array by Performing Queries

### *Heaps & Priority Queues · Array, Hash Table, Sorting, Heap (Priority Queue), Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3080** | 🟡 Medium | Array, Hash Table, Sorting, Heap (Priority Queue), Simulation | [`Solution3080_MarkElementsOnArrayByPerformingQueries.java`](./Solution3080_MarkElementsOnArrayByPerformingQueries.java) | [Open Problem](https://leetcode.com/problems/mark-elements-on-array-by-performing-queries/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `nums` of size `n` consisting of positive integers.

You are also given a 2D array `queries` of size `m` where `queries[i] = [index_i, k_i]`.

Initially all elements of the array are **unmarked**.

You need to apply `m` queries on the array in order, where on the `i^th` query you do the following:

  * Mark the element at index `index_i` if it is not already marked.
  * Then mark `k_i` unmarked elements in the array with the **smallest** values. If multiple such elements exist, mark the ones with the smallest indices. And if less than `k_i` unmarked elements exist, then mark all of them.



Return _an array answer of size_`m` _where_`answer[i]`_is the**sum** of unmarked elements in the array after the _`i^th` _query_.

**Example 1:**

**Input:** nums = [1,2,2,1,2,3,1], queries = [[1,2],[3,3],[4,2]]

**Output:**[8,3,0]

**Explanation:**

We do the following queries on the array:

  * Mark the element at index `1`, and `2` of the smallest unmarked elements with the smallest indices if they exist, the marked elements now are `nums = [**_1_** ,_**2**_ ,2,_**1**_ ,2,3,1]`. The sum of unmarked elements is `2 + 2 + 3 + 1 = 8`.
  * Mark the element at index `3`, since it is already marked we skip it. Then we mark `3` of the smallest unmarked elements with the smallest indices, the marked elements now are `nums = [**_1_** ,_**2**_ ,_**2**_ ,_**1**_ ,_**2**_ ,3,**_1_**]`. The sum of unmarked elements is `3`.
  * Mark the element at index `4`, since it is already marked we skip it. Then we mark `2` of the smallest unmarked elements with the smallest indices if they exist, the marked elements now are `nums = [**_1_** ,_**2**_ ,_**2**_ ,_**1**_ ,_**2**_ ,**_3_** ,_**1**_]`. The sum of unmarked elements is `0`.



**Example 2:**

**Input:** nums = [1,4,2,3], queries = [[0,1]]

**Output:**[7]

**Explanation:** We do one query which is mark the element at index `0` and mark the smallest element among unmarked elements. The marked elements will be `nums = [**_1_** ,4,_**2**_ ,3]`, and the sum of unmarked elements is `4 + 3 = 7`.

**Constraints:**

  * `n == nums.length`
  * `m == queries.length`
  * `1 <= m <= n <= 10^5`
  * `1 <= nums[i] <= 10^5`
  * `queries[i].length == 2`
  * `0 <= index_i, k_i <= n - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3080_MarkElementsOnArrayByPerformingQueries.java`](./Solution3080_MarkElementsOnArrayByPerformingQueries.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Complexity**

- Time complexity: $$O(n log n)$$ -->

- Space complexity: $$O(n)$$

_Explanation source: [original post](https://leetcode.com/problems/mark-elements-on-array-by-performing-queries/solutions/4884202/)_

```java
import java.util.*;

public class Solution3080_MarkElementsOnArrayByPerformingQueries {
    public long[] unmarkedSumArray(int[] nums, int[][] queries) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3080_MarkElementsOnArrayByPerformingQueriesTest.java`](../../../../../../test/java/leetcode/heaps/lc_3080_mark_elements_on_array_by_performing_queries/java/Solution3080_MarkElementsOnArrayByPerformingQueriesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
