<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #166 — Fraction to Recurring Decimal

### *Bit Manipulation & Math · Hash Table, Math, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#166** | 🟡 Medium | Hash Table, Math, String | [`Solution0166_FractionToRecurringDecimal_Approach1.java`](./Solution0166_FractionToRecurringDecimal_Approach1.java) · [`Solution0166_FractionToRecurringDecimal_Approach2.java`](./Solution0166_FractionToRecurringDecimal_Approach2.java) | [Open Problem](https://leetcode.com/problems/fraction-to-recurring-decimal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two integers representing the `numerator` and `denominator` of a fraction, return _the fraction in string format_.

If the fractional part is repeating, enclose the repeating part in parentheses

If multiple answers are possible, return **any of them**.

It is **guaranteed** that the length of the answer string is less than `10^4` for all the given inputs.

**Note** that if the fraction can be represented as a _finite length string_ , you **must** return it.

**Example 1:**
    
    
    **Input:** numerator = 1, denominator = 2
    **Output:** "0.5"
    

**Example 2:**
    
    
    **Input:** numerator = 2, denominator = 1
    **Output:** "2"
    

**Example 3:**
    
    
    **Input:** numerator = 4, denominator = 333
    **Output:** "0.(012)"
    

**Constraints:**

  * `-2^31 <= numerator, denominator <= 2^31 - 1`
  * `denominator != 0`

---

## ☕ Java Solutions

### 💡 Approach 1: 🌟 Beats 100.00% 👏 || Easy and Step-by-Step Breakdown 💯🔥 — [`Solution0166_FractionToRecurringDecimal_Approach1.java`](./Solution0166_FractionToRecurringDecimal_Approach1.java)

#### 📝 Explanation

**Daily LeetCode Solutions + Explanation : [join now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

1. If numerator is `0` return `"0"`.
2. Determine the sign of the result. If numerator and denominator have different signs, the result is negative.
3. Work with absolute values (use 64-bit / BigInt when needed to avoid overflow).
4. Compute integer part = `abs(numerator) / abs(denominator)` and the initial remainder = `abs(numerator) % abs(denominator)`.
5. If remainder is `0`, return integer part (with sign).
6. Otherwise append `.` and simulate long division: multiply remainder by 10, compute next digit = remainder / denominator, update remainder = remainder % denominator. Before generating a digit for a remainder, record the position (index) where this remainder first appears. If a remainder repeats, insert `(` at its first position and append `)` at the end — then stop.
7. Return the built string.

---

_Explanation source: [original post](https://leetcode.com/problems/fraction-to-recurring-decimal/solutions/7218742/)_

```java
import java.util.*;

public class Solution0166_FractionToRecurringDecimal_Approach1 {
    public String fractionToDecimal(int numerator, int denominator) {
        if (numerator == 0) return "0";

        StringBuilder res = new StringBuilder();
        if ((numerator < 0) ^ (denominator < 0)) res.append('-');

        long n = Math.abs((long) numerator);
        long d = Math.abs((long) denominator);

        res.append(n / d);
        long rem = n % d;
        if (rem == 0) return res.toString();

        res.append('.');
        Map<Long, Integer> seen = new HashMap<>();

        while (rem != 0) {
            if (seen.containsKey(rem)) {
                int pos = seen.get(rem);
                res.insert(pos, "(");
                res.append(')');
                break;
            }
            seen.put(rem, res.length());
            rem *= 10;
            res.append(rem / d);
            rem = rem % d;
        }
        return res.toString();
    }
}
```

### 💡 Approach 2: Simple approach | Beats 100% || JAVA,C++,PYTHON — [`Solution0166_FractionToRecurringDecimal_Approach2.java`](./Solution0166_FractionToRecurringDecimal_Approach2.java)

#### 📝 Explanation

**Intuition**

We need to convert a fraction `numerator / denominator` into a decimal string.
The tricky part is detecting repeating decimals and enclosing the repeating part in parentheses.

---

**Approach**

1. Handle the **sign** separately.
   - Result is negative if one of `numerator`, `denominator` is negative.
2. Work with **absolute values** (cast to `long` to avoid overflow).
3. Compute the **integer part** using division.
   - If perfectly divisible → return integer as string.
4. Otherwise, process the **fractional part**:
   - Use a **map** to store each `remainder` and the index where its quotient digit was placed in the string.
   - Multiply remainder by `10` each step, append quotient digit.
   - If the same remainder repeats → we found a **cycle**. Insert `"("` at stored index, append `")"` at the end.
5. Return the constructed string.

---

**Complexity**

- **Time Complexity:** `O(n)` where `n` is the length of the repeating cycle (at most denominator size).
- **Space Complexity:** `O(n)` for the remainder map.

---

_Explanation source: [original post](https://leetcode.com/problems/fraction-to-recurring-decimal/solutions/7219090/)_

```java
import java.util.*;

public class Solution0166_FractionToRecurringDecimal_Approach2 {
    public String fractionToDecimal(int numerator, int denominator) {
        if (numerator == 0) return "0";

        StringBuilder result = new StringBuilder();
        // Handle sign
        if ((numerator < 0) ^ (denominator < 0)) result.append("-");

        long num = Math.abs((long) numerator);
        long den = Math.abs((long) denominator);

        // Integer part
        result.append(num / den);
        long remainder = num % den;
        if (remainder == 0) return result.toString();

        // Fractional part
        result.append(".");
        Map<Long, Integer> map = new HashMap<>();
        while (remainder != 0) {
            if (map.containsKey(remainder)) {
                int idx = map.get(remainder);
                result.insert(idx, "(");
                result.append(")");
                return result.toString();
            }
            map.put(remainder, result.length());
            remainder *= 10;
            result.append(remainder / den);
            remainder %= den;
        }
        return result.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0166_FractionToRecurringDecimal_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0166_fraction_to_recurring_decimal/java/Solution0166_FractionToRecurringDecimal_Approach1Test.java)
- [`Solution0166_FractionToRecurringDecimal_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0166_fraction_to_recurring_decimal/java/Solution0166_FractionToRecurringDecimal_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
