<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2772 — Apply Operations to Make All Array Elements Equal to Zero

### *Arrays, Hashing & Greedy · Array, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2772** | 🟡 Medium | Array, Prefix Sum | [`Solution2772_ApplyOperationsToMakeAllArrayElementsEqualToZero.java`](./Solution2772_ApplyOperationsToMakeAllArrayElementsEqualToZero.java) | [Open Problem](https://leetcode.com/problems/apply-operations-to-make-all-array-elements-equal-to-zero/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and a positive integer `k`.

You can apply the following operation on the array **any** number of times:

  * Choose **any** subarray of size `k` from the array and **decrease** all its elements by `1`.



Return `true` _if you can make all the array elements equal to_`0` _, or_`false` _otherwise_.

A **subarray** is a contiguous non-empty part of an array.

**Example 1:**
    
    
    **Input:** nums = [2,2,3,1,1,0], k = 3
    **Output:** true
    **Explanation:** We can do the following operations:
    - Choose the subarray [2,2,3]. The resulting array will be nums = [**_1_** ,**_1_** ,**_2_** ,1,1,0].
    - Choose the subarray [2,1,1]. The resulting array will be nums = [1,1,**_1_** ,**_0_** ,**_0_** ,0].
    - Choose the subarray [1,1,1]. The resulting array will be nums = [_**0**_ ,_**0**_ ,_**0**_ ,0,0,0].
    

**Example 2:**
    
    
    **Input:** nums = [1,3,1,1], k = 2
    **Output:** false
    **Explanation:** It is not possible to make all the array elements equal to 0.
    

**Constraints:**

  * `1 <= k <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: B K's Solution (🔥EASY SOLUTION with 100% BEATS🔥) — [`Solution2772_ApplyOperationsToMakeAllArrayElementsEqualToZero.java`](./Solution2772_ApplyOperationsToMakeAllArrayElementsEqualToZero.java)

#### 📝 Explanation

**Intuition**

At each position i, we track how much we’ve already subtracted (val) due to previous operations. If val exceeds the current value nums[i], it means we have over-subtracted, and the condition fails.
Otherwise, we simulate applying the subtraction to the next k elements by adjusting val accordingly.

**Approach**

1. Use a variable val to track the cumulative subtraction applied to the current element due to previous operations.

2. Iterate through each index i in the array:

    I. If val > nums[i], return false (we subtracted too much earlier).

    II. Subtract val from nums[i] to get the remaining value that still needs to be zeroed out.

    III. Increase val by this new value since we are conceptually performing that many operations starting at index i.

    IV. Once we move past the range of k elements affected by these operations, decrease val by the amount that no longer affects the current position (nums[i - k + 1]).

3. At the end, if val == 0, all elements have been properly reduced to zero, so return true.

**Complexity**

- Time complexity:
**O(n)**

- Space complexity:
**O(1)**

_Explanation source: [original post](https://leetcode.com/problems/apply-operations-to-make-all-array-elements-equal-to-zero/solutions/7306093/)_

```java
import java.util.*;

public class Solution2772_ApplyOperationsToMakeAllArrayElementsEqualToZero {
    public boolean checkArray(int[] nums, int k) {
        int val = 0;
        for(int i = 0; i < nums.length; i++) {
            if(val > nums[i]) return false;
            nums[i] -= val;
            val += nums[i];
            if(i >= k - 1) val -= nums[i - k + 1];
        }
        return val == 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2772_ApplyOperationsToMakeAllArrayElementsEqualToZeroTest.java`](../../../../../../test/java/leetcode/arrays/lc_2772_apply_operations_to_make_all_array_elements_equal_to_zero/java/Solution2772_ApplyOperationsToMakeAllArrayElementsEqualToZeroTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
