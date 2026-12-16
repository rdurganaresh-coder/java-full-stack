<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2413 — Smallest Even Multiple

### *Bit Manipulation & Math · Math, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2413** | 🟢 Easy | Math, Number Theory | [`Solution2413_SmallestEvenMultiple_Approach1.java`](./Solution2413_SmallestEvenMultiple_Approach1.java) · [`Solution2413_SmallestEvenMultiple_Approach2.java`](./Solution2413_SmallestEvenMultiple_Approach2.java) | [Open Problem](https://leetcode.com/problems/smallest-even-multiple/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **positive** integer `n`, return _the smallest positive integer that is a multiple of**both** _`2` _and_`n`. 

**Example 1:**
    
    
    **Input:** n = 5
    **Output:** 10
    **Explanation:** The smallest multiple of both 5 and 2 is 10.
    

**Example 2:**
    
    
    **Input:** n = 6
    **Output:** 6
    **Explanation:** The smallest multiple of both 6 and 2 is 6. Note that a number is a multiple of itself.
    

**Constraints:**

  * `1 <= n <= 150`

---

## ☕ Java Solutions

### 💡 Approach 1: Simple Modulo Check | O(1) | Java — [`Solution2413_SmallestEvenMultiple_Approach1.java`](./Solution2413_SmallestEvenMultiple_Approach1.java)

#### 📝 Explanation

**Intuition**

We need to find the smallest positive number that is both a multiple of `n` and even.

There are only two cases:

- If `n` is already even, then `n` itself is an even multiple of `n`, so it is the smallest possible answer.
- If `n` is odd, `n` is not even. The next multiple of `n` is `2 * n`, which is always even and is therefore the smallest even multiple.

So, we only need to check whether `n` is divisible by `2`.

**Approach**

1. Use `n % 2` to determine whether `n` is even or odd.
2. If `n % 2 == 0`, return `n` because `n` is already the smallest even multiple.
3. Otherwise, return `n * 2`, which is the first even multiple of `n`.
4. The ternary operator is used to perform this check in a single statement.

**Complexity**

- Time complexity:
$$O(1)$$

- Space complexity:
$$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/smallest-even-multiple/solutions/8533091/)_

```java
import java.util.*;

public class Solution2413_SmallestEvenMultiple_Approach1 {
    public int smallestEvenMultiple(int n) {
        return n%2==0 ? n : n*2;
    }
}
```

### 💡 Approach 2: Clean & Simple ✅ | Easy Explanation 🧠 | Beats 100% 🔥 | Efficient ⚡ — [`Solution2413_SmallestEvenMultiple_Approach2.java`](./Solution2413_SmallestEvenMultiple_Approach2.java)

#### 📝 Explanation

**Intuition**

This problem asks us to find the smallest positive integer that is both even and a multiple of n. If n is already even, then n itself is the answer since it's both even and a multiple of itself. If n is odd, we need to find the smallest even multiple, which is 2n (since multiplying an odd number by 2 gives the first even multiple).

**Approach**

We'll use a parity-based decision strategy:
1. **Parity check**: Determine if n is even or odd using modulo operation
2. **Even case**: If n is even, return n directly (it's already even and a multiple of itself)
3. **Odd case**: If n is odd, return 2n (the first even multiple of an odd number)
4. **Mathematical insight**: For odd numbers, 2n is always the smallest even multiple
5. **Efficient calculation**: No iteration needed, just conditional multiplication

This approach leverages the mathematical property that even numbers are their own smallest even multiple, while odd numbers need to be doubled.

**Complexity**

- Time complexity: $$O(1)$$
  We perform only constant-time operations: modulo check and potential multiplication.

- Space complexity: $$O(1)$$
  We use only constant extra space for the calculation.

_Explanation source: [original post](https://leetcode.com/problems/smallest-even-multiple/solutions/7227581/)_

```java
import java.util.*;

public class Solution2413_SmallestEvenMultiple_Approach2 {
    public int smallestEvenMultiple(int n) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2413_SmallestEvenMultiple_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2413_smallest_even_multiple/java/Solution2413_SmallestEvenMultiple_Approach1Test.java)
- [`Solution2413_SmallestEvenMultiple_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2413_smallest_even_multiple/java/Solution2413_SmallestEvenMultiple_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
