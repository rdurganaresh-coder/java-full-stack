<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1818 — Minimum Absolute Sum Difference

### *Binary Search · Array, Binary Search, Sorting, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1818** | 🟡 Medium | Array, Binary Search, Sorting, Ordered Set | [`Solution1818_MinimumAbsoluteSumDifference.java`](./Solution1818_MinimumAbsoluteSumDifference.java) | [Open Problem](https://leetcode.com/problems/minimum-absolute-sum-difference/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two positive integer arrays `nums1` and `nums2`, both of length `n`.

The **absolute sum difference** of arrays `nums1` and `nums2` is defined as the **sum** of `|nums1[i] - nums2[i]|` for each `0 <= i < n` (**0-indexed**).

You can replace **at most one** element of `nums1` with **any** other element in `nums1` to **minimize** the absolute sum difference.

Return the _minimum absolute sum difference**after** replacing at most one**** element in the array `nums1`._ Since the answer may be large, return it **modulo** `10^9 + 7`.

`|x|` is defined as:

  * `x` if `x >= 0`, or
  * `-x` if `x < 0`.



**Example 1:**
    
    
    **Input:** nums1 = [1,7,5], nums2 = [2,3,5]
    **Output:** 3
    **Explanation:** There are two possible optimal solutions:
    - Replace the second element with the first: [1,_**7**_ ,5] => [1,_**1**_ ,5], or
    - Replace the second element with the third: [1,_**7**_ ,5] => [1,_**5**_ ,5].
    Both will yield an absolute sum difference of |1-2| + (|1-3| or |5-3|) + |5-5| = 3.
    

**Example 2:**
    
    
    **Input:** nums1 = [2,4,6,8,10], nums2 = [2,4,6,8,10]
    **Output:** 0
    **Explanation:** nums1 is equal to nums2 so no replacement is needed. This will result in an 
    absolute sum difference of 0.
    

**Example 3:**
    
    
    **Input:** nums1 = [1,10,4,4,2,7], nums2 = [9,3,5,1,7,4]
    **Output:** 20
    **Explanation:** Replace the first element with the second: [_**1**_ ,10,4,4,2,7] => [_**10**_ ,10,4,4,2,7].
    This yields an absolute sum difference of |10-9| + |10-3| + |4-5| + |4-1| + |2-7| + |7-4| = 20
    

**Constraints:**

  * `n == nums1.length`
  * `n == nums2.length`
  * `1 <= n <= 10^5`
  * `1 <= nums1[i], nums2[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1818_MinimumAbsoluteSumDifference.java`](./Solution1818_MinimumAbsoluteSumDifference.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Problem**

We are given two arrays, `nums1` and `nums2`, both of the same length `n` and containing only positive integers. We can associate each array index `i` with a pair of elements, one from `nums1` and the other from `nums2`. Define the **absolute difference** at position `i` as the absolute value of the difference between the elements: `|nums1[i] - nums2[i]|`. The **absolute sum difference** of the two arrays is the sum of the absolute differences for each pair of elements at positions from `0` to `n-1`.

The goal of this problem is to pick two elements from `nums1` -- call them `nums1[i]` and `nums1[j]` -- in such a way that if we overwrite element `nums1[i]` with element `nums1[j]`, we will get the smallest possible absolute sum difference between `nums1` and `nums2`. Return this **minimum absolute sum difference** mod `10^9 + 7`.

**Solution**

**Intuition**

Since we are only allowed to replace one element in `nums1`, the solution is to pick the one that will reduce the absolute sum difference the most. In the best case, we would take the largest absolute difference and reduce it to `0`. We can do that if we find an element in `nums1` equal to the element of `nums2` at the position where the maximum absolute difference occurs. If that isn\'t possible, the next best option is to find a replacement value where the difference between the old difference and the new difference is as large as possible.

**Algorithm Ideas**

Can we make one pass through `nums1`, checking each position `i` and finding the best possible replacement value for each `nums1[i]`? For each `i`, we could try to find the best of these three possible `nums1[j]` values:

* `nums1[j] == nums2[i]`. This is the best choice if it exists, since the absolute difference will be `0`, which is as small as an absolute value can be.

* A `nums1[j]` that is as large as possible, but less than `nums2[i]`. This minimizes the difference using a smaller number.

* A `nums1[j]` that is as small as possible but larger than `nums2[j]`. This minimizes the difference using a larger number.

How can we efficiently find one or more of these three `nums1` values? Here\'s an idea: Combine `nums1` and `nums2` in a single array, remembering which array each number goes with. For example, use an `int[][]`, where the first element is the source number and the second element is either `1` or `2`, depending on whether it comes from `nums1` or `nums2`. Then sort the array in ascending order by the first element. The outcome: For each `nums2` value, all lower `nums1` values will be to the left and all higher `nums1` values will be to the right. We could then iterate through this combined array. Whenever we encountered a `nums2` value, we could check the previous and next `nums1` values to see which one works best.

This seems like a reasonably efficient solution. It requires sorting `2n` integers, so that\'s `O(n log n)`. And then there\'s a linear search through `2n` integers, which is `O(n)`. However, if the `nums2` values are mostly clustered together with a few outliers, we could end up scanning through a large portion of the combined array without finding any `nums2` values to process. Let\'s see if we can improve on this algorithm.

Assume we have `O(n log n)` time to work with. In addition to sorting, another operation that takes `O(n log n)` is looking up `n` values when each lookup takes `O(log n)` time, as in binary search.

To efficiently search for a value in an array using binary search, the array needs to be sorted. Rather than sorting both arrays, what if we just sort `nums1`, since that\'s the array we need to look through to find the best replacement. This will allow us to iterate through the (unsorted) `nums2` array and use binary search on `nums1` to find the best replacement value for each position.

**Algorithm**

Putting the algorithm ideas together, we can solve the problem using these steps:

* Make a copy of `nums1`, and sort it. Call this sorted array `snums1`.
* For each element `n2` in `nums2`
\t* Calculate the absolute difference at the current position, `|nums1[i] - nums2[i]|`.
\t* Using binary search on `snums1`, find 1) The largest element less than or equal to `n2` and 2) The smallest element greater than or equal to `n2`.
\t* Calculate a new absolute difference with `n2` for each of these two elements, and calculate how much each one improves on the baseline difference. Store the best value found so far, along with its location.

* If we found a better `nums1` value, replace the original value with the better value.
* For each element in the updated `nums1`, calculate the absolute difference with the corresponding element in `nums2`, and maintain the overall sum mod `10^9 + 7`.
* Return the calculated sum.

**Code**

Implementation note: I implemented binary search manually. You can use library functions on a set instead. To see how to do this in C++ using `lower_bound`, see [votrubac\'s solution](https://leetcode.com/problems/minimum-absolute-sum-difference/discuss/1141339/C++-O%28n-log-n%29). For the Java version using `floor` and `ceiling` on `TreeSet`, see [MichaelZ\'s solution](https://leetcode.com/problems/minimum-absolute-sum-difference/discuss/1141339/C++-O%28n-log-n%29/897365) in the comments.

_Explanation source: [original post](https://leetcode.com/problems/minimum-absolute-sum-difference/solutions/1176474/)_

```java
import java.util.*;

public class Solution1818_MinimumAbsoluteSumDifference {
    public int minAbsoluteSumDiff(int[] nums1, int[] nums2) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1818_MinimumAbsoluteSumDifferenceTest.java`](../../../../../../test/java/leetcode/binary_search/lc_1818_minimum_absolute_sum_difference/java/Solution1818_MinimumAbsoluteSumDifferenceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
