<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #581 — Shortest Unsorted Continuous Subarray

### *Stacks & Queues · Array, Two Pointers, Stack, Greedy, Sorting, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#581** | 🟡 Medium | Array, Two Pointers, Stack, Greedy, Sorting, Monotonic Stack | [`Solution0581_ShortestUnsortedContinuousSubarray.java`](./Solution0581_ShortestUnsortedContinuousSubarray.java) | [Open Problem](https://leetcode.com/problems/shortest-unsorted-continuous-subarray/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, you need to find one **continuous subarray** such that if you only sort this subarray in non-decreasing order, then the whole array will be sorted in non-decreasing order.

Return _the shortest such subarray and output its length_.

**Example 1:**
    
    
    **Input:** nums = [2,6,4,8,10,9,15]
    **Output:** 5
    **Explanation:** You need to sort [6, 4, 8, 10, 9] in ascending order to make the whole array sorted in ascending order.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** 0
    

**Example 3:**
    
    
    **Input:** nums = [1]
    **Output:** 0
    

**Constraints:**

  * `1 <= nums.length <= 10^4`
  * `-10^5 <= nums[i] <= 10^5`



**Follow up:** Can you solve it in `O(n)` time complexity?

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0581_ShortestUnsortedContinuousSubarray.java`](./Solution0581_ShortestUnsortedContinuousSubarray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---

**Idea**

The easiest approach here would be to simply sort a copy of the input array (**N**) and then compare both ends of the two arrays from the outside inward to see how many elements they had in common. The distance between the first discrepancy on either end will be our answer. This solution would be **O(N log N) time**, but we can do better.

To solve this problem in **O(N) time**, we have to consider just how we can tell if one end of an array is properly sorted. For starters, we can easily tell that the left end subarray breaks sort order when an element if smaller than the one before it.

At that point, we know that the subarray is sorted with respect to itself, but what about with respect to the *entire* array? Unfortunately, we can only be sure of this once we\'ve seen every element in the array.

This should point us to our solution: we have to, in essence, iterate backwards from each end of the array in order to find out how many elements on the opposite end are in their proper position. So we will iterate from right to left to figure out how many elements at the left end of the array are correct, and then vice versa from left to right for the right end.

We can do this by keeping track of the **max** (going left to right) and **min** (going right to left) elements seen so far and noting the last time an element wasn\'t the same as the **max** or **min** values, depending on direction (**left** and **right**).

We can calculate the length of the mid subarray from **left** and **right** and then **return** the answer.

---

**Implementation**

Rather than performing more calculations on each iteration to store the correct positions for **left** and **right**, we can just store **i** and do our calculation once at the very end instead.

---

**Javascript Code**

The best result for the code below is **76ms / 41.6MB** (beats 100% / 80%).

---

**Python Code**

The best result for the code below is **192ms / 15.2MB** (beats 88% / 91%).

---

**Java Code**

The best result for the code below is **1ms / 40.1MB** (beats 100% / 83%).

---

**C++ Code**

The best result for the code below is **20ms / 26.4MB** (beats 98% / 90%).

_Explanation source: [original post](https://leetcode.com/problems/shortest-unsorted-continuous-subarray/solutions/1082138/)_

```java
import java.util.*;

public class Solution0581_ShortestUnsortedContinuousSubarray {
    public int findUnsortedSubarray(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0581_ShortestUnsortedContinuousSubarrayTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0581_shortest_unsorted_continuous_subarray/java/Solution0581_ShortestUnsortedContinuousSubarrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
