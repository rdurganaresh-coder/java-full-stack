<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2448 — Minimum Cost to Make Array Equal

### *Binary Search · Array, Binary Search, Greedy, Sorting, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2448** | 🔴 Hard | Array, Binary Search, Greedy, Sorting, Prefix Sum | [`Solution2448_MinimumCostToMakeArrayEqual.java`](./Solution2448_MinimumCostToMakeArrayEqual.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-to-make-array-equal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **0-indexed** arrays `nums` and `cost` consisting each of `n` **positive** integers.

You can do the following operation **any** number of times:

  * Increase or decrease **any** element of the array `nums` by `1`.



The cost of doing one operation on the `i^th` element is `cost[i]`.

Return _the**minimum** total cost such that all the elements of the array _`nums` _become**equal**_.

**Example 1:**
    
    
    **Input:** nums = [1,3,5,2], cost = [2,3,1,14]
    **Output:** 8
    **Explanation:** We can make all the elements equal to 2 in the following way:
    - Increase the 0^th element one time. The cost is 2.
    - Decrease the 1^st element one time. The cost is 3.
    - Decrease the 2^nd element three times. The cost is 1 + 1 + 1 = 3.
    The total cost is 2 + 3 + 3 = 8.
    It can be shown that we cannot make the array equal with a smaller cost.
    

**Example 2:**
    
    
    **Input:** nums = [2,2,2,2,2], cost = [4,2,8,1,3]
    **Output:** 0
    **Explanation:** All the elements are already equal, so no operations are needed.
    

**Constraints:**

  * `n == nums.length == cost.length`
  * `1 <= n <= 10^5`
  * `1 <= nums[i], cost[i] <= 10^6`
  * Test cases are generated in a way that the output doesn't exceed 2^53-1

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2448_MinimumCostToMakeArrayEqual.java`](./Solution2448_MinimumCostToMakeArrayEqual.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

Assume the final equal values are `x`
the total cost function `y = f(x)` is a **convex function**
on the range of `[min(A), max(A)]`.

To find the minimum value of `f(x)`,
we can binary search `x` by comparing `f(mid)` and `f(mid + 1)`.

If `f(mid) <= f(mid + 1)`,
the minimum `f(x)` is on the left of `mid`,
where `x <= mid`

If `f(mid) >= f(mid + 1)`,
the minimum `f(x)` is on the right of `mid + 1`,
where `x >= mid`.

Repeatly doing this while `left < right`,
until we find the minimum value and return it.

This method is known as trinary search,
if we check `f(mid1)` and `f(mid2)`.
<br>

**Complexity**

Time `O(nlog(a))`, where a is the range of `A[i]`
Space `O(1)`
<br>

**Java**
By @nitwmanish

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-make-array-equal/solutions/2734162/)_

```java
import java.util.*;

public class Solution2448_MinimumCostToMakeArrayEqual {
    public long minCost(int[] nums, int[] cost) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2448_MinimumCostToMakeArrayEqualTest.java`](../../../../../../test/java/leetcode/binary_search/lc_2448_minimum_cost_to_make_array_equal/java/Solution2448_MinimumCostToMakeArrayEqualTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
