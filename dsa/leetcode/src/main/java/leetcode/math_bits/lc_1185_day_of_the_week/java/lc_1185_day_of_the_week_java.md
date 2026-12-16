<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1185 — Day of the Week

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1185** | 🟢 Easy | Math | [`Solution1185_DayOfTheWeek_Approach1.java`](./Solution1185_DayOfTheWeek_Approach1.java) · [`Solution1185_DayOfTheWeek_Approach2.java`](./Solution1185_DayOfTheWeek_Approach2.java) | [Open Problem](https://leetcode.com/problems/day-of-the-week/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a date, return the corresponding day of the week for that date.

The input is given as three integers representing the `day`, `month` and `year` respectively.

Return the answer as one of the following values `{"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"}`.

**Note:** January 1, 1971 was a Friday.

**Example 1:**
    
    
    **Input:** day = 31, month = 8, year = 2019
    **Output:** "Saturday"
    

**Example 2:**
    
    
    **Input:** day = 18, month = 7, year = 1999
    **Output:** "Sunday"
    

**Example 3:**
    
    
    **Input:** day = 15, month = 8, year = 1993
    **Output:** "Sunday"
    

**Constraints:**

  * The given dates are valid dates between the years `1971` and `2100`.

---

## ☕ Java Solutions

### 💡 Approach 1: 0 ms || ✅ BEATS 100% PROOF || JAVA || C++ — [`Solution1185_DayOfTheWeek_Approach1.java`](./Solution1185_DayOfTheWeek_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
-   Calculate the total number of days and modulo divide by 7 to find the odd days, using the odd days we can find the day of the week
**Approach**

<!-- Describe your approach to solving the problem. -->
- Create a String array with days of the week
- Create a Array with days of the month
    - Odd days is always between 0-6
    - if odd days == 0, the day of the week is Sunday
    - if odd days == 1,then it is Monday and so on..
- Calculate the total number of days till prev year
- Calculate the total number of days till prev month, then add the current day
- The modulo operation (daysOfYear % 7) helps you determine the correct day of the week.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
    O(1)
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
    O(1)

_Explanation source: [original post](https://leetcode.com/problems/day-of-the-week/solutions/6526656/)_

```java
import java.util.*;

public class Solution1185_DayOfTheWeek_Approach1 {
    public String dayOfTheWeek(int day, int month, int year) {
        String[] daY = {"Sunday","Monday","Tuesday","Wednesday","Thursday","Friday","Saturday"};
        int[] daysOfMonth = {0,31,28,31,30,31,30,31,31,30,31,30,31};
        if( leapYear(year) ){
            daysOfMonth[2] = 29; // Feb has 29 days if it is a leap year
        }
        int daysOfYear = 4; //31st December 1970 is Thursday, so intialize as 4

        //Add the days of the previous years
        for( int i = 1971 ; i < year ; i++){
            if( leapYear(i)){
                daysOfYear += 366;
            }else{
                daysOfYear += 365;
            }
        }
        //Add the days of the previous months
        for( int i = 1 ; i < month ; i++){
            daysOfYear += daysOfMonth[i];
        }
        daysOfYear += day; //Add the current day
        return daY[daysOfYear % 7]; //Modulo divide by 7 to find odd days
    }
    private boolean leapYear(int year){
        if((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))
            return true;
        return false; 
    }
}
```

### 💡 Approach 2: 0MS || ✅ BEATS 100% PROOF || 🌟JAVA ☕ — [`Solution1185_DayOfTheWeek_Approach2.java`](./Solution1185_DayOfTheWeek_Approach2.java)

```java
import java.util.*;

public class Solution1185_DayOfTheWeek_Approach2 {
    public String dayOfTheWeek(int day, int month, int year) {

        String[] s = { "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday" };

        int[] m = { 0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };

        int d = day;
        for (int i = 1; i < month; i++)  d += m[i];
        
        if (isLeapYear(year) && month > 2)  d++;

        year--;
        d += (year + (year / 4) - (year / 100) + (year / 400)) % 7;

        return s[(d) % 7];
    }

    private boolean isLeapYear(int year) {
        return (year % 400 == 0) || ((year % 100 != 0) && (year % 4 == 0));
    }

}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1185_DayOfTheWeek_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1185_day_of_the_week/java/Solution1185_DayOfTheWeek_Approach1Test.java)
- [`Solution1185_DayOfTheWeek_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1185_day_of_the_week/java/Solution1185_DayOfTheWeek_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
