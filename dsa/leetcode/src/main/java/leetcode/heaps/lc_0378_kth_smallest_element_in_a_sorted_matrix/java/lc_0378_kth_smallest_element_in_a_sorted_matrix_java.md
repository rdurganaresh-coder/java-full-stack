<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #378 — Kth Smallest Element in a Sorted Matrix

### *Heaps & Priority Queues · Array, Binary Search, Sorting, Heap (Priority Queue), Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#378** | 🟡 Medium | Array, Binary Search, Sorting, Heap (Priority Queue), Matrix | [`Solution0378_KthSmallestElementInASortedMatrix.java`](./Solution0378_KthSmallestElementInASortedMatrix.java) | [Open Problem](https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an `n x n` `matrix` where each of the rows and columns is sorted in ascending order, return _the_ `k^th` _smallest element in the matrix_.

Note that it is the `k^th` smallest element **in the sorted order** , not the `k^th` **distinct** element.

You must find a solution with a memory complexity better than `O(n^2)`.

**Example 1:**
    
    
    **Input:** matrix = [[1,5,9],[10,11,13],[12,13,15]], k = 8
    **Output:** 13
    **Explanation:** The elements in the matrix are [1,5,9,10,11,12,13,_**13**_ ,15], and the 8^th smallest number is 13
    

**Example 2:**
    
    
    **Input:** matrix = [[-5]], k = 1
    **Output:** -5
    

**Constraints:**

  * `n == matrix.length == matrix[i].length`
  * `1 <= n <= 300`
  * `-10^9 <= matrix[i][j] <= 10^9`
  * All the rows and columns of `matrix` are **guaranteed** to be sorted in **non-decreasing order**.
  * `1 <= k <= n^2`



**Follow up:**

  * Could you solve the problem with a constant memory (i.e., `O(1)` memory complexity)?
  * Could you solve the problem in `O(n)` time complexity? The solution may be too advanced for an interview but you may find reading [this paper](http://www.cse.yorku.ca/~andy/pubs/X+Y.pdf) fun.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0378_KthSmallestElementInASortedMatrix.java`](./Solution0378_KthSmallestElementInASortedMatrix.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Brutforce**

**Time Complexity:** `O(n*m lon(n*m))`
**Space Complexity:** `O(n*m)`

**Using Unordered Map
It\'s give TLE \u274C**

**Optimal:
Using Binary Search**

**Optimal 2:
Using Priority Queue**

**PLEASE UPVOTE IF YOU LIKE.**

**Java**

@NarutoBaryonMode

**Using PriorityQueue - This soultion is preferred if K < Length of one side of the matrix**

**Using Binary Search - This soultion is preferred if K > Length of one side of the matrix**

**PLEASE UPVOTE IF YOU LIKE.**

_Explanation source: [original post](https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/solutions/2366981/)_

```java
import java.util.*;

public class Solution0378_KthSmallestElementInASortedMatrix {
    public int kthSmallest(int[][] matrix, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0378_KthSmallestElementInASortedMatrixTest.java`](../../../../../../test/java/leetcode/heaps/lc_0378_kth_smallest_element_in_a_sorted_matrix/java/Solution0378_KthSmallestElementInASortedMatrixTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
