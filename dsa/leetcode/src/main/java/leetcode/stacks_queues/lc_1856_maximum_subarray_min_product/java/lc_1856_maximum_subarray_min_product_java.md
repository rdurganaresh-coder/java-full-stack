<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1856 — Maximum Subarray Min-Product

### *Stacks & Queues · Array, Stack, Monotonic Stack, Prefix Sum, Cartesian Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1856** | 🟡 Medium | Array, Stack, Monotonic Stack, Prefix Sum, Cartesian Tree | [`Solution1856_MaximumSubarrayMinProduct.java`](./Solution1856_MaximumSubarrayMinProduct.java) | [Open Problem](https://leetcode.com/problems/maximum-subarray-min-product/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **min-product** of an array is equal to the **minimum value** in the array **multiplied by** the array's **sum**.

  * For example, the array `[3,2,5]` (minimum value is `2`) has a min-product of `2 * (3+2+5) = 2 * 10 = 20`.



Given an array of integers `nums`, return _the**maximum min-product** of any **non-empty subarray** of _`nums`. Since the answer may be large, return it **modulo** `10^9 + 7`.

Note that the min-product should be maximized **before** performing the modulo operation. Testcases are generated such that the maximum min-product **without** modulo will fit in a **64-bit signed integer**.

A **subarray** is a **contiguous** part of an array.

**Example 1:**
    
    
    **Input:** nums = [1,_2,3,2_]
    **Output:** 14
    **Explanation:** The maximum min-product is achieved with the subarray [2,3,2] (minimum value is 2).
    2 * (2+3+2) = 2 * 7 = 14.
    

**Example 2:**
    
    
    **Input:** nums = [2,_3,3_ ,1,2]
    **Output:** 18
    **Explanation:** The maximum min-product is achieved with the subarray [3,3] (minimum value is 3).
    3 * (3+3) = 3 * 6 = 18.
    

**Example 3:**
    
    
    **Input:** nums = [3,1,_5,6,4_ ,2]
    **Output:** 60
    **Explanation:** The maximum min-product is achieved with the subarray [5,6,4] (minimum value is 4).
    4 * (5+6+4) = 4 * 15 = 60.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^7`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution1856_MaximumSubarrayMinProduct.java`](./Solution1856_MaximumSubarrayMinProduct.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

I came up with 3 different solutions for this problem, but they did not work (WA or TLE). I got the intuition that we need a monostack, but somehow it was hard for me to comprehend.

We store elements in a stack `st` in a non-decreasing order. When we need to remove an element `j` from the stack, it means:
- Elements from `j` to `i - 1` are all greater than `j`.
- Elements after the new top of the stack iare all greater than `j`.

Therefore, we can multiply the current element `j` to the sum of all elements between the new top of the stack and `i`. In the example shown on the following picture, you can see that when we remove element `4` from the stack, we sum numbers between `1` (new top of the stack) and `2` (which is `i`).

Finally, we use a partial sum array `dp` to efficiently compute sum between elements `j` and `i`.

**C++**
To make it simple, we will store indexes of elements, as we can get their values from the original array. Note that we remove all remaining elements from the stack when `i = n.size()` in the second loop.

**Java**

_Explanation source: [original post](https://leetcode.com/problems/maximum-subarray-min-product/solutions/1198896/)_

```java
import java.util.*;

public class Solution1856_MaximumSubarrayMinProduct {
    public int maxSumMinProduct(int[] nums) {
        Stack<long[]> stack = new Stack<>(); // index, value
        long[] pre = new long[nums.length];
        pre[0] = nums[0];
        long res = 0, mod = (int) 1e9 + 7;
        for (int i = 1; i < nums.length; i++) {
            pre[i] = pre[i - 1] + nums[i];
        }
        for (int i = 0; i < nums.length; i++) {
            int idx = i;
            while (stack.size() != 0 && nums[i] < stack.peek()[1]) {
                long[] t = stack.pop();
                int start = (int) t[0];
                long value = t[1];
                long sum = pre[i - 1] - ((start - 1) < 0 ? 0 : pre[start - 1]);
                res = Math.max(res, (value * sum));
                idx = start;
            }
            stack.push(new long[] { idx, nums[i] });
        }
        while (stack.size() != 0) {
            long[] t = stack.pop();
            int start = (int) t[0];
            long value = t[1];
            long sum = pre[nums.length - 1] - ((start - 1) < 0 ? 0 : pre[start - 1]);
            res = Math.max(res, (value * sum));
        }
        return (int) ((res + mod) % mod);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1856_MaximumSubarrayMinProductTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1856_maximum_subarray_min_product/java/Solution1856_MaximumSubarrayMinProductTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
