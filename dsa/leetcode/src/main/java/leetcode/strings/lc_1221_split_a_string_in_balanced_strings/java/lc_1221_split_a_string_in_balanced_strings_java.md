<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1221 — Split a String in Balanced Strings

### *Strings · String, Greedy, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1221** | 🟢 Easy | String, Greedy, Counting | [`Solution1221_SplitAStringInBalancedStrings.java`](./Solution1221_SplitAStringInBalancedStrings.java) | [Open Problem](https://leetcode.com/problems/split-a-string-in-balanced-strings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

**Balanced** strings are those that have an equal quantity of `'L'` and `'R'` characters.

Given a **balanced** string `s`, split it into some number of substrings such that:

  * Each substring is balanced.



Return _the**maximum** number of balanced strings you can obtain._

**Example 1:**
    
    
    **Input:** s = "RLRRLLRLRL"
    **Output:** 4
    **Explanation:** s can be split into "RL", "RRLL", "RL", "RL", each substring contains same number of 'L' and 'R'.
    

**Example 2:**
    
    
    **Input:** s = "RLRRRLLRLL"
    **Output:** 2
    **Explanation:** s can be split into "RL", "RRRLLRLL", each substring contains same number of 'L' and 'R'.
    Note that s cannot be split into "RL", "RR", "RL", "LR", "LL", because the 2^nd and 5^th substrings are not balanced.

**Example 3:**
    
    
    **Input:** s = "LLLLRRRR"
    **Output:** 1
    **Explanation:** s can be split into "LLLLRRRR".
    

**Constraints:**

  * `2 <= s.length <= 1000`
  * `s[i]` is either `'L'` or `'R'`.
  * `s` is a **balanced** string.

---

## ☕ Java Solutions

### 💡 Approach 1: Cpp / Java || 🫅Greedy || 👍100% beats || easy to understand — [`Solution1221_SplitAStringInBalancedStrings.java`](./Solution1221_SplitAStringInBalancedStrings.java)

#### 📝 Explanation

**Intuition**

We are given a string `s` containing only characters `'L'` and `'R'`. The goal is to split the string into the **maximum number of balanced substrings**, where a balanced substring has the same number of `'L'` and `'R'`.

An intuitive approach is to track the balance between the number of Ls and Rs as we iterate through the string. Whenever the balance returns to zero, it means we've found a valid balanced substring.

---
**Approach**

We initialize a counter `x` to keep track of the balance:
- Increment `x` when we see an `'L'`
- Decrement `x` when we see an `'R'`
- Whenever `x` becomes 0, it means we've found a balanced substring, so we increment our result counter `count`.

This approach ensures a linear scan and greedy splitting as soon as we find a valid balanced part.

---
**Complexity**

- **Time complexity:**
  $$O(n)$$ — We iterate through the string once.

- **Space complexity:**
  $$O(1)$$ — Only a few integer variables are used.

---

---

_Explanation source: [original post](https://leetcode.com/problems/split-a-string-in-balanced-strings/solutions/6734424/)_

```java
import java.util.*;

public class Solution1221_SplitAStringInBalancedStrings {
    public int balancedStringSplit(String s) {
        int balance = 0;
        int count = 0;
        for (char c : s.toCharArray()) {
            if (c == 'L') balance++;
            else if (c == 'R') balance--;
            if (balance == 0) count++;
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1221_SplitAStringInBalancedStringsTest.java`](../../../../../../test/java/leetcode/strings/lc_1221_split_a_string_in_balanced_strings/java/Solution1221_SplitAStringInBalancedStringsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
