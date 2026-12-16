<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1417 — Reformat The String

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1417** | 🟢 Easy | String | [`Solution1417_ReformatTheString.java`](./Solution1417_ReformatTheString.java) | [Open Problem](https://leetcode.com/problems/reformat-the-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an alphanumeric string `s`. (**Alphanumeric string** is a string consisting of lowercase English letters and digits).

You have to find a permutation of the string where no letter is followed by another letter and no digit is followed by another digit. That is, no two adjacent characters have the same type.

Return _the reformatted string_ or return **an empty string** if it is impossible to reformat the string.

**Example 1:**
    
    
    **Input:** s = "a0b1c2"
    **Output:** "0a1b2c"
    **Explanation:** No two adjacent characters have the same type in "0a1b2c". "a0b1c2", "0a1b2c", "0c2a1b" are also valid permutations.
    

**Example 2:**
    
    
    **Input:** s = "leetcode"
    **Output:** ""
    **Explanation:** "leetcode" has only characters so we cannot separate them by digits.
    

**Example 3:**
    
    
    **Input:** s = "1229857369"
    **Output:** ""
    **Explanation:** "1229857369" has only digits so we cannot separate them by characters.
    

**Constraints:**

  * `1 <= s.length <= 500`
  * `s` consists of only lowercase English letters and/or digits.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy | Beats 99% | Java — [`Solution1417_ReformatTheString.java`](./Solution1417_ReformatTheString.java)

#### 📝 Explanation

**Approach**

- Convert the string `s` into a character array `sArr`
- Create two arrays `letters` and `numbers` with the same length as `s`
- Initialize two counters `lCounter` and `nCounter` to `0`
- Iterate through each character `ch` in `sArr`
	- If `ch` is a digit store it in `numbers[nCounter]` and increment `nCounter`
	- Otherwise store it in `letters[lCounter]` and increment `lCounter`
- Check if the absolute difference between `lCounter` and `nCounter` is greater than `1`
	- If `true` return an empty string since reformatting  is impossible
- Determine which type should start first:
	- Set `letterTurn` to `true` if there are at least as many letters as digits
- Iterate from `0` to `len - 1`
	- If `letterTurn` is true take the next letter from the end of `letters` and assign it to `sArr[i]`
	- Otherwise take the next number from the end of `numbers` and assign it to `sArr[i]`
	- Toggle `letterTurn` after each iteration to switch between letters and digits
- Return the newly formed string from `sArr`

**Complexity**

- Time complexity:
O(n) - Each character is visited a constant number of times

- Space complexity:
O(n) - Additional arrays `letters` and `numbers` are used to store separated characters

_Explanation source: [original post](https://leetcode.com/problems/reformat-the-string/solutions/7334524/)_

```java
import java.util.*;

public class Solution1417_ReformatTheString {
    public String reformat(String s) {

        int len = s.length();
        char[] sArr = s.toCharArray();
        char[] letters = new char[len];
        char[] numbers = new char [len];
        int lCounter = 0;
        int nCounter = 0;

        for (char  ch : sArr) {
            if (Character.isDigit(ch)) {
                numbers[nCounter++] = ch;
            } else {
                letters[lCounter++] = ch;
            }
        }

        if (Math.abs(lCounter - nCounter) > 1) {
            return "";
        }
        
        boolean letterTurn = lCounter >= nCounter;
        
        for (int i = 0; i < len; i++) {
            if (letterTurn) {
                sArr[i] = letters[--lCounter];
            } else {
                sArr[i] = numbers[--nCounter];
            }
            letterTurn = !letterTurn;
        }

        return new String(sArr);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1417_ReformatTheStringTest.java`](../../../../../../test/java/leetcode/strings/lc_1417_reformat_the_string/java/Solution1417_ReformatTheStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
