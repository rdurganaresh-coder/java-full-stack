<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2602 — Minimum Operations to Make All Array Elements Equal

### *Binary Search · Array, Binary Search, Sorting, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2602** | 🟡 Medium | Array, Binary Search, Sorting, Prefix Sum | [`Solution2602_MinimumOperationsToMakeAllArrayElementsEqual.java`](./Solution2602_MinimumOperationsToMakeAllArrayElementsEqual.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-make-all-array-elements-equal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` consisting of positive integers.

You are also given an integer array `queries` of size `m`. For the `i^th` query, you want to make all of the elements of `nums` equal to` queries[i]`. You can perform the following operation on the array **any** number of times:

  * **Increase** or **decrease** an element of the array by `1`.



Return _an array_`answer` _of size_`m` _where_`answer[i]`_is the**minimum** number of operations to make all elements of _`nums` _equal to_`queries[i]`.

**Note** that after each query the array is reset to its original state.

**Example 1:**
    
    
    **Input:** nums = [3,1,6,8], queries = [1,5]
    **Output:** [14,10]
    **Explanation:** For the first query we can do the following operations:
    - Decrease nums[0] 2 times, so that nums = [1,1,6,8].
    - Decrease nums[2] 5 times, so that nums = [1,1,1,8].
    - Decrease nums[3] 7 times, so that nums = [1,1,1,1].
    So the total number of operations for the first query is 2 + 5 + 7 = 14.
    For the second query we can do the following operations:
    - Increase nums[0] 2 times, so that nums = [5,1,6,8].
    - Increase nums[1] 4 times, so that nums = [5,5,6,8].
    - Decrease nums[2] 1 time, so that nums = [5,5,5,8].
    - Decrease nums[3] 3 times, so that nums = [5,5,5,5].
    So the total number of operations for the second query is 2 + 4 + 1 + 3 = 10.
    

**Example 2:**
    
    
    **Input:** nums = [2,9,6,3], queries = [10]
    **Output:** [20]
    **Explanation:** We can increase each value in the array to 10. The total number of operations will be 8 + 1 + 4 + 7 = 20.
    

**Constraints:**

  * `n == nums.length`
  * `m == queries.length`
  * `1 <= n, m <= 10^5`
  * `1 <= nums[i], queries[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2602_MinimumOperationsToMakeAllArrayElementsEqual.java`](./Solution2602_MinimumOperationsToMakeAllArrayElementsEqual.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

* If there are `j` numbers in `nums` that are smaller than `query[i]`, you need to find `query[i] * j - sum(j numbers smaller than query[i])` to find increments required in `nums`
* If there are `k` numbers in `nums` that are greater than `query[i]`, you need to find `sum(k numbers larger than query[i]) - query[i] * k` to find decrements required in `nums`
* Sum of above two values is `ans[i]`

**Approach**

* To find smaller numbers than `query[i]` we can sort the array and use binary search
* Binary search over sorted `nums` to find index of `query[i]`
* Then use prefix sums to find sum of number in smaller and larger segments
* `prefix[n] - prefix[i]` is sum of numbers greater than or equal to `query[i]`
* `prefix[i]` is sum of numbers smaller than `query[i]`
* `query[i] * i - prefix[i]` is increments required
*  `prefix[n] - prefix[i] - query[i] * (n - i)` is decrements required
* Total = `query[i] * i - prefix[i] + prefix[n] - prefix[i] - query[i] * (n - i)`
* Can be simplified to `query[i] * (2 * i - n) + prefix[n] - 2 * prefix[i]`

**Complexity**

- Time complexity: `O((n + m) * log(n))`

- Space complexity: `O(n)`

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-make-all-array-elements-equal/solutions/3341928/)_

```java
import java.util.*;

public class Solution2602_MinimumOperationsToMakeAllArrayElementsEqual {
    public List<Long> minOperations(int[] nums, int[] queries) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2602_MinimumOperationsToMakeAllArrayElementsEqualTest.java`](../../../../../../test/java/leetcode/binary_search/lc_2602_minimum_operations_to_make_all_array_elements_equal/java/Solution2602_MinimumOperationsToMakeAllArrayElementsEqualTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
