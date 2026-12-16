<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2680 — Maximum OR

### *Bit Manipulation & Math · Array, Greedy, Bit Manipulation, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2680** | 🟡 Medium | Array, Greedy, Bit Manipulation, Prefix Sum | [`Solution2680_MaximumOr.java`](./Solution2680_MaximumOr.java) | [Open Problem](https://leetcode.com/problems/maximum-or/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` of length `n` and an integer `k`. In an operation, you can choose an element and multiply it by `2`.

Return _the maximum possible value of_`nums[0] | nums[1] | ... | nums[n - 1]` _that can be obtained after applying the operation on nums at most_`k` _times_.

Note that `a | b` denotes the **bitwise or** between two integers `a` and `b`.

**Example 1:**
    
    
    **Input:** nums = [12,9], k = 1
    **Output:** 30
    **Explanation:** If we apply the operation to index 1, our new array nums will be equal to [12,18]. Thus, we return the bitwise or of 12 and 18, which is 30.
    

**Example 2:**
    
    
    **Input:** nums = [8,1,2], k = 2
    **Output:** 35
    **Explanation:** If we apply the operation twice on index 0, we yield a new array of [32,1,2]. Thus, we return 32|1|2 = 35.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^9`
  * `1 <= k <= 15`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2680_MaximumOr.java`](./Solution2680_MaximumOr.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The best plan is to double the same number `k` times
this will shift the leftmost bit to left `k` bits.
<br>

**Explanation**

`right[i] = A[i + 1] * A[i + 2] * ... * A[n - 1]`
`left[i] = A[0] * A[1] * ... * A[i - 1]`

So the result for doubling `A[i]` is
`left[i] | A[i] << k | right[i]`.

One pass `A` and return the result.
<br>

**Complexity**

Time `O(n)`
Space `O(n)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/maximum-or/solutions/3520589/)_

```java
import java.util.*;

public class Solution2680_MaximumOr {
    public long maximumOr(int[] nums, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2680_MaximumOrTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2680_maximum_or/java/Solution2680_MaximumOrTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
