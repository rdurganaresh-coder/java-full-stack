<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2595 — Number of Even and Odd Bits

### *Bit Manipulation & Math · Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2595** | 🟢 Easy | Bit Manipulation | [`Solution2595_NumberOfEvenAndOddBits.java`](./Solution2595_NumberOfEvenAndOddBits.java) | [Open Problem](https://leetcode.com/problems/number-of-even-and-odd-bits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **positive** integer `n`.

Let `even` denote the number of even indices in the binary representation of `n` with value 1.

Let `odd` denote the number of odd indices in the binary representation of `n` with value 1.

Note that bits are indexed from **right to left** in the binary representation of a number.

Return the array `[even, odd]`.

**Example 1:**

**Input:** n = 50

**Output:** [1,2]

**Explanation:**

The binary representation of 50 is `110010`.

It contains 1 on indices 1, 4, and 5.

**Example 2:**

**Input:** n = 2

**Output:** [0,1]

**Explanation:**

The binary representation of 2 is `10`.

It contains 1 only on index 1.

**Constraints:**

  * `1 <= n <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2595_NumberOfEvenAndOddBits.java`](./Solution2595_NumberOfEvenAndOddBits.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

We can count each bit, which would make sense if we have a stream of bits.

For an integer, we can just mask old and even bits (using bitwise AND), and use `popcount` to count remaining bits.

**Java**

**C++**

**Python 3**

_Explanation source: [original post](https://leetcode.com/problems/number-of-even-and-odd-bits/solutions/3314042/)_

```java
import java.util.*;

public class Solution2595_NumberOfEvenAndOddBits {
    public int[] evenOddBit(int n) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2595_NumberOfEvenAndOddBitsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2595_number_of_even_and_odd_bits/java/Solution2595_NumberOfEvenAndOddBitsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
