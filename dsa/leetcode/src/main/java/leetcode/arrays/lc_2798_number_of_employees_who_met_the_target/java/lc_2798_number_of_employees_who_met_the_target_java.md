<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2798 — Number of Employees Who Met the Target

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2798** | 🟢 Easy | Array | [`Solution2798_NumberOfEmployeesWhoMetTheTarget.java`](./Solution2798_NumberOfEmployeesWhoMetTheTarget.java) | [Open Problem](https://leetcode.com/problems/number-of-employees-who-met-the-target/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There are `n` employees in a company, numbered from `0` to `n - 1`. Each employee `i` has worked for `hours[i]` hours in the company.

The company requires each employee to work for **at least** `target` hours.

You are given a **0-indexed** array of non-negative integers `hours` of length `n` and a non-negative integer `target`.

Return _the integer denoting the number of employees who worked at least_ `target` _hours_.

**Example 1:**
    
    
    **Input:** hours = [0,1,2,3,4], target = 2
    **Output:** 3
    **Explanation:** The company wants each employee to work for at least 2 hours.
    - Employee 0 worked for 0 hours and didn't meet the target.
    - Employee 1 worked for 1 hours and didn't meet the target.
    - Employee 2 worked for 2 hours and met the target.
    - Employee 3 worked for 3 hours and met the target.
    - Employee 4 worked for 4 hours and met the target.
    There are 3 employees who met the target.
    

**Example 2:**
    
    
    **Input:** hours = [5,1,4,2,2], target = 6
    **Output:** 0
    **Explanation:** The company wants each employee to work for at least 6 hours.
    There are 0 employees who met the target.
    

**Constraints:**

  * `1 <= n == hours.length <= 50`
  * `0 <= hours[i], target <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy One for Beginners ! — [`Solution2798_NumberOfEmployeesWhoMetTheTarget.java`](./Solution2798_NumberOfEmployeesWhoMetTheTarget.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-employees-who-met-the-target/solutions/7313877/)_

```java
import java.util.*;

public class Solution2798_NumberOfEmployeesWhoMetTheTarget {
    public int numberOfEmployeesWhoMetTarget(int[] hours, int target) {
        int count = 0;
        for(int i = 0;i<hours.length;i++){
            if(hours[i] >= target) count ++;
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2798_NumberOfEmployeesWhoMetTheTargetTest.java`](../../../../../../test/java/leetcode/arrays/lc_2798_number_of_employees_who_met_the_target/java/Solution2798_NumberOfEmployeesWhoMetTheTargetTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
