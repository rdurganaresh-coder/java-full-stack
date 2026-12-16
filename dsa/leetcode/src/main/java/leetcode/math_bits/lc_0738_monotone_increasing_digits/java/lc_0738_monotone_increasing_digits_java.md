<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #738 — Monotone Increasing Digits

### *Bit Manipulation & Math · Math, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#738** | 🟡 Medium | Math, Greedy | [`Solution0738_MonotoneIncreasingDigits.java`](./Solution0738_MonotoneIncreasingDigits.java) | [Open Problem](https://leetcode.com/problems/monotone-increasing-digits/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

An integer has **monotone increasing digits** if and only if each pair of adjacent digits `x` and `y` satisfy `x <= y`.

Given an integer `n`, return _the largest number that is less than or equal to_`n` _with**monotone increasing digits**_.

**Example 1:**
    
    
    **Input:** n = 10
    **Output:** 9
    

**Example 2:**
    
    
    **Input:** n = 1234
    **Output:** 1234
    

**Example 3:**
    
    
    **Input:** n = 332
    **Output:** 299
    

**Constraints:**

  * `0 <= n <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0738_MonotoneIncreasingDigits.java`](./Solution0738_MonotoneIncreasingDigits.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Attention \u2757**

Avoid the following approach, it is too expensive because of  statements\u2757.

**My Approach**

Let\'s we will improve above code.
 method returns just  ,  if  has  , hasn\'t  respectively.
I changed it to  and it returns the position of the digit not satisfied the condition or -1 if satisfies all condition.

And, instead of , I write the following statements to increase loop steps and to improve speed :

For example, if .
Then , it means that from right the digit in
, i.e  not satisfies the condition.
Then

Probably, there are other numbers between  and  that we looking for. So we need to check these numbers. And new value of  to check should be .
For this, we need to swap all digits after the  with 9. In my code, I achive it as following :

and, so on.

In the first approach to down from  to  you have to walk **23 steps**, in the second approach just **1 step** :)

**Java**

---

**C++**

**Result**

_Explanation source: [original post](https://leetcode.com/problems/monotone-increasing-digits/solutions/3056255/)_

```java
import java.util.*;

public class Solution0738_MonotoneIncreasingDigits {
    public int monotoneIncreasingDigits(int n) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0738_MonotoneIncreasingDigitsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0738_monotone_increasing_digits/java/Solution0738_MonotoneIncreasingDigitsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
