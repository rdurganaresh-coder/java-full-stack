<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #350 — Intersection of Two Arrays II

### *Binary Search · Array, Hash Table, Two Pointers, Binary Search, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#350** | 🟢 Easy | Array, Hash Table, Two Pointers, Binary Search, Sorting | [`Solution0350_IntersectionOfTwoArraysIi.java`](./Solution0350_IntersectionOfTwoArraysIi.java) | [Open Problem](https://leetcode.com/problems/intersection-of-two-arrays-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two integer arrays `nums1` and `nums2`, return _an array of their intersection_. Each element in the result must appear as many times as it shows in both arrays and you may return the result in **any order**.

**Example 1:**
    
    
    **Input:** nums1 = [1,2,2,1], nums2 = [2,2]
    **Output:** [2,2]
    

**Example 2:**
    
    
    **Input:** nums1 = [4,9,5], nums2 = [9,4,9,8,4]
    **Output:** [4,9]
    **Explanation:** [9,4] is also accepted.
    

**Constraints:**

  * `1 <= nums1.length, nums2.length <= 1000`
  * `0 <= nums1[i], nums2[i] <= 1000`



**Follow up:**

  * What if the given array is already sorted? How would you optimize your algorithm?
  * What if `nums1`'s size is small compared to `nums2`'s size? Which algorithm is better?
  * What if elements of `nums2` are stored on disk, and the memory is limited such that you cannot load all elements into the memory at once?

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0350_IntersectionOfTwoArraysIi.java`](./Solution0350_IntersectionOfTwoArraysIi.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

The first question is relatively easy, create a hashmap base on number frequency of nums1(whichever one is longer). Then for every element of nums2, look upon the hashmap. If we found an intersection, deduct by 1 to avoid duplicate.

This solution is O(N + M) time complexity, O(N) for iterate one of the array to create a hashmap and O(M) to iterate the other array. O(N) space to store such hashmap.

Follow Up:
**What if the given array is already sorted? How would you optimize your algorithm?**
    Classic two pointer iteration, i points to nums1 and j points to nums2. Because a sorted array is in ascending order, so if nums1[i] > nums[j], we need to increment j, and vice versa. Only when nums1[i] == nums[j], we add it to the result array. Time Complexity O(max(N, M)). Worst case, for example, would be nums1 = {100}, and nums2 = {1, 2, ..., 100 }. We will always iterate the longest array. The example code is below(I sorted it so it could go through OJ):

**What if nums1\'s size is small compared to nums2\'s size? Which algorithm is better?**
This one is a bit tricky. Let\'s say nums1 is K size. Then we should do **binary search** for every element in nums1. Each lookup is O(log N), and if we do K times, we have O(K log N).
If K this is small enough, O(K log N) < O(max(N, M)). Otherwise, we have to use the previous two pointers method.
let\'s say A = [1, 2, 2, 2, 2, 2, 2, 2, 1], B = [2, 2]. For each element in B, we start a binary search in A. To deal with duplicate entry, once you find an entry, all the duplicate element is around that that index, so you can do linear search scan afterward.

Time complexity, O(K(logN) + N). Plus N is worst case scenario which you have to linear scan every element in A. But on average, that shouldn\'t be the case. so I\'d say the Time complexity is O(K(logN) + c), c (constant) is number of linear scan you did.

**What if elements of nums2 are stored on disk, and the memory is limited such that you cannot load all elements into the memory at once?**
This one is open-ended. But Map-Reduce I believe is a good answer.

_Explanation source: [original post](https://leetcode.com/problems/intersection-of-two-arrays-ii/solutions/282372/)_

```java
import java.util.*;

public class Solution0350_IntersectionOfTwoArraysIi {
    public int[] intersect(int[] nums1, int[] nums2) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0350_IntersectionOfTwoArraysIiTest.java`](../../../../../../test/java/leetcode/binary_search/lc_0350_intersection_of_two_arrays_ii/java/Solution0350_IntersectionOfTwoArraysIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
