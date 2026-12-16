<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2856 — Minimum Array Length After Pair Removals

### *Binary Search · Array, Hash Table, Two Pointers, Binary Search, Greedy, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2856** | 🟡 Medium | Array, Hash Table, Two Pointers, Binary Search, Greedy, Counting | [`Solution2856_MinimumArrayLengthAfterPairRemovals.java`](./Solution2856_MinimumArrayLengthAfterPairRemovals.java) | [Open Problem](https://leetcode.com/problems/minimum-array-length-after-pair-removals/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `num` sorted in non-decreasing order.

You can perform the following operation any number of times:

  * Choose **two** indices, `i` and `j`, where `nums[i] < nums[j]`.
  * Then, remove the elements at indices `i` and `j` from `nums`. The remaining elements retain their original order, and the array is re-indexed.



Return the **minimum** length of `nums` after applying the operation zero or more times.

**Example 1:**

**Input:** nums = [1,2,3,4]

**Output:** 0

**Explanation:**

![](./images/lc_2856_minimum_array_length_after_pair_removals_img1.gif)

**Example 2:**

**Input:** nums = [1,1,2,2,3,3]

**Output:** 0

**Explanation:**

![](./images/lc_2856_minimum_array_length_after_pair_removals_img2.gif)

**Example 3:**

**Input:** nums = [1000000000,1000000000]

**Output:** 2

**Explanation:**

Since both numbers are equal, they cannot be removed.

**Example 4:**

**Input:** nums = [2,3,4,4,4]

**Output:** 1

**Explanation:**

![](./images/lc_2856_minimum_array_length_after_pair_removals_img3.gif)

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `nums` is sorted in **non-decreasing** order.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2856_MinimumArrayLengthAfterPairRemovals.java`](./Solution2856_MinimumArrayLengthAfterPairRemovals.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

class Solution {
             public int minLengthAfterRemovals(List<Integer> nums) {
               int len = nums.size();
               int ans = nums.size(), i = 0, j = (len + 1) / 2;
               while(i < len/ 2 && j < len) {
               if (nums.get(i) < nums.get(j)) {
                   ans-=2;
               }
              i++;
              j++;
           }
          return ans;
          }
       }

_Explanation source: [original post](https://leetcode.com/problems/minimum-array-length-after-pair-removals/solutions/4052177/)_

```java
import java.util.*;

public class Solution2856_MinimumArrayLengthAfterPairRemovals {
    public int minLengthAfterRemovals(List<Integer> nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2856_MinimumArrayLengthAfterPairRemovalsTest.java`](../../../../../../test/java/leetcode/binary_search/lc_2856_minimum_array_length_after_pair_removals/java/Solution2856_MinimumArrayLengthAfterPairRemovalsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
