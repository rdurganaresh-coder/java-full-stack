<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2180 — Count Integers With Even Digit Sum

### *Bit Manipulation & Math · Math, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2180** | 🟢 Easy | Math, Simulation | [`Solution2180_CountIntegersWithEvenDigitSum.java`](./Solution2180_CountIntegersWithEvenDigitSum.java) | [Open Problem](https://leetcode.com/problems/count-integers-with-even-digit-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a positive integer `num`, return _the number of positive integers**less than or equal to**_ `num` _whose digit sums are**even**_.

The **digit sum** of a positive integer is the sum of all its digits.

**Example 1:**
    
    
    **Input:** num = 4
    **Output:** 2
    **Explanation:**
    The only integers less than or equal to 4 whose digit sums are even are 2 and 4.    
    

**Example 2:**
    
    
    **Input:** num = 30
    **Output:** 14
    **Explanation:**
    The 14 integers less than or equal to 30 whose digit sums are even are
    2, 4, 6, 8, 11, 13, 15, 17, 19, 20, 22, 24, 26, and 28.
    

**Constraints:**

  * `1 <= num <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Count Integers With Even Digit Sum — Clear Logic Explained — [`Solution2180_CountIntegersWithEvenDigitSum.java`](./Solution2180_CountIntegersWithEvenDigitSum.java)

#### 📝 Explanation

We want to count:

👉 How many numbers from 1 to num have an even digit sum.

Example:
14 → 1+4 = 5 (odd)
22 → 2+2 = 4 (even)

⭐ Main Idea

From 1 to any number num, the digit-sum parity (even or odd) is almost always 50–50.

This means:

About half of the numbers have even digit sum

About half have odd digit sum

So normally, the answer is close to:

num / 2

⭐ Small Twist

We must check the digit sum of num itself.

👉 Case 1: If digit sum of num is even

Then the range 1 to num contains slightly more even-digit-sum numbers.

So answer =

num / 2

👉 Case 2: If digit sum of num is odd

Then the range has slightly fewer even-digit-sum numbers.

So answer =

(num - 1) / 2

⭐ Why does this happen?

If you look at small numbers:

Number	Digit Sum	Parity
1	1	Odd
2	2	Even
3	3	Odd
4	4	Even

It keeps alternating like this.

Even though the pattern shifts slightly when a carry happens (like 9 → 10), overall the count of even and odd digit-sum numbers becomes almost equal.

The only difference comes from whether the last number num has an even digit sum or odd one.

🎯 Final Formula

Let S = digit sum of num:

If S is even → answer = num / 2
If S is odd  → answer = (num - 1) / 2

This is O(1) — very fast.

_Explanation source: [original post](https://leetcode.com/problems/count-integers-with-even-digit-sum/solutions/7395631/)_

```java
import java.util.*;

public class Solution2180_CountIntegersWithEvenDigitSum {

    // Function to calculate the digit sum of a number
    private int digitSum(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;  // take last digit
            n /= 10;        // remove last digit
        }
        return sum;
    }

    public int countEven(int num) {

        // Step 1: find digit sum of the last number (num)
        int sum = digitSum(num);

        // Step 2: Apply formula
        // If digit sum is even → answer = num / 2
        // If digit sum is odd  → answer = (num - 1) / 2
        if (sum % 2 == 0) {
            return num / 2;
        } else {
            return (num - 1) / 2;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2180_CountIntegersWithEvenDigitSumTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2180_count_integers_with_even_digit_sum/java/Solution2180_CountIntegersWithEvenDigitSumTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
