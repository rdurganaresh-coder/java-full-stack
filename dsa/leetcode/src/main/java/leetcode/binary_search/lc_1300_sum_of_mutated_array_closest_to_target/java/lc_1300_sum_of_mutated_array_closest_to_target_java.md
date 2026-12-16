<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1300 — Sum of Mutated Array Closest to Target

### *Binary Search · Array, Binary Search, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1300** | 🟡 Medium | Array, Binary Search, Sorting | [`Solution1300_SumOfMutatedArrayClosestToTarget.java`](./Solution1300_SumOfMutatedArrayClosestToTarget.java) | [Open Problem](https://leetcode.com/problems/sum-of-mutated-array-closest-to-target/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `arr` and a target value `target`, return the integer `value` such that when we change all the integers larger than `value` in the given array to be equal to `value`, the sum of the array gets as close as possible (in absolute difference) to `target`.

In case of a tie, return the minimum such integer.

Notice that the answer is not neccesarilly a number from `arr`.

**Example 1:**
    
    
    **Input:** arr = [4,9,3], target = 10
    **Output:** 3
    **Explanation:** When using 3 arr converts to [3, 3, 3] which sums 9 and that's the optimal answer.
    

**Example 2:**
    
    
    **Input:** arr = [2,3,5], target = 10
    **Output:** 5
    

**Example 3:**
    
    
    **Input:** arr = [60864,25176,27249,21296,20204], target = 56803
    **Output:** 11361
    

**Constraints:**

  * `1 <= arr.length <= 10^4`
  * `1 <= arr[i], target <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1300_SumOfMutatedArrayClosestToTarget.java`](./Solution1300_SumOfMutatedArrayClosestToTarget.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The idea is to perform a binary search on the possible values of the answer. Let the answer be x, then we need to find the minimum value of x such that the sum of the modified array is greater than or equal to the target value.
**Approach**

1. Initialize the range of possible values of x as [0, max(arr)] where max(arr) is the maximum value in the input array arr.
2. Perform binary search on the range [lo, hi], where lo and hi are the lower and upper bounds of the range.
3. In each iteration of the binary search, calculate the sum of the modified array for the current value of x.
4. If the sum is greater than or equal to the target, set the upper bound of the range as the current value of x. Otherwise, set the lower bound of the range as the current value of x + 1.
5. After the binary search, calculate the sum of the modified array for the two possible values of x (lo and lo - 1) and return the value of x that minimizes the absolute difference between the sum and the target.
**Complexity**

- Time complexity: $$O(nlog(max(arr)))$$ where n is the length of the input array and max(arr) is the maximum value in the input array.
- Space complexity: $$O(1)$$ since we are only using constant extra space.

**Please Upvote\uD83D\uDC4D\uD83D\uDC4D**

_Explanation source: [original post](https://leetcode.com/problems/sum-of-mutated-array-closest-to-target/solutions/3268479/)_

```java
import java.util.*;

public class Solution1300_SumOfMutatedArrayClosestToTarget {
    public int findBestValue(int[] arr, int target) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1300_SumOfMutatedArrayClosestToTargetTest.java`](../../../../../../test/java/leetcode/binary_search/lc_1300_sum_of_mutated_array_closest_to_target/java/Solution1300_SumOfMutatedArrayClosestToTargetTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
