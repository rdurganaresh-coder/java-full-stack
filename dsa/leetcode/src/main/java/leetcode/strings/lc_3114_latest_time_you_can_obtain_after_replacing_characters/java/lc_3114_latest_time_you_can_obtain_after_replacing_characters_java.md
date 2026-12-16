<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3114 — Latest Time You Can Obtain After Replacing Characters

### *Strings · String, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3114** | 🟢 Easy | String, Enumeration | [`Solution3114_LatestTimeYouCanObtainAfterReplacingCharacters.java`](./Solution3114_LatestTimeYouCanObtainAfterReplacingCharacters.java) | [Open Problem](https://leetcode.com/problems/latest-time-you-can-obtain-after-replacing-characters/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` representing a 12-hour format time where some of the digits (possibly none) are replaced with a `"?"`.

12-hour times are formatted as `"HH:MM"`, where `HH` is between `00` and `11`, and `MM` is between `00` and `59`. The earliest 12-hour time is `00:00`, and the latest is `11:59`.

You have to replace **all** the `"?"` characters in `s` with digits such that the time we obtain by the resulting string is a **valid** 12-hour format time and is the **latest** possible.

Return _the resulting string_.

**Example 1:**

**Input:** s = "1?:?4"

**Output:** "11:54"

**Explanation:** The latest 12-hour format time we can achieve by replacing `"?"` characters is `"11:54"`.

**Example 2:**

**Input:** s = "0?:5?"

**Output:** "09:59"

**Explanation:** The latest 12-hour format time we can achieve by replacing `"?"` characters is `"09:59"`.

**Constraints:**

  * `s.length == 5`
  * `s[2]` is equal to the character `":"`.
  * All characters except `s[2]` are digits or `"?"` characters.
  * The input is generated such that there is **at least** one time between `"00:00"` and `"11:59"` that you can obtain after replacing the `"?"` characters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3114_LatestTimeYouCanObtainAfterReplacingCharacters.java`](./Solution3114_LatestTimeYouCanObtainAfterReplacingCharacters.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Algorithm**

1. Convert the string to a character array for easier manipulation
2. Handle the hour part (HH) - a)Check the first digit of the hour (timeArray[0]) ,If the second digit is between 0 and 1, set the first digit to 1, otherwise 0 b)Check the second digit of the hour (timeArray[1]),Set the second digit to 1 if the first digit is 1, otherwise set it to 9
3.  Handle the minute part (MM) - a)Set the first digit of the minute to 5 to maximize the time b)Set the second digit of the minute to 9 to maximize the time
4. Convert the character array back to a string and return it

**Complexity**

- Time complexity:
constant time complexity - O(1)

_Explanation source: [original post](https://leetcode.com/problems/latest-time-you-can-obtain-after-replacing-characters/solutions/5019686/)_

```java
import java.util.*;

public class Solution3114_LatestTimeYouCanObtainAfterReplacingCharacters {
    public String findLatestTime(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3114_LatestTimeYouCanObtainAfterReplacingCharactersTest.java`](../../../../../../test/java/leetcode/strings/lc_3114_latest_time_you_can_obtain_after_replacing_characters/java/Solution3114_LatestTimeYouCanObtainAfterReplacingCharactersTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
