<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2369 — Check if There is a Valid Partition For The Array

### *Dynamic Programming · Array, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2369** | 🟡 Medium | Array, Dynamic Programming | [`Solution2369_CheckIfThereIsAValidPartitionForTheArray.java`](./Solution2369_CheckIfThereIsAValidPartitionForTheArray.java) | [Open Problem](https://leetcode.com/problems/check-if-there-is-a-valid-partition-for-the-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. You have to partition the array into one or more **contiguous** subarrays.

We call a partition of the array **valid** if each of the obtained subarrays satisfies **one** of the following conditions:

  1. The subarray consists of **exactly** `2,` equal elements. For example, the subarray `[2,2]` is good.
  2. The subarray consists of **exactly** `3,` equal elements. For example, the subarray `[4,4,4]` is good.
  3. The subarray consists of **exactly** `3` consecutive increasing elements, that is, the difference between adjacent elements is `1`. For example, the subarray `[3,4,5]` is good, but the subarray `[1,3,5]` is not.



Return `true` _if the array has**at least** one valid partition_. Otherwise, return `false`.

**Example 1:**
    
    
    **Input:** nums = [4,4,4,5,6]
    **Output:** true
    **Explanation:** The array can be partitioned into the subarrays [4,4] and [4,5,6].
    This partition is valid, so we return true.
    

**Example 2:**
    
    
    **Input:** nums = [1,1,1,2]
    **Output:** false
    **Explanation:** There is no valid partition for this array.
    

**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2369_CheckIfThereIsAValidPartitionForTheArray.java`](./Solution2369_CheckIfThereIsAValidPartitionForTheArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Problem Understanding**

In the "Valid Partition" problem, we are provided with an array of integers. The objective is to determine if it\'s possible to partition the array into one or more contiguous subarrays that meet specific criteria. A partition is considered valid if each subarray formed satisfies at least one of the following conditions:

1. The subarray contains exactly 2 identical elements.
2. The subarray contains exactly 3 identical elements.
3. The subarray contains exactly 3 consecutive increasing elements.

The solution should return `True` if there\'s at least one valid partition, and `False` otherwise.

For instance, consider the array `nums = [1, 1, 2, 3, 4]`.

A valid partition would be the subarrays `[1, 1]` and `[2, 3, 4]`.

**Video Live Coding & Explenation**

---

**Approach**

**Dynamic Programming with Sliding Window**

The core idea of this solution is to use a sliding window of size 3 to track the state of the current and the two previous numbers in the list. At each step, we determine the validity of the partition up to the current index.

**Key Data Structures**

- **`dp` Array**:
  The `dp` array is a list of 3 boolean values. The values in this list help track the validity of the partition up to the current index.
  - `dp[0]` represents the validity of the partition up to index `i-2`.
  - `dp[1]` represents the validity of the partition up to index `i-1`.
  - `dp[2]` represents the validity of the partition up to the current index `i`.

**Step-by-step Breakdown**

1. **Initialization**:
   - Check the base case where the list has only one element. In this scenario, we can\'t create any valid subarray, so we return `False`.
   - Initialize the `dp` array with the following values:
     - `dp[0]` is `True` because an empty list is always valid.
     - `dp[1]` is `False` initially.
     - `dp[2]` checks if the first two numbers are identical.

2. **Iterate through the List**:
   - Start iterating from the third element (`index = 2`).
   - For each number:
     - Check if it matches the previous one and if `dp[1]` is `True`, indicating a valid partition up to this point.
     - Check if it forms a triplet with the two preceding numbers that are identical and if `dp[0]` is `True`, maintaining the validity.
     - Check if the current and the two preceding numbers form a sequence of three consecutive increasing numbers, and if `dp[0]` is `True`, keeping the partition valid.
   - Slide the window forward by reassigning the values in the `dp` array.

3. **Result**:
   - After iterating through the entire list, `dp[2]` will reflect whether the list can be partitioned into valid subarrays.

**Example**

Consider the list `nums = [1, 1, 2, 3, 4]`.

Here\'s the evolution of the `dp` array:

**Initial State**:
- `dp`: [True, False, True]

**After processing index 2 (element = 2)**:
- `dp`: [False, True, True]

**After processing index 3 (element = 3)**:
- `dp`: [True, True, True]

**After processing index 4 (element = 4)**:
- `dp`: [True, True, True]

The final state of the `dp` array shows that the list can be validly partitioned into subarrays like `[1, 1]` and `[2, 3, 4]`.

**Complexity**

**Time Complexity:** $$O(n)$$
Each element in the `nums` array is processed once, resulting in a linear time complexity.

**Space Complexity:** $$O(1)$$
The solution only uses a constant amount of space, irrespective of the size of the `nums` array.

**Performance**

The solution is highly efficient. It quickly determines the validity of a partition by leveraging past computations, ensuring optimal runtime even for larger arrays. The minimal space requirement makes it memory-efficient as well.

Here\'s the performance table sorted by runtime (ms):

| Language   | Runtime (ms) | Runtime Beat (%) | Memory (MB) | Memory Beat (%) |
|------------|--------------|------------------|-------------|-----------------|
| **Rust**       | 3           | 100%             | 3.7         | 100%            |
| **Java**       | 7            | 82.52%           | 56          | 100%            |
| **JavaScript** | 85           | 85.71%           | 54.4        | 100%            |
| **C++**        | 125          | 91.38%           | 83.6        | 99.69%          |
| **Go**         | 126          | 85.71%           | 8.9         | 85.71%          |
| **C#**         | 223          | 100%             | 56.2        | 100%            |
| **Python3**    | 844          | 93.8%            | 30.3        | 90%             |

**Code - Combine True**

By using the logical or operator, we\'re able to combine all the conditions that result in a True value for current_dp. This makes the code more concise.

**Live Coding in Rust**

_Explanation source: [original post](https://leetcode.com/problems/check-if-there-is-a-valid-partition-for-the-array/solutions/3901261/)_

```java
import java.util.*;

public class Solution2369_CheckIfThereIsAValidPartitionForTheArray {
    public boolean validPartition(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2369_CheckIfThereIsAValidPartitionForTheArrayTest.java`](../../../../../../test/java/leetcode/dp/lc_2369_check_if_there_is_a_valid_partition_for_the_array/java/Solution2369_CheckIfThereIsAValidPartitionForTheArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
