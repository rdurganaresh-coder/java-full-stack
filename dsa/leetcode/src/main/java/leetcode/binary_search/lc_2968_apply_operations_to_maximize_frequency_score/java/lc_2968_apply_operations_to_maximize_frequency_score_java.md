<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2968 — Apply Operations to Maximize Frequency Score

### *Binary Search · Array, Binary Search, Sliding Window, Sorting, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2968** | 🔴 Hard | Array, Binary Search, Sliding Window, Sorting, Prefix Sum | [`Solution2968_ApplyOperationsToMaximizeFrequencyScore.java`](./Solution2968_ApplyOperationsToMaximizeFrequencyScore.java) | [Open Problem](https://leetcode.com/problems/apply-operations-to-maximize-frequency-score/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and an integer `k`.

You can perform the following operation on the array **at most** `k` times:

  * Choose any index `i` from the array and **increase** or **decrease** `nums[i]` by `1`.



The score of the final array is the **frequency** of the most frequent element in the array.

Return _the**maximum** score you can achieve_.

The frequency of an element is the number of occurrences of that element in the array.

**Example 1:**
    
    
    **Input:** nums = [1,2,6,4], k = 3
    **Output:** 3
    **Explanation:** We can do the following operations on the array:
    - Choose i = 0, and increase the value of nums[0] by 1. The resulting array is [2,2,6,4].
    - Choose i = 3, and decrease the value of nums[3] by 1. The resulting array is [2,2,6,3].
    - Choose i = 3, and decrease the value of nums[3] by 1. The resulting array is [2,2,6,2].
    The element 2 is the most frequent in the final array so our score is 3.
    It can be shown that we cannot achieve a better score.
    

**Example 2:**
    
    
    **Input:** nums = [1,4,4,2,4], k = 0
    **Output:** 3
    **Explanation:** We cannot apply any operations so our score will be the frequency of the most frequent element in the original array, which is 3.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `0 <= k <= 10^14`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2968_ApplyOperationsToMaximizeFrequencyScore.java`](./Solution2968_ApplyOperationsToMaximizeFrequencyScore.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The goal is to maximize the score, which is the frequency of the most frequent element in the array. The operations allowed are incrementing or decrementing the values at any index in the array. The approach involves using binary search to find the optimal value for the most frequent element and then adjusting the array accordingly.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Sort the array to make it easier to perform binary search.
2. Use binary search to find the target value for the most frequent element.
3. For each candidate target value, calculate the cost of making the array elements equal to the target value.
4. Adjust the array elements to minimize the cost while staying within the allowed number of operations (k).
5. Update the maximum score based on the frequency of the most frequent element achieved.
6. Continue the binary search until the optimal target value is found.

**Complexity**

- Sorting the array takes O(n log n) time.
- Binary search is performed in each iteration, taking O(log n) time.
- The inner while loop adjusts the array elements and takes O(n) time in the worst case.
- Overall, the time complexity is O(n log n * log(max(nums))).
- The space complexity is O(n) for the prefix sum array.
- The algorithm uses binary search to optimize the target value, and then linearly adjusts the array to find the maximum score.

_Explanation source: [original post](https://leetcode.com/problems/apply-operations-to-maximize-frequency-score/solutions/4415578/)_

```java
import java.util.*;

public class Solution2968_ApplyOperationsToMaximizeFrequencyScore {
    public int maxFrequencyScore(int[] nums, long k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2968_ApplyOperationsToMaximizeFrequencyScoreTest.java`](../../../../../../test/java/leetcode/binary_search/lc_2968_apply_operations_to_maximize_frequency_score/java/Solution2968_ApplyOperationsToMaximizeFrequencyScoreTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
