<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1403 — Minimum Subsequence in Non-Increasing Order

### *Arrays, Hashing & Greedy · Array, Greedy, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1403** | 🟢 Easy | Array, Greedy, Sorting | [`Solution1403_MinimumSubsequenceInNonIncreasingOrder.java`](./Solution1403_MinimumSubsequenceInNonIncreasingOrder.java) | [Open Problem](https://leetcode.com/problems/minimum-subsequence-in-non-increasing-order/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the array `nums`, obtain a subsequence of the array whose sum of elements is **strictly greater** than the sum of the non included elements in such subsequence. 

If there are multiple solutions, return the subsequence with **minimum size** and if there still exist multiple solutions, return the subsequence with the **maximum total sum** of all its elements. A subsequence of an array can be obtained by erasing some (possibly zero) elements from the array. 

Note that the solution with the given constraints is guaranteed to be **unique**. Also return the answer sorted in **non-increasing** order.

**Example 1:**
    
    
    **Input:** nums = [4,3,10,9,8]
    **Output:** [10,9] 
    **Explanation:** The subsequences [10,9] and [10,8] are minimal such that the sum of their elements is strictly greater than the sum of elements not included. However, the subsequence [10,9] has the maximum total sum of its elements. 
    

**Example 2:**
    
    
    **Input:** nums = [4,4,7,6,7]
    **Output:** [7,7,6] 
    **Explanation:** The subsequence [7,7] has the sum of its elements equal to 14 which is not strictly greater than the sum of elements not included (14 = 4 + 4 + 6). Therefore, the subsequence [7,6,7] is the minimal satisfying the conditions. Note the subsequence has to be returned in non-increasing order.  
    

**Constraints:**

  * `1 <= nums.length <= 500`
  * `1 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1403_MinimumSubsequenceInNonIncreasingOrder.java`](./Solution1403_MinimumSubsequenceInNonIncreasingOrder.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Problem Explanation**

You are given an array of positive integers. Find a subsequence from the array such that:

1. The sum of the numbers in this subsequence is strictly greater than the sum of the numbers not included in the subsequence.
2. Among all valid subsequences meeting the above condition, return the one with the smallest size. If there are ties in size, return the subsequence with the maximum total sum of its elements.

**Intuition**

1. Sorting in Non-Increasing Order: Sorting the array nums in non-increasing order allows us to start with the largest numbers, maximizing the sum of the chosen subsequence.
2. Greedy Approach: Starting from the largest numbers after sorting, add them to the subsequence until the sum of this subsequence exceeds half of the total sum of nums.
3. Exit Condition: Once the sum of the chosen subsequence becomes greater than the sum of the remaining numbers, stop and return the subsequence.

**Approach**

1. **Sort the Array:** Sort the array nums in non-increasing order.
2. **Calculate Total Sum:** Compute the total sum of all elements in nums.
3. **Construct the Subsequence:**
    - Iterate through the sorted array nums from largest to smallest.
    - Add each element to the minSubSequence and keep track of the current sum of this subsequence (currentSum).
    - Compare currentSum with the remaining sum (totalSum - currentSum).
    -  If currentSum becomes greater than the remaining sum, stop and return the subsequence.
4. **Return the Result:** Return the constructed minSubSequence.

_Explanation source: [original post](https://leetcode.com/problems/minimum-subsequence-in-non-increasing-order/solutions/5086381/)_

```java
import java.util.*;

public class Solution1403_MinimumSubsequenceInNonIncreasingOrder {
    public List<Integer> minSubsequence(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1403_MinimumSubsequenceInNonIncreasingOrderTest.java`](../../../../../../test/java/leetcode/arrays/lc_1403_minimum_subsequence_in_non_increasing_order/java/Solution1403_MinimumSubsequenceInNonIncreasingOrderTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
