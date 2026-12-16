<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #3340 — Check Balanced String

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3340** | 🟢 Easy | String | [`Solution3340_CheckBalancedString.java`](./Solution3340_CheckBalancedString.java) | [Open Problem](https://leetcode.com/problems/check-balanced-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `num` consisting of only digits. A string of digits is called **balanced** if the sum of the digits at even indices is equal to the sum of digits at odd indices.

Return `true` if `num` is **balanced** , otherwise return `false`.

**Example 1:**

**Input:** num = "1234"

**Output:** false

**Explanation:**

  * The sum of digits at even indices is `1 + 3 == 4`, and the sum of digits at odd indices is `2 + 4 == 6`.
  * Since 4 is not equal to 6, `num` is not balanced.



**Example 2:**

**Input:** num = "24123"

**Output:** true

**Explanation:**

  * The sum of digits at even indices is `2 + 1 + 3 == 6`, and the sum of digits at odd indices is `4 + 2 == 6`.
  * Since both are equal the `num` is balanced.



**Constraints:**

  * `2 <= num.length <= 100`
  * `num` consists of digits only

---

## ☕ Java Solutions

### 💡 Approach 1: ✅ Fast and Clear with Beautiful Explanation — [`Solution3340_CheckBalancedString.java`](./Solution3340_CheckBalancedString.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.
**Approach**

**The Problem: Balanced String of Digits**

Imagine you have a string of numbers, like "123456".  The task is to check if the sum of digits at *even* positions equals the sum of digits at *odd* positions.  If they are equal, the string is "balanced"! ⚖️

**Example:**

*   String: "123456"
    *   Even positions (0, 2, 4): 1 + 3 + 5 = 9
    *   Odd positions (1, 3, 5): 2 + 4 + 6 = 12
    *   Not balanced (9 != 12)
*   String: "1213"
    *   Even positions: 1 + 1 = 2
    *   Odd positions: 2 + 3 = 5
    *   Not balanced (2 != 5)

**The Java Code Explained:**

**Line-by-Line Breakdown:**

1.  `int evenSum = 0;` & `int oddSum = 0;`:  We start with two variables to keep track of the sums. Initialize them to zero.
2.  `for (int i = 0; i < num.length(); i++) { ... }`:  A loop goes through each character (digit) in the string.
3.  `int digit = num.charAt(i) - '0';`:  This is a common trick in Java! `num.charAt(i)` gives you the character at position `i` (e.g., '1', '2', etc.).  Subtracting `'0'` (the character zero) converts the character representation of a digit to its integer value. For example, '1' - '0' results in the integer 1.
4.  `if (i % 2 == 0) { ... } else { ... }`:  This checks if the current position (`i`) is even or odd. The `%` operator gives you the remainder after division.
    *   If `i` is even (remainder is 0), we add the digit to `evenSum`.
    *   Otherwise (if `i` is odd), we add the digit to `oddSum`.
5.  `return evenSum == oddSum;`:  After the loop, we simply compare the two sums.  If they are equal, the function returns `true` (the string is balanced); otherwise, it returns `false`. 😥

**In simpler words:**

The code loops through the string, digit by digit. It adds even-indexed digits to one sum and odd-indexed digits to another sum. Finally, it returns `true` if the sums are equal, and `false` otherwise.  It's a straightforward way to implement the problem's logic.👍

_Explanation source: [original post](https://leetcode.com/problems/check-balanced-string/solutions/6730597/)_

```java
import java.util.*;

public class Solution3340_CheckBalancedString {
    public boolean isBalanced(String num) {
        int evenSum = 0;  // Sum of digits at even positions
        int oddSum = 0;   // Sum of digits at odd positions

        for (int i = 0; i < num.length(); i++) {
            int digit = num.charAt(i) - '0'; // Convert char to int

            if (i % 2 == 0) { // Even position
                evenSum += digit;
            } else {          // Odd position
                oddSum += digit;
            }
        }

        return evenSum == oddSum; // Check if the sums are equal
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3340_CheckBalancedStringTest.java`](../../../../../../test/java/leetcode/strings/lc_3340_check_balanced_string/java/Solution3340_CheckBalancedStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
