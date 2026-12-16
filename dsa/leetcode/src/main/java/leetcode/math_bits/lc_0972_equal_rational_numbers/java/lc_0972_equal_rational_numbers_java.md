<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #972 — Equal Rational Numbers

### *Bit Manipulation & Math · Math, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#972** | 🔴 Hard | Math, String | [`Solution0972_EqualRationalNumbers_Approach1.java`](./Solution0972_EqualRationalNumbers_Approach1.java) · [`Solution0972_EqualRationalNumbers_Approach2.java`](./Solution0972_EqualRationalNumbers_Approach2.java) | [Open Problem](https://leetcode.com/problems/equal-rational-numbers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two strings `s` and `t`, each of which represents a non-negative rational number, return `true` if and only if they represent the same number. The strings may use parentheses to denote the repeating part of the rational number.

A **rational number** can be represented using up to three parts: `<IntegerPart>`, `<NonRepeatingPart>`, and a `<RepeatingPart>`. The number will be represented in one of the following three ways:

  * `<IntegerPart>`
    * For example, `12`, `0`, and `123`.
  * `<IntegerPart>**<.>**<NonRepeatingPart>`
    * For example, `0.5`, `1.`, `2.12`, and `123.0001`.
  * `<IntegerPart>**<.>**<NonRepeatingPart>**<(>**<RepeatingPart>**<)>**`
    * For example, `0.1(6)`, `1.(9)`, `123.00(1212)`.



The repeating portion of a decimal expansion is conventionally denoted within a pair of round brackets. For example:

  * `1/6 = 0.16666666... = 0.1(6) = 0.1666(6) = 0.166(66)`.



**Example 1:**
    
    
    **Input:** s = "0.(52)", t = "0.5(25)"
    **Output:** true
    **Explanation:** Because "0.(52)" represents 0.52525252..., and "0.5(25)" represents 0.52525252525..... , the strings represent the same number.
    

**Example 2:**
    
    
    **Input:** s = "0.1666(6)", t = "0.166(66)"
    **Output:** true
    

**Example 3:**
    
    
    **Input:** s = "0.9(9)", t = "1."
    **Output:** true
    **Explanation:** "0.9(9)" represents 0.999999999... repeated forever, which equals 1.  [[See this link for an explanation.](https://en.wikipedia.org/wiki/0.999...)]
    "1." represents the number 1, which is formed correctly: (IntegerPart) = "1" and (NonRepeatingPart) = "".
    

**Constraints:**

  * Each part consists only of digits.
  * The `<IntegerPart>` does not have leading zeros (except for the zero itself).
  * `1 <= <IntegerPart>.length <= 4`
  * `0 <= <NonRepeatingPart>.length <= 4`
  * `1 <= <RepeatingPart>.length <= 4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0972_EqualRationalNumbers_Approach1.java`](./Solution0972_EqualRationalNumbers_Approach1.java)

```java
import java.util.*;

public class Solution0972_EqualRationalNumbers_Approach1 {
    public boolean isRationalEqual(String S, String T) {
        Fraction f1 = convert(S);
        Fraction f2 = convert(T);
        return f1.n == f2.n && f1.d == f2.d;
    }

    public Fraction convert(String S) {
        int state = 0; //whole, decimal, repeating
        Fraction ans = new Fraction(0, 1);
        int decimal_size = 0;

        for (String part: S.split("[.()]")) {
            state++;
            if (part.isEmpty()) continue;
            long x = Long.valueOf(part);
            int sz = part.length();

            if (state == 1) { // whole
                 ans.iadd(new Fraction(x, 1));
            } else if (state == 2) { // decimal
                 ans.iadd(new Fraction(x, (long) Math.pow(10, sz)));
                 decimal_size = sz;
            } else { // repeating
                 long denom = (long) Math.pow(10, decimal_size);
                 denom *= (long) (Math.pow(10, sz) - 1);
                 ans.iadd(new Fraction(x, denom));
            }
        }
        return ans;
    }
}

class Fraction {
    long n, d;
    Fraction(long n, long d) {
        long g = gcd(n, d);
        this.n = n / g;
        this.d = d / g;
    }

    public void iadd(Fraction other) {
        long numerator = this.n * other.d + this.d * other.n;
        long denominator = this.d * other.d;
        long g = Fraction.gcd(numerator, denominator);
        this.n = numerator / g;
        this.d = denominator / g;
    }

    static long gcd(long x, long y) {
        return x != 0 ? gcd(y % x, x) : y;
    }
}
```

### 💡 Approach 2: JAVA — [`Solution0972_EqualRationalNumbers_Approach2.java`](./Solution0972_EqualRationalNumbers_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:0(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/equal-rational-numbers/solutions/8297396/)_

```java
import java.util.*;

public class Solution0972_EqualRationalNumbers_Approach2 {
    public boolean isRationalEqual(String s, String t) {
        return Num(s) == Num(t);
    }
    public double Num(String s){
        int idx = -1;
        for(int i = 0; i<s.length(); i++){
            if(idx == -1 && s.charAt(i) == '('){
                idx = i;
                break;
            }
        }
        if(idx > 0){
            String base = s.substring(0 , idx);
            String decimal = s.substring(idx+1 , s.length() - 1);
            StringBuilder sb = new StringBuilder(base);
            for(int i=0; i<25; i++){
                sb.append(decimal);
            }
            return Double.valueOf(sb.toString());
        }
        return Double.valueOf(s);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0972_EqualRationalNumbers_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0972_equal_rational_numbers/java/Solution0972_EqualRationalNumbers_Approach1Test.java)
- [`Solution0972_EqualRationalNumbers_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0972_equal_rational_numbers/java/Solution0972_EqualRationalNumbers_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
