<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2235 — Add Two Integers

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2235** | 🟢 Easy | Math | [`Solution2235_AddTwoIntegers.java`](./Solution2235_AddTwoIntegers.java) | [Open Problem](https://leetcode.com/problems/add-two-integers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two integers `num1` and `num2`, return _the**sum** of the two integers_. 

**Example 1:**
    
    
    **Input:** num1 = 12, num2 = 5
    **Output:** 17
    **Explanation:** num1 is 12, num2 is 5, and their sum is 12 + 5 = 17, so 17 is returned.
    

**Example 2:**
    
    
    **Input:** num1 = -10, num2 = 4
    **Output:** -6
    **Explanation:** num1 + num2 = -6, so -6 is returned.
    

**Constraints:**

  * `-100 <= num1, num2 <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Clean ✅ | Simple ✨ | Beats 💯% | One-Liner 📝| Easy to Understand 💡  — [`Solution2235_AddTwoIntegers.java`](./Solution2235_AddTwoIntegers.java)

#### 📝 Explanation

**Intuition**

This is a straightforward problem - we just need to add two numbers together. Python's built-in addition operator handles this perfectly.

**Approach**

The approach is as simple as it gets:
1. Take the two input integers `num1` and `num2`
2. Use the `+` operator to add them together
3. Return the result

There's really no trick here - it's a direct implementation of basic arithmetic addition.

**Complexity**

- Time complexity: $$O(1)$$ Addition of two integers is a constant time operation, regardless of the values of the numbers.

- Space complexity: $$O(1)$$ We don't use any extra space beyond storing the result, which is constant space.

_Explanation source: [original post](https://leetcode.com/problems/add-two-integers/solutions/7262129/)_

```java
import java.util.*;

public class Solution2235_AddTwoIntegers {
    public int sum(int num1, int num2) {
        return num1 + num2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2235_AddTwoIntegersTest.java`](../../../../../../test/java/leetcode/math_bits/lc_2235_add_two_integers/java/Solution2235_AddTwoIntegersTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
