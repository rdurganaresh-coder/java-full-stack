<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2437 — Number of Valid Clock Times

### *Strings · String, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2437** | 🟢 Easy | String, Enumeration | [`Solution2437_NumberOfValidClockTimes.java`](./Solution2437_NumberOfValidClockTimes.java) | [Open Problem](https://leetcode.com/problems/number-of-valid-clock-times/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string of length `5` called `time`, representing the current time on a digital clock in the format `"hh:mm"`. The **earliest** possible time is `"00:00"` and the **latest** possible time is `"23:59"`.

In the string `time`, the digits represented by the `?` symbol are **unknown** , and must be **replaced** with a digit from `0` to `9`.

Return _an integer_`answer` _, the number of valid clock times that can be created by replacing every_`?`_with a digit from_`0` _to_`9`.

**Example 1:**
    
    
    **Input:** time = "?5:00"
    **Output:** 2
    **Explanation:** We can replace the ? with either a 0 or 1, producing "05:00" or "15:00". Note that we cannot replace it with a 2, since the time "25:00" is invalid. In total, we have two choices.
    

**Example 2:**
    
    
    **Input:** time = "0?:0?"
    **Output:** 100
    **Explanation:** Each ? can be replaced by any digit from 0 to 9, so we have 100 total choices.
    

**Example 3:**
    
    
    **Input:** time = "??:??"
    **Output:** 1440
    **Explanation:** There are 24 possible choices for the hours, and 60 possible choices for the minutes. In total, we have 24 * 60 = 1440 choices.
    

**Constraints:**

  * `time` is a valid string of length `5` in the format `"hh:mm"`.
  * `"00" <= hh <= "23"`
  * `"00" <= mm <= "59"`
  * Some of the digits might be replaced with `'?'` and need to be replaced with digits from `0` to `9`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2437_NumberOfValidClockTimes.java`](./Solution2437_NumberOfValidClockTimes.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Figure out what will be the possible cases for each *?* given.

**Complexity**

- Time complexity: $$O(1)$$

- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/number-of-valid-clock-times/solutions/2854781/)_

```java
import java.util.*;

public class Solution2437_NumberOfValidClockTimes {
    public int countTime(String time) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2437_NumberOfValidClockTimesTest.java`](../../../../../../test/java/leetcode/strings/lc_2437_number_of_valid_clock_times/java/Solution2437_NumberOfValidClockTimesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
