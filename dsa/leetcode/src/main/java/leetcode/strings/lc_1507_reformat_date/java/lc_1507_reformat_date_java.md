<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1507 — Reformat Date

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1507** | 🟢 Easy | String | [`Solution1507_ReformatDate.java`](./Solution1507_ReformatDate.java) | [Open Problem](https://leetcode.com/problems/reformat-date/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a `date` string in the form `Day Month Year`, where:

  * `Day` is in the set `{"1st", "2nd", "3rd", "4th", ..., "30th", "31st"}`.
  * `Month` is in the set `{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"}`.
  * `Year` is in the range `[1900, 2100]`.



Convert the date string to the format `YYYY-MM-DD`, where:

  * `YYYY` denotes the 4 digit year.
  * `MM` denotes the 2 digit month.
  * `DD` denotes the 2 digit day.



**Example 1:**
    
    
    **Input:** date = "20th Oct 2052"
    **Output:** "2052-10-20"
    

**Example 2:**
    
    
    **Input:** date = "6th Jun 1933"
    **Output:** "1933-06-06"
    

**Example 3:**
    
    
    **Input:** date = "26th May 1960"
    **Output:** "1960-05-26"
    

**Constraints:**

  * The given dates are guaranteed to be valid, so no error handling is necessary.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy approach in java — [`Solution1507_ReformatDate.java`](./Solution1507_ReformatDate.java)

#### 📝 Explanation

**Intuition**

Solve all parts of date(Year,Month,Date) seprately.

**Approach**

Take a empty string first of all add year in this string then month and then date.

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/reformat-date/solutions/6470802/)_

```java
import java.util.*;

public class Solution1507_ReformatDate {
    public String reformatDate(String date) {
        String a[]={"Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"};
        String d="";
        for(int i=date.length()-4;i<date.length();i++){
            d=d+date.charAt(i);
        }
        d=d+"-";
        String mon=date.substring(date.length()-8,date.length()-5);
        for(int i=0;i<a.length;i++){
            if(mon.equals(a[i])){
                if(i<9){
                    d=d+"0"+(i+1)+"-";
                }
                else{
                    d=d+(i+1)+"-";
                }
            }
        }
        String t=""+date.charAt(0)+date.charAt(1);
        if((int)t.charAt(1)>=48 && (int)t.charAt(1)<=57){
            d=d+t;
        }
        else{
            d=d+"0"+date.charAt(0);
        }
        return d;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1507_ReformatDateTest.java`](../../../../../../test/java/leetcode/strings/lc_1507_reformat_date/java/Solution1507_ReformatDateTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
