<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1276 — Number of Burgers with No Waste of Ingredients

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1276** | 🟡 Medium | Math | [`Solution1276_NumberOfBurgersWithNoWasteOfIngredients.java`](./Solution1276_NumberOfBurgersWithNoWasteOfIngredients.java) | [Open Problem](https://leetcode.com/problems/number-of-burgers-with-no-waste-of-ingredients/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two integers `tomatoSlices` and `cheeseSlices`. The ingredients of different burgers are as follows:

  * **Jumbo Burger:** `4` tomato slices and `1` cheese slice.
  * **Small Burger:** `2` Tomato slices and `1` cheese slice.



Return `[total_jumbo, total_small]` so that the number of remaining `tomatoSlices` equal to `0` and the number of remaining `cheeseSlices` equal to `0`. If it is not possible to make the remaining `tomatoSlices` and `cheeseSlices` equal to `0` return `[]`.

**Example 1:**
    
    
    **Input:** tomatoSlices = 16, cheeseSlices = 7
    **Output:** [1,6]
    **Explantion:** To make one jumbo burger and 6 small burgers we need 4*1 + 2*6 = 16 tomato and 1 + 6 = 7 cheese.
    There will be no remaining ingredients.
    

**Example 2:**
    
    
    **Input:** tomatoSlices = 17, cheeseSlices = 4
    **Output:** []
    **Explantion:** There will be no way to use all ingredients to make small and jumbo burgers.
    

**Example 3:**
    
    
    **Input:** tomatoSlices = 4, cheeseSlices = 17
    **Output:** []
    **Explantion:** Making 1 jumbo burger there will be 16 cheese remaining and making 2 small burgers there will be 15 cheese remaining.
    

**Constraints:**

  * `0 <= tomatoSlices, cheeseSlices <= 10^7`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1276_NumberOfBurgersWithNoWasteOfIngredients.java`](./Solution1276_NumberOfBurgersWithNoWasteOfIngredients.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

According the description of the problem, we have the following:

Therefore:

**=>**

**=>**

**JAVA**

**PYTHON**

**Analysis**

**Time & space: O(1).**

_Explanation source: [original post](https://leetcode.com/problems/number-of-burgers-with-no-waste-of-ingredients/solutions/2057564/)_

```java
import java.util.*;

public class Solution1276_NumberOfBurgersWithNoWasteOfIngredients {
    public List<Integer> numOfBurgers(int tomatoSlices, int cheeseSlices) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1276_NumberOfBurgersWithNoWasteOfIngredientsTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1276_number_of_burgers_with_no_waste_of_ingredients/java/Solution1276_NumberOfBurgersWithNoWasteOfIngredientsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
