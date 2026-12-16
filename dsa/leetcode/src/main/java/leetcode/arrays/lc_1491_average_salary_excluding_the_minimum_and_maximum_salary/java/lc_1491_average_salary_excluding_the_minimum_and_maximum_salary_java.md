<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1491 — Average Salary Excluding the Minimum and Maximum Salary

### *Arrays, Hashing & Greedy · Array, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1491** | 🟢 Easy | Array, Sorting | [`Solution1491_AverageSalaryExcludingTheMinimumAndMaximumSalary.java`](./Solution1491_AverageSalaryExcludingTheMinimumAndMaximumSalary.java) | [Open Problem](https://leetcode.com/problems/average-salary-excluding-the-minimum-and-maximum-salary/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of **unique** integers `salary` where `salary[i]` is the salary of the `i^th` employee.

Return _the average salary of employees excluding the minimum and maximum salary_. Answers within `10^-5` of the actual answer will be accepted.

**Example 1:**
    
    
    **Input:** salary = [4000,3000,1000,2000]
    **Output:** 2500.00000
    **Explanation:** Minimum salary and maximum salary are 1000 and 4000 respectively.
    Average salary excluding minimum and maximum salary is (2000+3000) / 2 = 2500
    

**Example 2:**
    
    
    **Input:** salary = [1000,2000,3000]
    **Output:** 2000.00000
    **Explanation:** Minimum salary and maximum salary are 1000 and 3000 respectively.
    Average salary excluding minimum and maximum salary is (2000) / 1 = 2000
    

**Constraints:**

  * `3 <= salary.length <= 100`
  * `1000 <= salary[i] <= 10^6`
  * All the integers of `salary` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1491_AverageSalaryExcludingTheMinimumAndMaximumSalary.java`](./Solution1491_AverageSalaryExcludingTheMinimumAndMaximumSalary.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**One Pass:**

----
**Short code:**
The following java code has been improved by **@sydym6**

**Analysis:**

Time: `O(n)`, space: `O(1)`.

_Explanation source: [original post](https://leetcode.com/problems/average-salary-excluding-the-minimum-and-maximum-salary/solutions/708240/)_

```java
import java.util.*;

public class Solution1491_AverageSalaryExcludingTheMinimumAndMaximumSalary {
    public double average(int[] salary) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1491_AverageSalaryExcludingTheMinimumAndMaximumSalaryTest.java`](../../../../../../test/java/leetcode/arrays/lc_1491_average_salary_excluding_the_minimum_and_maximum_salary/java/Solution1491_AverageSalaryExcludingTheMinimumAndMaximumSalaryTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
