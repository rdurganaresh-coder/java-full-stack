<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #420 — Strong Password Checker

### *Heaps & Priority Queues · String, Greedy, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#420** | 🔴 Hard | String, Greedy, Heap (Priority Queue) | [`Solution0420_StrongPasswordChecker.java`](./Solution0420_StrongPasswordChecker.java) | [Open Problem](https://leetcode.com/problems/strong-password-checker/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A password is considered strong if the below conditions are all met:

  * It has at least `6` characters and at most `20` characters.
  * It contains at least **one lowercase** letter, at least **one uppercase** letter, and at least **one digit**.
  * It does not contain three repeating characters in a row (i.e., `"B _**aaa**_ bb0"` is weak, but `"B** _aa_** b _**a**_ 0"` is strong).



Given a string `password`, return _the minimum number of steps required to make`password` strong. If `password` is already strong, return `0`._

In one step, you can:

  * Insert one character to `password`,
  * Delete one character from `password`, or
  * Replace one character of `password` with another character.



**Example 1:**
    
    
    **Input:** password = "a"
    **Output:** 5
    

**Example 2:**
    
    
    **Input:** password = "aA1"
    **Output:** 3
    

**Example 3:**
    
    
    **Input:** password = "1337C0d3"
    **Output:** 0
    

**Constraints:**

  * `1 <= password.length <= 50`
  * `password` consists of letters, digits, dot `'.'` or exclamation mark `'!'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0420_StrongPasswordChecker.java`](./Solution0420_StrongPasswordChecker.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

The code is a solution to the "Strong Password Checker" problem, which asks for the minimum number of changes needed to make a given password strong. A strong password is defined as one that satisfies the following criteria:

Has at least 6 characters and at most 20 characters.
Contains at least one lowercase letter, at least one uppercase letter, and at least one digit.
Doesn\'t contain three repeating characters in a row.
The code starts by initializing a variable "missing_type" to 3, which represents the number of character types (lowercase, uppercase, digit) that are missing from the password. It then checks for the presence of each of these types in the password and subtracts from missing_type accordingly.

Next, the code checks for repeating characters in the password using a while loop that iterates through the password. If three characters in a row are found, the length of the repeating sequence is calculated and change is incremented by the number of changes needed to make the sequence valid (i.e. length / 3). If the length is a multiple of 3, one is incremented; if it\'s one more than a multiple of 3, two is incremented; otherwise, no counter is incremented. The purpose of these counters will become clear later.

After checking for repeating characters, the code checks the length of the password to determine the appropriate action to take. If the password is less than 6 characters long, the minimum number of changes needed is the maximum of missing_type and 6 - len(s). If the password is between 6 and 20 characters long, the minimum number of changes needed is the maximum of missing_type and change. If the password is longer than 20 characters, some characters must be deleted to make it valid. The code calculates the number of characters to delete (delete) and then subtracts from change the number of sequences of length 3 that can be turned into sequences of length 2 by deleting one character (one), the number of sequences of length 3 that can be turned into sequences of length 1 by deleting two characters (two), and the number of remaining characters that can be turned into sequences of length 1 by deleting three characters (max(delete - one - 2 * two, 0) / 3). Finally, the minimum number of changes needed is delete plus the maximum of missing_type and change.

In summary, the code checks for missing character types and repeating character sequences and then calculates the minimum number of changes needed to make the password strong.

This code is also a solution to the "Strong Password Checker" problem. It uses a different approach than the previous solution.

The code first calculates the number of deletions needed to make the string valid (deleteTarget) and the number of characters that must be added to make the string valid (addTarget). It also initializes variables to keep track of the number of deletions, additions, and replacements needed, as well as whether the string needs an uppercase letter, a lowercase letter, and a digit.

In the first part of the code, the code handles the case where the length of the string is less than or equal to 20. It uses a sliding window approach to check for repeating substrings of length 3. If a repeating substring is found, the code either adds a character to break the repetition (if possible and if the number of characters to add is less than the number of characters needed to make the string valid), or replaces the substring with a different substring (to avoid three repeating characters). The function then returns the maximum of the number of characters to add and the number of replacements needed, plus the number of missing character types.

In the second part of the code, the code handles the case where the length of the string is greater than 20. It first creates a vector of unordered maps to record the lengths and frequencies of repeating substrings with lengths modulo 3 equal to 0, 1, and 2. It uses a loop to iterate through the string and record the frequencies of repeating substrings. It then attempts to delete characters to minimize the number of replacements needed. The code tries to delete characters from substrings with lengths modulo 3 equal to 0, then substrings with lengths modulo 3 equal to 1, and finally substrings with lengths modulo 3 equal to 2. Each deletion decreases the number of replacements needed by 1. The code then calculates the maximum number of deletions that can be made by deleting characters in groups of three. Finally, the function returns the sum of the number of deletions needed and the maximum of the number of replacements needed and the number of missing character types.

In summary, this code calculates the minimum number of changes needed to make the password strong by first checking for missing character types and repeating substrings and then using deletions, additions, and replacements to make the password valid.

_Explanation source: [original post](https://leetcode.com/problems/strong-password-checker/solutions/2342184/)_

```java
import java.util.*;

public class Solution0420_StrongPasswordChecker {
    public int strongPasswordChecker(String password) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0420_StrongPasswordCheckerTest.java`](../../../../../../test/java/leetcode/heaps/lc_0420_strong_password_checker/java/Solution0420_StrongPasswordCheckerTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
