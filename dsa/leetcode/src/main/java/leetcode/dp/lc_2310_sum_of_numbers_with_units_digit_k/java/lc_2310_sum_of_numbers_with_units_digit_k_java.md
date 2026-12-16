<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2310 — Sum of Numbers With Units Digit K

### *Dynamic Programming · Math, Dynamic Programming, Greedy, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2310** | 🟡 Medium | Math, Dynamic Programming, Greedy, Enumeration | [`Solution2310_SumOfNumbersWithUnitsDigitK.java`](./Solution2310_SumOfNumbersWithUnitsDigitK.java) | [Open Problem](https://leetcode.com/problems/sum-of-numbers-with-units-digit-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two integers `num` and `k`, consider a set of positive integers with the following properties:

  * The units digit of each integer is `k`.
  * The sum of the integers is `num`.



Return _the**minimum** possible size of such a set, or _`-1` _if no such set exists._

Note:

  * The set can contain multiple instances of the same integer, and the sum of an empty set is considered `0`.
  * The **units digit** of a number is the rightmost digit of the number.



**Example 1:**
    
    
    **Input:** num = 58, k = 9
    **Output:** 2
    **Explanation:**
    One valid set is [9,49], as the sum is 58 and each integer has a units digit of 9.
    Another valid set is [19,39].
    It can be shown that 2 is the minimum possible size of a valid set.
    

**Example 2:**
    
    
    **Input:** num = 37, k = 2
    **Output:** -1
    **Explanation:** It is not possible to obtain a sum of 37 using only integers that have a units digit of 2.
    

**Example 3:**
    
    
    **Input:** num = 0, k = 7
    **Output:** 0
    **Explanation:** The sum of an empty set is considered 0.
    

**Constraints:**

  * `0 <= num <= 3000`
  * `0 <= k <= 9`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution2310_SumOfNumbersWithUnitsDigitK.java`](./Solution2310_SumOfNumbersWithUnitsDigitK.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

if `num == 0`, then empty set valid, return 0.

Then we enumerate the size of set from 1 to 10 and check the conditions:

1. The units digit of each integer is k.
2. The sum of the integers is num.

These two condistion equals to
1. `size * k <= num`
2. `size * k % 10 == num % 10`

Return the minimum valid size.
<br>

**Complexity**

Time `O(1)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/sum-of-numbers-with-units-digit-k/solutions/2168323/)_

```java
import java.util.*;

//Contest 298 problem brute-force. Feel free to update this.
public class Solution2310_SumOfNumbersWithUnitsDigitK {

    public int minimumNumbers(int num, int k) {
        if (num == 0) return 0;
        if (num % 10 == k) return 1;
        if (k == 0 && num % 10 == 0) return 1; else if (
            k == 0 && num % 10 != 0
        ) return -1;
        int temp = num;
        num -= k;
        int len = 1;
        while (num > 0) {
            len++;
            if (num % 10 == k) return len;
            num -= k;
        }
        return num < 0 ? -1 : len;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2310_SumOfNumbersWithUnitsDigitKTest.java`](../../../../../../test/java/leetcode/dp/lc_2310_sum_of_numbers_with_units_digit_k/java/Solution2310_SumOfNumbersWithUnitsDigitKTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
