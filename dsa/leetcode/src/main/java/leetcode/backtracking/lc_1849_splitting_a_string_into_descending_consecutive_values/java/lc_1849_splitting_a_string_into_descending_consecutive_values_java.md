<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #1849 — Splitting a String Into Descending Consecutive Values

### *Backtracking · String, Backtracking, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1849** | 🟡 Medium | String, Backtracking, Enumeration | [`Solution1849_SplittingAStringIntoDescendingConsecutiveValues.java`](./Solution1849_SplittingAStringIntoDescendingConsecutiveValues.java) | [Open Problem](https://leetcode.com/problems/splitting-a-string-into-descending-consecutive-values/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` that consists of only digits.

Check if we can split `s` into **two or more non-empty substrings** such that the **numerical values** of the substrings are in **descending order** and the **difference** between numerical values of every two **adjacent** **substrings** is equal to `1`.

  * For example, the string `s = "0090089"` can be split into `["0090", "089"]` with numerical values `[90,89]`. The values are in descending order and adjacent values differ by `1`, so this way is valid.
  * Another example, the string `s = "001"` can be split into `["0", "01"]`, `["00", "1"]`, or `["0", "0", "1"]`. However all the ways are invalid because they have numerical values `[0,1]`, `[0,1]`, and `[0,0,1]` respectively, all of which are not in descending order.



Return `true` _if it is possible to split_ `s`​​​​​​ _as described above_ _, or_`false` _otherwise._

A **substring** is a contiguous sequence of characters in a string.

**Example 1:**
    
    
    **Input:** s = "1234"
    **Output:** false
    **Explanation:** There is no valid way to split s.
    

**Example 2:**
    
    
    **Input:** s = "050043"
    **Output:** true
    **Explanation:** s can be split into ["05", "004", "3"] with numerical values [5,4,3].
    The values are in descending order with adjacent values differing by 1.
    

**Example 3:**
    
    
    **Input:** s = "9080701"
    **Output:** false
    **Explanation:** There is no valid way to split s.
    

**Constraints:**

  * `1 <= s.length <= 20`
  * `s` only consists of digits.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution1849_SplittingAStringIntoDescendingConsecutiveValues.java`](./Solution1849_SplittingAStringIntoDescendingConsecutiveValues.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach 1: Brute Force**

So my idea was to hop **i** digits at the time, if we reach to the end that means we found our answer.
**What do i mean by hop?**
Ex: "000908760"
\ti = 1 -> "0009" then "08" then "07" then "6" then "0" (It will find single digits) i.e 9..8..6..0
\ti = 2 -> "00090" then "87" then "60" (it will find double digits) i.e 90..87..60
\tSo if we reach till End that means we got our answer and return true
\t
**Tricky part of this problem**
*   **Zeros:** I considered the number after intial 0\'s i.e 00007 -> 7
*  **Gap of 1:** so to check that convert the number to long and subtract with prev itteration and diff should be 1
* \t**Edge case** 001: We check if prev is Long.max value that means this is the first digit and should not return true even we reach till end
* \t **Edge Case** 1009897: here if our i = 2 10..98..97 if i=3 then i=100..989..7 so using variable "width" to check if number is 10..100..10000 or power of 10 next number we search is i width shorter so if we find 100 we are nowlooking for 2 digit number instead of 3

Using long because there\'s a test case which int cannot parse
Hope it makes sense comment if you have any question.

**Approach 2 DFS**

Simply we start and keep finding the next substring(long) such that curr - next = 1 and the end if we reach to the last index we check if we found atleast 2 long
Ex: "9998" -> 9..99..98

_Explanation source: [original post](https://leetcode.com/problems/splitting-a-string-into-descending-consecutive-values/solutions/1186896/)_

```java
import java.util.*;

import java.math.BigInteger;

public class Solution1849_SplittingAStringIntoDescendingConsecutiveValues {
    public boolean splitString(String s) {
        for (int i = 0; i < s.length() - 1; i++) {
            BigInteger curValue = new BigInteger(s.substring(0, i + 1));
            if (backtrack(i + 1, s, curValue)) {
                return true;
            }
        }

        return false;
    }

    private boolean backtrack(int startIndex,
                              String s,
                              BigInteger lastValue) {
        if (startIndex >= s.length()) {
            return true;
        }

        for (int i = startIndex; i < s.length(); i++) {
            BigInteger curValue = new BigInteger(s.substring(startIndex, i + 1));
            if (lastValue.subtract(curValue).compareTo(BigInteger.ONE) == 0 &&
                    backtrack(i + 1, s, curValue)) {
                return true;
            }
        }

        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1849_SplittingAStringIntoDescendingConsecutiveValuesTest.java`](../../../../../../test/java/leetcode/backtracking/lc_1849_splitting_a_string_into_descending_consecutive_values/java/Solution1849_SplittingAStringIntoDescendingConsecutiveValuesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
