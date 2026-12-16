<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1694 — Reformat Phone Number

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1694** | 🟢 Easy | String | [`Solution1694_ReformatPhoneNumber.java`](./Solution1694_ReformatPhoneNumber.java) | [Open Problem](https://leetcode.com/problems/reformat-phone-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a phone number as a string `number`. `number` consists of digits, spaces `' '`, and/or dashes `'-'`.

You would like to reformat the phone number in a certain manner. Firstly, **remove** all spaces and dashes. Then, **group** the digits from left to right into blocks of length 3 **until** there are 4 or fewer digits. The final digits are then grouped as follows:

  * 2 digits: A single block of length 2.
  * 3 digits: A single block of length 3.
  * 4 digits: Two blocks of length 2 each.



The blocks are then joined by dashes. Notice that the reformatting process should **never** produce any blocks of length 1 and produce **at most** two blocks of length 2.

Return _the phone number after formatting._

**Example 1:**
    
    
    **Input:** number = "1-23-45 6"
    **Output:** "123-456"
    **Explanation:** The digits are "123456".
    Step 1: There are more than 4 digits, so group the next 3 digits. The 1st block is "123".
    Step 2: There are 3 digits remaining, so put them in a single block of length 3. The 2nd block is "456".
    Joining the blocks gives "123-456".
    

**Example 2:**
    
    
    **Input:** number = "123 4-567"
    **Output:** "123-45-67"
    **Explanation:** The digits are "1234567".
    Step 1: There are more than 4 digits, so group the next 3 digits. The 1st block is "123".
    Step 2: There are 4 digits left, so split them into two blocks of length 2. The blocks are "45" and "67".
    Joining the blocks gives "123-45-67".
    

**Example 3:**
    
    
    **Input:** number = "123 4-5678"
    **Output:** "123-456-78"
    **Explanation:** The digits are "12345678".
    Step 1: The 1st block is "123".
    Step 2: The 2nd block is "456".
    Step 3: There are 2 digits left, so put them in a single block of length 2. The 3rd block is "78".
    Joining the blocks gives "123-456-78".
    

**Constraints:**

  * `2 <= number.length <= 100`
  * `number` consists of digits and the characters `'-'` and `' '`.
  * There are at least **two** digits in `number`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1694_ReformatPhoneNumber.java`](./Solution1694_ReformatPhoneNumber.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

One regex to remove non-digits, another to insert dashes.

Python:

Java:

C++:

_Explanation source: [original post](https://leetcode.com/problems/reformat-phone-number/solutions/979806/)_

```java
import java.util.*;

public class Solution1694_ReformatPhoneNumber {
    public String reformatNumber(String number) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1694_ReformatPhoneNumberTest.java`](../../../../../../test/java/leetcode/strings/lc_1694_reformat_phone_number/java/Solution1694_ReformatPhoneNumberTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
