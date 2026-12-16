<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3099 — Harshad Number

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3099** | 🟢 Easy | Math | [`Solution3099_HarshadNumber.java`](./Solution3099_HarshadNumber.java) | [Open Problem](https://leetcode.com/problems/harshad-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

An integer divisible by the **sum** of its digits is said to be a **Harshad** number. You are given an integer `x`. Return _the sum of the digits_ of __`x` __ if __`x` __ is a **Harshad** number, otherwise, return __`-1` _._

**Example 1:**

**Input:** x = 18

**Output:** 9

**Explanation:**

The sum of digits of `x` is `9`. `18` is divisible by `9`. So `18` is a Harshad number and the answer is `9`.

**Example 2:**

**Input:** x = 23

**Output:** -1

**Explanation:**

The sum of digits of `x` is `5`. `23` is not divisible by `5`. So `23` is not a Harshad number and the answer is `-1`.

**Constraints:**

  * `1 <= x <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: 😼 String vs Digit Math — [`Solution3099_HarshadNumber.java`](./Solution3099_HarshadNumber.java)

#### 📝 Explanation

**1 String Conversion**

The most direct way to get at each digit is to turn `x` into a string and walk over its characters. Subtracting `'0'` from a digit character gives its numeric value. Once we have the digit sum, we check whether `x` is divisible by it.

- **Time Complexity:** $O(\log_{10} x)$, one step per digit
- **Space Complexity:** $O(\log_{10} x)$ for the string

**Idea 1**

We don't need a string to read digits. `x % 10` gives the last digit, and `x / 10` (integer division) drops it. Repeat until nothing is left:

We loop on a copy `c`, because we still need the original `x` for the divisibility check.

**2 Digit Extraction Loop**

_Note: The `x <= 9` early return is only a shortcut. Without it the loop produces the same result, since a single digit number is its own digit sum._

- **Time Complexity:** $O(\log_{10} x)$
- **Space Complexity:** $O(1)$

**Idea 2**

The constraints say $1 \le x \le 100$, so `x` has at most 3 digits. Instead of looping, we can read all three positions directly:

$$
\text{sum} = \left\lfloor \frac{x}{100} \right\rfloor + \left( \left\lfloor \frac{x}{10} \right\rfloor \bmod 10 \right) + (x \bmod 10)
$$

If `x` has fewer digits, the missing positions are simply $0$, so no special cases are needed.

_Note: It is tempting to use `x / 10 + x % 10`, since almost every input has at most 2 digits. This breaks for `x = 100`: it computes $10 + 0 = 10$, while the real digit sum is $1$._

**3 Constraint Unrolled Math**

- **Time Complexity:** $O(1)$
- **Space Complexity:** $O(1)$

---

**Please Upvote**

_It helps a lot_

_Explanation source: [original post](https://leetcode.com/problems/harshad-number/solutions/8620474/)_

```java
import java.util.*;

public class Solution3099_HarshadNumber {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        // Intuition: read every digit as a char and add it up
        String s = String.valueOf(x);
        int sum = 0;
        for (char c : s.toCharArray()) {
            sum += c - '0';
        }
        return x % sum == 0 ? sum : -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3099_HarshadNumberTest.java`](../../../../../../test/java/leetcode/math_bits/lc_3099_harshad_number/java/Solution3099_HarshadNumberTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
