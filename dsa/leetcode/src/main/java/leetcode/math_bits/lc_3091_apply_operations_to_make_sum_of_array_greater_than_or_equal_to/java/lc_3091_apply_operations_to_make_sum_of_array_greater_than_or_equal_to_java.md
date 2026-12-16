<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3091 — Apply Operations to Make Sum of Array Greater Than or Equal to k

### *Bit Manipulation & Math · Math, Greedy, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3091** | 🟡 Medium | Math, Greedy, Enumeration | [`Solution3091_ApplyOperationsToMakeSumOfArrayGreaterThanOrEqualToK.java`](./Solution3091_ApplyOperationsToMakeSumOfArrayGreaterThanOrEqualToK.java) | [Open Problem](https://leetcode.com/problems/apply-operations-to-make-sum-of-array-greater-than-or-equal-to-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **positive** integer `k`. Initially, you have an array `nums = [1]`.

You can perform **any** of the following operations on the array **any** number of times (**possibly zero**):

  * Choose any element in the array and **increase** its value by `1`.
  * Duplicate any element in the array and add it to the end of the array.



Return _the**minimum** number of operations required to make the **sum** of elements of the final array greater than or equal to _`k`.

**Example 1:**

**Input:** k = 11

**Output:** 5

**Explanation:**

We can do the following operations on the array `nums = [1]`:

  * Increase the element by `1` three times. The resulting array is `nums = [4]`.
  * Duplicate the element two times. The resulting array is `nums = [4,4,4]`.



The sum of the final array is `4 + 4 + 4 = 12` which is greater than or equal to `k = 11`.  
The total number of operations performed is `3 + 2 = 5`.

**Example 2:**

**Input:** k = 1

**Output:** 0

**Explanation:**

The sum of the original array is already greater than or equal to `1`, so no operations are needed.

**Constraints:**

  * `1 <= k <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3091_ApplyOperationsToMakeSumOfArrayGreaterThanOrEqualToK.java`](./Solution3091_ApplyOperationsToMakeSumOfArrayGreaterThanOrEqualToK.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

We will increment `a` times to `a + 1`,
and then copy `b` timees to sum,
so that `(a + 1) * (b + 1) >= k`.

So the question is:
Find `min(a + b)`, so that `(a + 1) * (b + 1) >= k`.
<br>

**Intuition 2**

For same value of `a + b`,
to make `ab` biggest,
we need to make `a == b`.
So if `a == b`, `(b + 1) * (b + 1)  >= k`
So if `a == b + 1`, `a * (a + 1)  >= k`.
<br>

**Explanation**

`int a = sqrt(k)`.
if `a * a == k`, then return `a + a - 2`
if `a * (a + 1) >= k`, then return `a + a - 1`
if `(a + 1) * (a + 1) >= k`, then return `a + a`
<br>

**Explanation 2**

`b = ceil(k / a)`
with interger division:, `b = (k - 1) / a + 1`
then we return `a + b - 2`
<br>

**Complexity**

Time `O(sqrt)`
Space `O(sqrt)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/apply-operations-to-make-sum-of-array-greater-than-or-equal-to-k/solutions/4916808/)_

```java
import java.util.*;

public class Solution3091_ApplyOperationsToMakeSumOfArrayGreaterThanOrEqualToK {
    public int minOperations(int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3091_ApplyOperationsToMakeSumOfArrayGreaterThanOrEqualToKTest.java`](../../../../../../test/java/leetcode/math_bits/lc_3091_apply_operations_to_make_sum_of_array_greater_than_or_equal_to/java/Solution3091_ApplyOperationsToMakeSumOfArrayGreaterThanOrEqualToKTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
