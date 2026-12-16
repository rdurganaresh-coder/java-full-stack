<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2571 — Minimum Operations to Reduce an Integer to 0

### *Dynamic Programming · Dynamic Programming, Greedy, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2571** | 🟡 Medium | Dynamic Programming, Greedy, Bit Manipulation | [`Solution2571_MinimumOperationsToReduceAnIntegerTo0.java`](./Solution2571_MinimumOperationsToReduceAnIntegerTo0.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-reduce-an-integer-to-0/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a positive integer `n`, you can do the following operation **any** number of times:

  * Add or subtract a **power** of `2` from `n`.



Return _the**minimum** number of operations to make _`n` _equal to_`0`.

A number `x` is power of `2` if `x == 2^i` where `i >= 0` _._

**Example 1:**
    
    
    **Input:** n = 39
    **Output:** 3
    **Explanation:** We can do the following operations:
    - Add 2^0 = 1 to n, so now n = 40.
    - Subtract 2^3 = 8 from n, so now n = 32.
    - Subtract 2^5 = 32 from n, so now n = 0.
    It can be shown that 3 is the minimum number of operations we need to make n equal to 0.
    

**Example 2:**
    
    
    **Input:** n = 54
    **Output:** 3
    **Explanation:** We can do the following operations:
    - Add 2^1 = 2 to n, so now n = 56.
    - Add 2^3 = 8 to n, so now n = 64.
    - Subtract 2^6 = 64 from n, so now n = 0.
    So the minimum number of operations is 3.
    

**Constraints:**

  * `1 <= n <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2571_MinimumOperationsToReduceAnIntegerTo0.java`](./Solution2571_MinimumOperationsToReduceAnIntegerTo0.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Take a look at the binary of `n`:

If there is an alone `1`, like ..00001,
it takes at leat one operation to remove.
and we can remove it in one operation.
So we do `res++` and `n >>= 2`,
remove two last bits.

If there are multiple `1`s, like ..0000111,
we can\'t remove them in one single operation,
so it takes at least two operation to remove,
For example of `..0000111`
we can add `1` and then remove `1000`.
So we do `n++` and remove the last bit `0`.
<br>

**Explanation**

By this stratagy in intuition,
we only need to take care of the the continuous `1` in binary of `n`.
If it\'s single `1`, `res += 1`
If it\'s multiple `1`s, `res += 2`
<br>

**Complexity**

Time `O(logn)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

<br>

**Solution 2: One Line**

Reference: https://oeis.org/A007302

Here is a trick to transform multiplt 1s:

**For case of single 1: 01**
n           = 01,
n * 2       = 10,
n * 3       = 11,
n ^ (n * 3) = 10,

**For case multiple 1s: ..0011...1**
n           = 0011111,
n * 2       = 0111110,
n * 3       = 1011101,
n ^ (n * 3) = 1000010,

All `0011..1` turns into two `1`s.

**For case multiple 1s with some single 0 in the middle**
n           = 0011101011,
n * 2       = 0111010110,
n * 3       = 1011000001,
n ^ (n * 3) = 1000101010,

Still turns into two 1s on both side,
and the single 0s in the middle will turn into 1s.

So to conclude,
We just need to count bits of `n ^ (n * 3)`.

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-reduce-an-integer-to-0/solutions/3203994/)_

```java
import java.util.*;

public class Solution2571_MinimumOperationsToReduceAnIntegerTo0 {
    public int minOperations(int n) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2571_MinimumOperationsToReduceAnIntegerTo0Test.java`](../../../../../../test/java/leetcode/dp/lc_2571_minimum_operations_to_reduce_an_integer_to_0/java/Solution2571_MinimumOperationsToReduceAnIntegerTo0Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
