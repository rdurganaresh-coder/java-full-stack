<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2117 — Abbreviating the Product of a Range

### *Bit Manipulation & Math · Math, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2117** | 🔴 Hard | Math, Number Theory | [`Solution2117_AbbreviatingTheProductOfARange.java`](./Solution2117_AbbreviatingTheProductOfARange.java) | [Open Problem](https://leetcode.com/problems/abbreviating-the-product-of-a-range/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two positive integers `left` and `right` with `left <= right`. Calculate the **product** of all integers in the **inclusive** range `[left, right]`.

Since the product may be very large, you will **abbreviate** it following these steps:

  1. Count all **trailing** zeros in the product and **remove** them. Let us denote this count as `C`. 
     * For example, there are `3` trailing zeros in `1000`, and there are `0` trailing zeros in `546`.
  2. Denote the remaining number of digits in the product as `d`. If `d > 10`, then express the product as `<pre>...<suf>` where `<pre>` denotes the **first** `5` digits of the product, and `<suf>` denotes the **last** `5` digits of the product **after** removing all trailing zeros. If `d <= 10`, we keep it unchanged. 
     * For example, we express `1234567654321` as `12345...54321`, but `1234567` is represented as `1234567`.
  3. Finally, represent the product as a **string** `"<pre>...<suf>eC"`. 
     * For example, `12345678987600000` will be represented as `"12345...89876e5"`.



Return _a string denoting the**abbreviated product** of all integers in the **inclusive** range_ `[left, right]`.

**Example 1:**
    
    
    **Input:** left = 1, right = 4
    **Output:** "24e0"
    **Explanation:** The product is 1 × 2 × 3 × 4 = 24.
    There are no trailing zeros, so 24 remains the same. The abbreviation will end with "e0".
    Since the number of digits is 2, which is less than 10, we do not have to abbreviate it further.
    Thus, the final representation is "24e0".
    

**Example 2:**
    
    
    **Input:** left = 2, right = 11
    **Output:** "399168e2"
    **Explanation:** The product is 39916800.
    There are 2 trailing zeros, which we remove to get 399168. The abbreviation will end with "e2".
    The number of digits after removing the trailing zeros is 6, so we do not abbreviate it further.
    Hence, the abbreviated product is "399168e2".
    

**Example 3:**
    
    
    **Input:** left = 371, right = 375
    **Output:** "7219856259e3"
    **Explanation:** The product is 7219856259000.
    

**Constraints:**

  * `1 <= left <= right <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2117_AbbreviatingTheProductOfARange.java`](./Solution2117_AbbreviatingTheProductOfARange.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

We can separately compute the start and end part of the number (as well as the number of trailing zeros).
Example (with smaller numbers):

Using `long` provides enough precision to pass the tests (though I don\'t have a formal proof yet).
Given that input numbers are smaller than 10^6 and the max value of a long is (roughly) 9 * 10^18, we need to keep start and end smaller than 9 * 10^12.

Edit: we actually need to use `double` for start, to have enough precision to pass new tests. Thanks @DIMITR for the comment!

Questions and comments welcome!

_Explanation source: [original post](https://leetcode.com/problems/abbreviating-the-product-of-a-range/solutions/1646713/)_

```java
import java.util.*;

public class Solution2117_AbbreviatingTheProductOfARange {
    public String abbreviateProduct(int left, int right) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2117_AbbreviatingTheProductOfARangeTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2117_abbreviating_the_product_of_a_range/java/Solution2117_AbbreviatingTheProductOfARangeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
