<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1896 — Minimum Cost to Change the Final Value of Expression

### *Dynamic Programming · Math, String, Dynamic Programming, Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1896** | 🔴 Hard | Math, String, Dynamic Programming, Stack | [`Solution1896_MinimumCostToChangeTheFinalValueOfExpression.java`](./Solution1896_MinimumCostToChangeTheFinalValueOfExpression.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-to-change-the-final-value-of-expression/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **valid** boolean expression as a string `expression` consisting of the characters `'1'`,`'0'`,`'&'` (bitwise **AND** operator),`'|'` (bitwise **OR** operator),`'('`, and `')'`.

  * For example, `"()1|1"` and `"(1)&()"` are **not valid** while `"1"`, `"(((1))|(0))"`, and `"1|(0&(1))"` are **valid** expressions.



Return _the**minimum cost** to change the final value of the expression_.

  * For example, if `expression = "1|1|(0&0)&1"`, its **value** is `1|1|(0&0)&1 = 1|1|0&1 = 1|0&1 = 1&1 = 1`. We want to apply operations so that the**new** expression evaluates to `0`.



The **cost** of changing the final value of an expression is the **number of operations** performed on the expression. The types of **operations** are described as follows:

  * Turn a `'1'` into a `'0'`.
  * Turn a `'0'` into a `'1'`.
  * Turn a `'&'` into a `'|'`.
  * Turn a `'|'` into a `'&'`.



**Note:** `'&'` does **not** take precedence over `'|'` in the **order of calculation**. Evaluate parentheses **first** , then in **left-to-right** order.

**Example 1:**
    
    
    **Input:** expression = "1&(0|1)"
    **Output:** 1
    **Explanation:** We can turn "1&(0 _**|**_ 1)" into "1&(0 _**&**_ 1)" by changing the '|' to a '&' using 1 operation.
    The new expression evaluates to 0. 
    

**Example 2:**
    
    
    **Input:** expression = "(0&0)&(0&0&0)"
    **Output:** 3
    **Explanation:** We can turn "(0 _**& 0**_)**_&_**(0&0&0)" into "(0 _**|1**_)_**|**_(0&0&0)" using 3 operations.
    The new expression evaluates to 1.
    

**Example 3:**
    
    
    **Input:** expression = "(0|(1|0&1))"
    **Output:** 1
    **Explanation:** We can turn "(0|(_**1**_ |0&1))" into "(0|(_**0**_ |0&1))" using 1 operation.
    The new expression evaluates to 0.

**Constraints:**

  * `1 <= expression.length <= 10^5`
  * `expression` only contains `'1'`,`'0'`,`'&'`,`'|'`,`'('`, and `')'`
  * All parentheses are properly matched.
  * There will be no empty parentheses (i.e: `"()"` is not a substring of `expression`).

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1896_MinimumCostToChangeTheFinalValueOfExpression.java`](./Solution1896_MinimumCostToChangeTheFinalValueOfExpression.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Did amazon really give such interview problems? I don\'t understand what they are testing the candidates.

It is not a hard problem, but the implementation can be annoying.

I based my implementation on https://en.wikipedia.org/wiki/Shunting_yard_algorithm in which we will have 2 stacks.
1 for operands and 1 for operators.

Only process the operands w/ its operator when we encounter an operator that has a higher precedence or same precedence & left-associative.
On top of that, we also have this: **ans[0] = value, ans[1] = min operations needed to change that value.**

**Java**

**Time Complexity O(n)**

**Space O(n)**

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-change-the-final-value-of-expression/solutions/2333689/)_

```java
import java.util.*;

public class Solution1896_MinimumCostToChangeTheFinalValueOfExpression {
    public int minOperationsToFlip(String expression) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1896_MinimumCostToChangeTheFinalValueOfExpressionTest.java`](../../../../../../test/java/leetcode/dp/lc_1896_minimum_cost_to_change_the_final_value_of_expression/java/Solution1896_MinimumCostToChangeTheFinalValueOfExpressionTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
