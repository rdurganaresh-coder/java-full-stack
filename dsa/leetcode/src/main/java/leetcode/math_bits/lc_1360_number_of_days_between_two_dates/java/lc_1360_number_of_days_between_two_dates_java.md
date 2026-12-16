<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1360 — Number of Days Between Two Dates

### *Bit Manipulation & Math · Math, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1360** | 🟢 Easy | Math, String | [`Solution1360_NumberOfDaysBetweenTwoDates.java`](./Solution1360_NumberOfDaysBetweenTwoDates.java) | [Open Problem](https://leetcode.com/problems/number-of-days-between-two-dates/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Write a program to count the number of days between two dates.

The two dates are given as strings, their format is `YYYY-MM-DD` as shown in the examples.

**Example 1:**
    
    
    **Input:** date1 = "2019-06-29", date2 = "2019-06-30"
    **Output:** 1
    

**Example 2:**
    
    
    **Input:** date1 = "2020-01-15", date2 = "2019-12-31"
    **Output:** 15
    

**Constraints:**

  * The given dates are valid dates between the years `1971` and `2100`.

---

## ☕ Java Solutions

### 💡 Approach 1: 7MS || 🌟JAVA ☕ || 3 LINE CODE 🎯 — [`Solution1360_NumberOfDaysBetweenTwoDates.java`](./Solution1360_NumberOfDaysBetweenTwoDates.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Theory**

If we do as the hint says and find the difference in dates from both a common date, then our result will simply be `from1971(date1) - from1971(date2)`.
I can\'t really imagine this being asked in an interview, cause there are just so many better questions to ask, and not everyone has a grasp of the dates, and its API (like knowing which year is a leap year for example).

**Solution**

_Explanation source: [original post](https://leetcode.com/problems/number-of-days-between-two-dates/solutions/690782/)_

```java
import java.util.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Solution1360_NumberOfDaysBetweenTwoDates {
    public int daysBetweenDates(String date1, String date2) {
        // parse the input strings into LocalDate objects
        LocalDate d1 = LocalDate.parse(date1);
        LocalDate d2 = LocalDate.parse(date2);

        // calculate the absolute difference in days
        return (int) Math.abs(ChronoUnit.DAYS.between(d1, d2));
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1360_NumberOfDaysBetweenTwoDatesTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1360_number_of_days_between_two_dates/java/Solution1360_NumberOfDaysBetweenTwoDatesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
