<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2283 — Check if Number Has Equal Digit Count and Digit Value

### *Strings · Hash Table, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2283** | 🟢 Easy | Hash Table, String, Counting | [`Solution2283_CheckIfNumberHasEqualDigitCountAndDigitValue.java`](./Solution2283_CheckIfNumberHasEqualDigitCountAndDigitValue.java) | [Open Problem](https://leetcode.com/problems/check-if-number-has-equal-digit-count-and-digit-value/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** string `num` of length `n` consisting of digits.

Return `true` _if for**every** index _`i` _in the range_`0 <= i < n` _, the digit_`i` _occurs_`num[i]`_times in_`num` _, otherwise return_`false`.

**Example 1:**
    
    
    **Input:** num = "1210"
    **Output:** true
    **Explanation:**
    num[0] = '1'. The digit 0 occurs once in num.
    num[1] = '2'. The digit 1 occurs twice in num.
    num[2] = '1'. The digit 2 occurs once in num.
    num[3] = '0'. The digit 3 occurs zero times in num.
    The condition holds true for every index in "1210", so return true.
    

**Example 2:**
    
    
    **Input:** num = "030"
    **Output:** false
    **Explanation:**
    num[0] = '0'. The digit 0 should occur zero times, but actually occurs twice in num.
    num[1] = '3'. The digit 1 should occur three times, but actually occurs zero times in num.
    num[2] = '0'. The digit 2 occurs zero times in num.
    The indices 0 and 1 both violate the condition, so return false.
    

**Constraints:**

  * `n == num.length`
  * `1 <= n <= 10`
  * `num` consists of digits.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2283_CheckIfNumberHasEqualDigitCountAndDigitValue.java`](./Solution2283_CheckIfNumberHasEqualDigitCountAndDigitValue.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
     O(n) --> n = string length
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
     O(26) --> O(1)
**It\'s very easy and usefl solution for all of you to understand .. so please upvote**

_Explanation source: [original post](https://leetcode.com/problems/check-if-number-has-equal-digit-count-and-digit-value/solutions/4788538/)_

```java
import java.util.*;

public class Solution2283_CheckIfNumberHasEqualDigitCountAndDigitValue {
    public boolean digitCount(String num) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2283_CheckIfNumberHasEqualDigitCountAndDigitValueTest.java`](../../../../../../test/java/leetcode/strings/lc_2283_check_if_number_has_equal_digit_count_and_digit_value/java/Solution2283_CheckIfNumberHasEqualDigitCountAndDigitValueTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
