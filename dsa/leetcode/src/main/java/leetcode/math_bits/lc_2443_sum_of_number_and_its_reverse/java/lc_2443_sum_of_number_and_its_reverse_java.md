<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2443 — Sum of Number and Its Reverse

### *Bit Manipulation & Math · Math, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2443** | 🟡 Medium | Math, Enumeration | [`Solution2443_SumOfNumberAndItsReverse.java`](./Solution2443_SumOfNumberAndItsReverse.java) | [Open Problem](https://leetcode.com/problems/sum-of-number-and-its-reverse/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **non-negative** integer `num`, return `true` _if_`num` _can be expressed as the sum of any**non-negative** integer and its reverse, or _`false` _otherwise._

**Example 1:**

**Input:** num = 443

**Output:** true

**Explanation:**

172 + 271 = 443, where 271 is the reverse of 172. Therefore, we return true.

**Example 2:**

**Input:** num = 63

**Output:** false

**Explanation:**

63 cannot be expressed as the sum of a non-negative integer and its reverse. Therefore, we return false.

**Example 3:**

**Input:** num = 181

**Output:** true

**Explanation:**

140 + 041 = 181, where 041 represents 41, the reverse of 140. Reversed numbers may contain leading zeros. Therefore, we return true.

**Constraints:**

  * `0 <= num <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2443_SumOfNumberAndItsReverse.java`](./Solution2443_SumOfNumberAndItsReverse.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

for input N, we are going to find X , for X + reversed(X) = N, let says N is 3 digit number like 443,
so we are going to find if exist any number combination  xyz + zyx = 443

xyz = 100x + 10y +z,  zyx = 100z + 10y + x, so we are going find if exist polynomial solution of 101x + 20y + 101z = 443  while 0 < x & y & z < 9

and we notice there are some term would be the same, we can merge 101x, 101z to 101(X\') where X\' range is 0 to 18

so final we just to find if exist 101X\' +20y = 443, u can see the X\' must be select in 3, or there would be no other way to build number 443,
so the polynomial would be like 20y = 140, and y must be 7, and we find the answer.

the tricky part is if we get the polynomial, last digit would be decide only with one term, so it would be really fast to find if there is solution for this polynomial.

And if N is digit 5 number like 33333, we are going to find abcde + edcba = 33333, the polynomial would like abcde +edcba = 10001(a+e) + 01010(b + d) + 00200(c)  = 33333, and do it with same logic with digit = 3.

Thus, the basic idea is we find the polynomial for the num, and to check if the polynomial have solution.

notice that the number input start with 1, like 1324, we are not only checking abcd + dcba = 1324, also abc + cba is need to check.

_Explanation source: [original post](https://leetcode.com/problems/sum-of-number-and-its-reverse/solutions/2709340/)_

```java
import java.util.*;

public class Solution2443_SumOfNumberAndItsReverse {
    public boolean sumOfNumberAndReverse(int num) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2443_SumOfNumberAndItsReverseTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2443_sum_of_number_and_its_reverse/java/Solution2443_SumOfNumberAndItsReverseTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
