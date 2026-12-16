<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2259 — Remove Digit From Number to Maximize Result

### *Strings · String, Greedy, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2259** | 🟢 Easy | String, Greedy, Enumeration | [`Solution2259_RemoveDigitFromNumberToMaximizeResult.java`](./Solution2259_RemoveDigitFromNumberToMaximizeResult.java) | [Open Problem](https://leetcode.com/problems/remove-digit-from-number-to-maximize-result/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `number` representing a **positive integer** and a character `digit`.

Return _the resulting string after removing**exactly one occurrence** of _`digit` _from_`number` _such that the value of the resulting string in**decimal** form is **maximized**_. The test cases are generated such that `digit` occurs at least once in `number`.

**Example 1:**
    
    
    **Input:** number = "123", digit = "3"
    **Output:** "12"
    **Explanation:** There is only one '3' in "123". After removing '3', the result is "12".
    

**Example 2:**
    
    
    **Input:** number = "1231", digit = "1"
    **Output:** "231"
    **Explanation:** We can remove the first '1' to get "231" or remove the second '1' to get "123".
    Since 231 > 123, we return "231".
    

**Example 3:**
    
    
    **Input:** number = "551", digit = "5"
    **Output:** "51"
    **Explanation:** We can remove either the first or second '5' from "551".
    Both result in the string "51".
    

**Constraints:**

  * `2 <= number.length <= 100`
  * `number` consists of digits from `'1'` to `'9'`.
  * `digit` is a digit from `'1'` to `'9'`.
  * `digit` occurs at least once in `number`.

---

## ☕ Java Solutions

### 💡 Approach 1: 2MS 🥈 || 7 LINE CODE 🎯 || 🌟JAVA ☕ — [`Solution2259_RemoveDigitFromNumberToMaximizeResult.java`](./Solution2259_RemoveDigitFromNumberToMaximizeResult.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

My repositories with leetcode problems solving - [Java](https://github.com/FLlGHT/algorithms/tree/master/j-algorithms/src/main/java),  [C++](https://github.com/FLlGHT/algorithms/tree/master/c-algorithms/src/main/c%2B%2B)

_Explanation source: [original post](https://leetcode.com/problems/remove-digit-from-number-to-maximize-result/solutions/1997475/)_

```java
import java.util.*;

public class Solution2259_RemoveDigitFromNumberToMaximizeResult {
    public String removeDigit(String number, char digit) {
         String maxResult = ""; 

        for (int i = 0; i < number.length(); i++) {
            if (number.charAt(i) == digit) {
                String candidate = number.substring(0, i) + number.substring(i + 1);

                if (candidate.compareTo(maxResult) > 0) {
                    maxResult = candidate; 
                }
            }
        }

        return maxResult;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2259_RemoveDigitFromNumberToMaximizeResultTest.java`](../../../../../../test/java/leetcode/strings/lc_2259_remove_digit_from_number_to_maximize_result/java/Solution2259_RemoveDigitFromNumberToMaximizeResultTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
