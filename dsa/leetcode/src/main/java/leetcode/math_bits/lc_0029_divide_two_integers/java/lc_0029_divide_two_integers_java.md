<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #29 — Divide Two Integers

### *Bit Manipulation & Math · Math, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#29** | 🟡 Medium | Math, Bit Manipulation | [`Solution0029_DivideTwoIntegers.java`](./Solution0029_DivideTwoIntegers.java) | [Open Problem](https://leetcode.com/problems/divide-two-integers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two integers `dividend` and `divisor`, divide two integers **without** using multiplication, division, and mod operator.

The integer division should truncate toward zero, which means losing its fractional part. For example, `8.345` would be truncated to `8`, and `-2.7335` would be truncated to `-2`.

Return _the**quotient** after dividing _`dividend` _by_`divisor`.

**Note:** Assume we are dealing with an environment that could only store integers within the **32-bit** signed integer range: `[−2^31, 2^31 − 1]`. For this problem, if the quotient is **strictly greater than** `2^31 - 1`, then return `2^31 - 1`, and if the quotient is **strictly less than** `-2^31`, then return `-2^31`.

**Example 1:**
    
    
    **Input:** dividend = 10, divisor = 3
    **Output:** 3
    **Explanation:** 10/3 = 3.33333.. which is truncated to 3.
    

**Example 2:**
    
    
    **Input:** dividend = 7, divisor = -3
    **Output:** -2
    **Explanation:** 7/-3 = -2.33333.. which is truncated to -2.
    

**Constraints:**

  * `-2^31 <= dividend, divisor <= 2^31 - 1`
  * `divisor != 0`

---

## ☕ Java Solutions

### 💡 Approach 1: ✅Simple 1ms Solution | Learn from Explanation | Java/C++/Python ♥ | — [`Solution0029_DivideTwoIntegers.java`](./Solution0029_DivideTwoIntegers.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
*We optimize the process using bitwise shifting (<<), which allows us to subtract large multiples of the divisor at once, making the approach much faster (O(log N) time).*

<!-- Describe your approach to solving the problem. -->
**Approach**

1. **Handle Edge Cases**
   - If `dividend == divisor`, return `1` immediately.
   - If `dividend == Integer.MIN_VALUE` and `divisor == -1`, return `Integer.MAX_VALUE` to prevent overflow.
   - If `divisor == 1`, return `dividend` directly.

2. **Determine Sign of the Result**
   - Use XOR (`^`) to determine whether the result should be **positive** or **negative**:

   - Convert `dividend` and `divisor` to **positive** values using `Math.abs()` but store them as `long` to prevent overflow.

3. **Bitwise Division Using Left Shift (`<<`)**
   - Instead of repeatedly subtracting `divisor` from `dividend`, **double the divisor** at each step using left shifts (`d << p`).
   - Find the largest power of `2^p` where `divisor * 2^p` is still ≤ `dividend`.
   - Subtract `divisor * 2^p` from `dividend` and add `2^p` to the quotient.

4. **Return the Final Quotient**
   - Multiply the result by `sign`.
   - Clamp the result within **32-bit integer range** (`[-2³¹, 2³¹ - 1]`).

**Time complexity**

<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- The divisor doubles each iteration, reducing n in O(log N) steps.
- The inner loop finds p in O(log N) time.
- Thus, overall complexity is O(log² N) (can be improved to O(log N) with a better power calculation strategy).

**Space complexity**

<!-- Add your space complexity here, e.g. $$O(n)$$ -->
- O(1) as only a few extra integer variables are used.

_Explanation source: [original post](https://leetcode.com/problems/divide-two-integers/solutions/6539835/)_

```java
import java.util.*;

public class Solution0029_DivideTwoIntegers {
    public int divide(int dividend, int divisor) {
        if(dividend == divisor) return 1;
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }
        if(divisor == 1) return dividend;
        if(dividend == -1) return -dividend;
        int sign = 1;
        if(dividend>0 && divisor<0) sign = -1;
        if(dividend<0 && divisor>0) sign = -1;

        long n = Math.abs((long)dividend);
        long d = Math.abs((long)divisor);
        int ans = 0;
        while(n>=d)
        {
            int p = 0;
            while(n >= d<<p)
            p++;

            p--;
            n -= d<<p;
            ans += 1<<p;
        }
        if(ans>=Math.pow(2,31) && sign==1) return Integer.MAX_VALUE;
        if(ans>=Math.pow(2,31) && sign==-1) return Integer.MIN_VALUE;

        return ans*sign;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0029_DivideTwoIntegersTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0029_divide_two_integers/java/Solution0029_DivideTwoIntegersTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
