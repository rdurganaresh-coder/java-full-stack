<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2224 — Minimum Number of Operations to Convert Time

### *Strings · String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2224** | 🟢 Easy | String, Greedy | [`Solution2224_MinimumNumberOfOperationsToConvertTime.java`](./Solution2224_MinimumNumberOfOperationsToConvertTime.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-operations-to-convert-time/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two strings `current` and `correct` representing two **24-hour times**.

24-hour times are formatted as `"HH:MM"`, where `HH` is between `00` and `23`, and `MM` is between `00` and `59`. The earliest 24-hour time is `00:00`, and the latest is `23:59`.

In one operation you can increase the time `current` by `1`, `5`, `15`, or `60` minutes. You can perform this operation **any** number of times.

Return _the**minimum number of operations** needed to convert _`current` _to_`correct`.

**Example 1:**
    
    
    **Input:** current = "02:30", correct = "04:35"
    **Output:** 3
    **Explanation:** We can convert current to correct in 3 operations as follows:
    - Add 60 minutes to current. current becomes "03:30".
    - Add 60 minutes to current. current becomes "04:30".
    - Add 5 minutes to current. current becomes "04:35".
    It can be proven that it is not possible to convert current to correct in fewer than 3 operations.

**Example 2:**
    
    
    **Input:** current = "11:00", correct = "11:01"
    **Output:** 1
    **Explanation:** We only have to add one minute to current, so the minimum number of operations needed is 1.
    

**Constraints:**

  * `current` and `correct` are in the format `"HH:MM"`
  * `current <= correct`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Java Solution in O(1) Time complexity — [`Solution2224_MinimumNumberOfOperationsToConvertTime.java`](./Solution2224_MinimumNumberOfOperationsToConvertTime.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We are given two time strings (current and correct) in the format "HH:mm", and we need to determine the minimum number of operations to convert the current time to the correct time. Each operation can be one of the following:

Add 60 minutes (1 hour),
Add 15 minutes,
Add 5 minutes,
Add 1 minute.
To solve this, we will first convert both the current and correct times into the total number of minutes since midnight. Then, we calculate the difference in minutes between correct and current, which will give us the total amount of time we need to add. After that, we will try to minimize the number of operations by using the largest units first (i.e., 60 minutes, then 15 minutes, then 5 minutes, and finally 1 minute).

**Approach**

<!-- Describe your approach to solving the problem. -->
Convert Time to Minutes:

Convert both current and correct times from the "HH:mm" format to the total number of minutes since midnight.
For current and correct time, the calculation is done as:
HH * 60 + mm where HH is the hour and mm is the minute.
Calculate the Difference:

Subtract the number of minutes of current from correct to get the difference rem. This is the total number of minutes we need to adjust the time by.
Minimize Operations:

Start with the largest possible operation (60 minutes). Divide rem by 60 to get how many times we can apply this operation.
Then, use 15 minutes, 5 minutes, and finally 1 minute to account for the remainder.
Count each operation and return the total number of operations.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
    O(1)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
    O(1)

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-operations-to-convert-time/solutions/6437936/)_

```java
import java.util.*;

public class Solution2224_MinimumNumberOfOperationsToConvertTime {
    public int convertTime(String current, String correct) {
        int present = 0;
        int fixed = 0; 
        // Convert current time to minutes
        present += (current.charAt(0) - '0') * 10 * 60;
        present += (current.charAt(1) - '0') * 60;
        present += (current.charAt(3) - '0') * 10;
        present += (current.charAt(4) - '0');

        // Convert correct time to minutes
        fixed += (correct.charAt(0) - '0') * 10 * 60;
        fixed += (correct.charAt(1) - '0') * 60;
        fixed += (correct.charAt(3) - '0') * 10;
        fixed += (correct.charAt(4) - '0');

        // Calculate the difference in minutes
        int rem = fixed - present;

        int res = 0;
        // Use 60 minutes operation first
        res += rem / 60;
        rem = rem % 60;
        // Then use 15 minutes operation
        res += rem / 15;
        rem = rem % 15;
        // Then use 5 minutes operation
        res += rem / 5;
        rem = rem % 5;
        // Finally use 1 minute operation
        res += rem / 1;
        rem = rem % 1;

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2224_MinimumNumberOfOperationsToConvertTimeTest.java`](../../../../../../test/java/leetcode/strings/lc_2224_minimum_number_of_operations_to_convert_time/java/Solution2224_MinimumNumberOfOperationsToConvertTimeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
