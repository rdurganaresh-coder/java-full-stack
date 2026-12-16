<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2810 — Faulty Keyboard

### *Strings · String, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2810** | 🟢 Easy | String, Simulation | [`Solution2810_FaultyKeyboard.java`](./Solution2810_FaultyKeyboard.java) | [Open Problem](https://leetcode.com/problems/faulty-keyboard/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Your laptop keyboard is faulty, and whenever you type a character `'i'` on it, it reverses the string that you have written. Typing other characters works as expected.

You are given a **0-indexed** string `s`, and you type each character of `s` using your faulty keyboard.

Return _the final string that will be present on your laptop screen._

**Example 1:**
    
    
    **Input:** s = "string"
    **Output:** "rtsng"
    **Explanation:** 
    After typing first character, the text on the screen is "s".
    After the second character, the text is "st". 
    After the third character, the text is "str".
    Since the fourth character is an 'i', the text gets reversed and becomes "rts".
    After the fifth character, the text is "rtsn". 
    After the sixth character, the text is "rtsng". 
    Therefore, we return "rtsng".
    

**Example 2:**
    
    
    **Input:** s = "poiinter"
    **Output:** "ponter"
    **Explanation:** 
    After the first character, the text on the screen is "p".
    After the second character, the text is "po". 
    Since the third character you type is an 'i', the text gets reversed and becomes "op". 
    Since the fourth character you type is an 'i', the text gets reversed and becomes "po".
    After the fifth character, the text is "pon".
    After the sixth character, the text is "pont". 
    After the seventh character, the text is "ponte". 
    After the eighth character, the text is "ponter". 
    Therefore, we return "ponter".

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` consists of lowercase English letters.
  * `s[0] != 'i'`

---

## ☕ Java Solutions

### 💡 Approach 1: 😼 2 Approaches: Simulation using StringBuilder vs char Array (Beats 100%) — [`Solution2810_FaultyKeyboard.java`](./Solution2810_FaultyKeyboard.java)

#### 📝 Explanation

**Idea 1**

We can just use Simulation for the given constraints. We can either use the `StringBuilder` class for simplicity with built-in functions for reversing and appending.

**Using StringBuilder**

- Time complexity: $O(n)$
- Space complexity: $O(n)$

**Idea 2**

Using a StringBuilder has some overhead, we can manage the char array ourselves to optimize our solution. Then return `new String(char[], start, end)`. The most important realization is, that we need to use 2 pointers, one for the result char array and one for the input String, as they don't stay the same after parsing the first `i`.

**Using Char Array**

- Time complexity: $O(n)$
- Space complexity: $O(n)$

**Please Upvote**

_It helps a lot_

_Explanation source: [original post](https://leetcode.com/problems/faulty-keyboard/solutions/8482385/)_

```java
import java.util.*;

public class Solution2810_FaultyKeyboard {
    public String finalString(String s) {
        StringBuilder sb = new StringBuilder(s.length());
        for(char c : s.toCharArray()) {
            if(c == 'i') {
                sb.reverse();
                continue;
            }
            sb.append(c);
        }
        return sb.toString();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2810_FaultyKeyboardTest.java`](../../../../../../test/java/leetcode/strings/lc_2810_faulty_keyboard/java/Solution2810_FaultyKeyboardTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
