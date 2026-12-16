<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2439 — Minimize Maximum of Array

### *Dynamic Programming · Array, Binary Search, Dynamic Programming, Greedy, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2439** | 🟡 Medium | Array, Binary Search, Dynamic Programming, Greedy, Prefix Sum | [`Solution2439_MinimizeMaximumOfArray.java`](./Solution2439_MinimizeMaximumOfArray.java) | [Open Problem](https://leetcode.com/problems/minimize-maximum-of-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array `nums` comprising of `n` non-negative integers.

In one operation, you must:

  * Choose an integer `i` such that `1 <= i < n` and `nums[i] > 0`.
  * Decrease `nums[i]` by 1.
  * Increase `nums[i - 1]` by 1.



Return _the**minimum** possible value of the **maximum** integer of _`nums` _after performing**any** number of operations_.

**Example 1:**
    
    
    **Input:** nums = [3,7,1,6]
    **Output:** 5
    **Explanation:**
    One set of optimal operations is as follows:
    1. Choose i = 1, and nums becomes [4,6,1,6].
    2. Choose i = 3, and nums becomes [4,6,2,5].
    3. Choose i = 1, and nums becomes [5,5,2,5].
    The maximum integer of nums is 5. It can be shown that the maximum number cannot be less than 5.
    Therefore, we return 5.
    

**Example 2:**
    
    
    **Input:** nums = [10,1]
    **Output:** 10
    **Explanation:**
    It is optimal to leave nums as is, and since 10 is the maximum value, we return 10.
    

**Constraints:**

  * `n == nums.length`
  * `2 <= n <= 10^5`
  * `0 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2439_MinimizeMaximumOfArray.java`](./Solution2439_MinimizeMaximumOfArray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

In one operation:
decrease A[i] by 1.
increase A[i - 1] by 1.

We actully move the value of A[i] to A[i - 1] by 1,
the sum won\'t change.

If `A[i] < A[i + 1]`,
then we can repeatly do the operations,
until `A[i] >= A[i+1]`.
So finally the array `A` will become decrescent order.
<br>

**Explanation**

We calculate the prefix sum arrray and their average.
The average is the lower bound of the result,
and it\'s reachable lower bound by the process in intuition,
so this average is the result.
<br>

**Calculate average**

We need to calculate the ceil integer of the average,
For example `7 = 3 + 2 + 2`,
the ceil average is `3`.

The ceil average with `sum` of `i + 1` number:
`ceil(double(sum) / (i + 1))`

We can also do integer division:
`(sum + i) / (i + 1)`
<br>

**Complexity**

Time `O(n)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/minimize-maximum-of-array/solutions/2706521/)_

```java
import java.util.*;

public class Solution2439_MinimizeMaximumOfArray {
    public int minimizeArrayValue(int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2439_MinimizeMaximumOfArrayTest.java`](../../../../../../test/java/leetcode/dp/lc_2439_minimize_maximum_of_array/java/Solution2439_MinimizeMaximumOfArrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
