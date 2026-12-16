<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1444 — Number of Ways of Cutting a Pizza

### *Dynamic Programming · Array, Dynamic Programming, Memoization, Matrix, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1444** | 🔴 Hard | Array, Dynamic Programming, Memoization, Matrix, Prefix Sum | [`Solution1444_NumberOfWaysOfCuttingAPizza.java`](./Solution1444_NumberOfWaysOfCuttingAPizza.java) | [Open Problem](https://leetcode.com/problems/number-of-ways-of-cutting-a-pizza/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a rectangular pizza represented as a `rows x cols` matrix containing the following characters: `'A'` (an apple) and `'.'` (empty cell) and given the integer `k`. You have to cut the pizza into `k` pieces using `k-1` cuts. 

For each cut you choose the direction: vertical or horizontal, then you choose a cut position at the cell boundary and cut the pizza into two pieces. If you cut the pizza vertically, give the left part of the pizza to a person. If you cut the pizza horizontally, give the upper part of the pizza to a person. Give the last piece of pizza to the last person.

_Return the number of ways of cutting the pizza such that each piece contains**at least** one apple. _Since the answer can be a huge number, return this modulo 10^9 + 7.

**Example 1:**

**![](./images/lc_1444_number_of_ways_of_cutting_a_pizza_img1.png)**
    
    
    **Input:** pizza = ["A..","AAA","..."], k = 3
    **Output:** 3 
    **Explanation:** The figure above shows the three ways to cut the pizza. Note that pieces must contain at least one apple.
    

**Example 2:**
    
    
    **Input:** pizza = ["A..","AA.","..."], k = 3
    **Output:** 1
    

**Example 3:**
    
    
    **Input:** pizza = ["A..","A..","..."], k = 1
    **Output:** 1
    

**Constraints:**

  * `1 <= rows, cols <= 50`
  * `rows == pizza.length`
  * `cols == pizza[i].length`
  * `1 <= k <= 10`
  * `pizza` consists of characters `'A'` and `'.'` only.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1444_NumberOfWaysOfCuttingAPizza.java`](./Solution1444_NumberOfWaysOfCuttingAPizza.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Video Solution (`Aryan Mittal`) - Link in LeetCode Profile**

`Number of Ways of Cutting a Pizza` by `Aryan Mittal`

**Approach & Intution**

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-of-cutting-a-pizza/solutions/3360907/)_

```java
import java.util.*;

public class Solution1444_NumberOfWaysOfCuttingAPizza {
    public int ways(String[] pizza, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1444_NumberOfWaysOfCuttingAPizzaTest.java`](../../../../../../test/java/leetcode/dp/lc_1444_number_of_ways_of_cutting_a_pizza/java/Solution1444_NumberOfWaysOfCuttingAPizzaTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
