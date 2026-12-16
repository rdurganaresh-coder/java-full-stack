<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1328 — Break a Palindrome

### *Strings · String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1328** | 🟡 Medium | String, Greedy | [`Solution1328_BreakAPalindrome.java`](./Solution1328_BreakAPalindrome.java) | [Open Problem](https://leetcode.com/problems/break-a-palindrome/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a palindromic string of lowercase English letters `palindrome`, replace **exactly one** character with any lowercase English letter so that the resulting string is **not** a palindrome and that it is the **lexicographically smallest** one possible.

Return _the resulting string. If there is no way to replace a character to make it not a palindrome, return an**empty string**._

A string `a` is lexicographically smaller than a string `b` (of the same length) if in the first position where `a` and `b` differ, `a` has a character strictly smaller than the corresponding character in `b`. For example, `"abcc"` is lexicographically smaller than `"abcd"` because the first position they differ is at the fourth character, and `'c'` is smaller than `'d'`.

**Example 1:**
    
    
    **Input:** palindrome = "abccba"
    **Output:** "aaccba"
    **Explanation:** There are many ways to make "abccba" not a palindrome, such as "_z_ bccba", "a _a_ ccba", and "ab _a_ cba".
    Of all the ways, "aaccba" is the lexicographically smallest.
    

**Example 2:**
    
    
    **Input:** palindrome = "a"
    **Output:** ""
    **Explanation:** There is no way to replace a single character to make "a" not a palindrome, so return an empty string.
    

**Constraints:**

  * `1 <= palindrome.length <= 1000`
  * `palindrome` consists of only lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Break a Palindrome | Animation + Visualization | Easy Greedy Solution — [`Solution1328_BreakAPalindrome.java`](./Solution1328_BreakAPalindrome.java)

#### 📝 Explanation

**Steps**

1. If the string has only one character, return `""`.
2. Convert the string into a character array.
3. Check only the first half of the string.
4. Find the first character that is not `'a'`.
5. Change that character to `'a'` and return the result.
6. If all characters in the first half are `'a'`, change the last character to `'b'`.
7. Return the resulting string.

**Complexity**

- Time complexity: **O(n)**
- Space complexity: **O(n)**

**Java**

_Explanation source: [original post](https://leetcode.com/problems/break-a-palindrome/solutions/8470711/)_

```java
import java.util.*;

public class Solution1328_BreakAPalindrome {
    public String breakPalindrome(String str) {

        if (str.length() == 1) {
            return "";
        }

        char[] arr = str.toCharArray();

        for (int i = 0; i < arr.length / 2; i++) {

            if (arr[i] != 'a') {
                arr[i] = 'a';
                return new String(arr);
            }
        }

        arr[arr.length - 1] = 'b';

        return new String(arr);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1328_BreakAPalindromeTest.java`](../../../../../../test/java/leetcode/strings/lc_1328_break_a_palindrome/java/Solution1328_BreakAPalindromeTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
