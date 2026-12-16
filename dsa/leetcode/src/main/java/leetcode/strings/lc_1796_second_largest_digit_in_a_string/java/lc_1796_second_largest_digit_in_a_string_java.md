<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1796 — Second Largest Digit in a String

### *Strings · Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1796** | 🟢 Easy | Hash Table, String | [`Solution1796_SecondLargestDigitInAString.java`](./Solution1796_SecondLargestDigitInAString.java) | [Open Problem](https://leetcode.com/problems/second-largest-digit-in-a-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an alphanumeric string `s`, return _the**second largest** numerical digit that appears in _`s` _, or_`-1` _if it does not exist_.

An **alphanumeric****** string is a string consisting of lowercase English letters and digits.

**Example 1:**
    
    
    **Input:** s = "dfa12321afd"
    **Output:** 2
    **Explanation:** The digits that appear in s are [1, 2, 3]. The second largest digit is 2.
    

**Example 2:**
    
    
    **Input:** s = "abc1111"
    **Output:** -1
    **Explanation:** The digits that appear in s are [1]. There is no second largest digit. 
    

**Constraints:**

  * `1 <= s.length <= 500`
  * `s` consists of only lowercase English letters and digits.

---

## ☕ Java Solutions

### 💡 Approach 1: ✅✅✅BEATS 100% RUNTIME⌛ & MEMORY🧠 | VERY EASY SOLUTION WITH EXPLANATION | (C++/Py3/java/JS)💌 — [`Solution1796_SecondLargestDigitInAString.java`](./Solution1796_SecondLargestDigitInAString.java)

#### 📝 Explanation

**Intuition**

The task is to find the second largest numeric digit from a given string.

Key Insight: We only care about numeric characters ('0'-'9') and their relative order of magnitude.
Optimization: Instead of storing all numbers, we keep track of the two largest unique digits (res and prev_res).

**Approach**

**Initialization**

res: Tracks the largest digit encountered so far, initialized to -1.
prev_res: Tracks the second-largest digit, initialized to -1.
Traverse the string character by character.

**Traversal and Conditions**

For each character, check if it's a digit using isdigit(s[i]).
If the digit is larger than the current res (largest digit), update prev_res to res (make the previous largest digit the second-largest) and then update res to the current digit.
If the digit is smaller than res but larger than prev_res, update prev_res to this digit.
Return the Result:

If no valid second-largest digit is found, prev_res remains -1, which is returned.

**Complexity**

**- Time complexity**

Traversal:
The algorithm loops through the string once, making the time complexity O(n), where n is the length of the string.
Digit Check:
isdigit() runs in constant time, so this doesn't affect the asymptotic complexity.

**- Space complexity**

The algorithm uses a constant amount of extra space (res and prev_res), so the space complexity is O(1).

_Explanation source: [original post](https://leetcode.com/problems/second-largest-digit-in-a-string/solutions/6261663/)_

```java
import java.util.*;

public class Solution1796_SecondLargestDigitInAString {
    public int secondHighest(String s) {
        int count = 1;
        for (char c = '9'; c >= '0'; c--) {
            if (s.indexOf(c) != -1) {
                if (count-- <= 0) {
                    return c - '0';
                }
            }
        }
        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1796_SecondLargestDigitInAStringTest.java`](../../../../../../test/java/leetcode/strings/lc_1796_second_largest_digit_in_a_string/java/Solution1796_SecondLargestDigitInAStringTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
