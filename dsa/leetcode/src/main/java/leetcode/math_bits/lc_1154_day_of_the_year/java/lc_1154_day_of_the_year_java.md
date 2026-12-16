<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1154 — Day of the Year

### *Bit Manipulation & Math · Math, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1154** | 🟢 Easy | Math, String | [`Solution1154_DayOfTheYear_Approach1.java`](./Solution1154_DayOfTheYear_Approach1.java) · [`Solution1154_DayOfTheYear_Approach2.java`](./Solution1154_DayOfTheYear_Approach2.java) | [Open Problem](https://leetcode.com/problems/day-of-the-year/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `date` representing a [Gregorian calendar](https://en.wikipedia.org/wiki/Gregorian_calendar) date formatted as `YYYY-MM-DD`, return _the day number of the year_.

**Example 1:**
    
    
    **Input:** date = "2019-01-09"
    **Output:** 9
    **Explanation:** Given date is the 9th day of the year in 2019.
    

**Example 2:**
    
    
    **Input:** date = "2019-02-10"
    **Output:** 41
    

**Constraints:**

  * `date.length == 10`
  * `date[4] == date[7] == '-'`, and all other `date[i]`'s are digits
  * `date` represents a calendar date between Jan 1^st, 1900 and Dec 31^st, 2019.

---

## ☕ Java Solutions

### 💡 Approach 1: 1154. Day of the Year — [`Solution1154_DayOfTheYear_Approach1.java`](./Solution1154_DayOfTheYear_Approach1.java)

#### 📝 Explanation

**Intuition**

- The goal is to determine the ordinal date (day number within the year) for a given date string in the format `YYYY-MM-DD`.
- We can achieve this by:
  - Knowing how many days each month contributes.
  - Adjusting February to `29` days when the year is a leap year.
  - Summing all days from previous months and adding the current `day`.

**Approach**

1. Parse the input `date` string into `year`, `month`, and `day` using `substring`.
2. Initialize an array `days` representing the number of days in each month.
3. Check if `year` is a leap year using the helper method `isLeapYear`.
   - If so, set `days[1]` (February) to `29`.
4. Compute `totalDays` by:
   - Summing all `days[i]` for months before the given `month`.
   - Adding the current `day`.
5. Return `totalDays`.

**Complexity**

- Time complexity: $$O(1)$$

- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/day-of-the-year/solutions/7399167/)_

```java
import java.util.*;

public class Solution1154_DayOfTheYear_Approach1 {
    public int dayOfYear(String date) {
        int[] days = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        
        int year = Integer.parseInt(date.substring(0, 4));
        int month = Integer.parseInt(date.substring(5, 7));
        int day = Integer.parseInt(date.substring(8, 10));

        if (isLeapYear(year)) {
            days[1] = 29;
        }

        int totalDays = 0;
        for(int i = 0; i < month - 1; i++){
            totalDays += days[i];
        }
        totalDays += day;

        return totalDays;
    }

    boolean isLeapYear(int year){
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }
}
```

### 💡 Approach 2: 🌟JAVA ☕ || 1 LINE CODE 🎯 — [`Solution1154_DayOfTheYear_Approach2.java`](./Solution1154_DayOfTheYear_Approach2.java)

```java
import java.util.*;

import java.time.LocalDate;

public class Solution1154_DayOfTheYear_Approach2 {
	public int dayOfYear(String date) {
		return LocalDate.parse(date).getDayOfYear();
	}
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1154_DayOfTheYear_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1154_day_of_the_year/java/Solution1154_DayOfTheYear_Approach1Test.java)
- [`Solution1154_DayOfTheYear_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1154_day_of_the_year/java/Solution1154_DayOfTheYear_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
