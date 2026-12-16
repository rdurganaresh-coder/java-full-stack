<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1544 — Make The String Great

### *Stacks & Queues · String, Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1544** | 🟢 Easy | String, Stack | [`Solution1544_MakeTheStringGreat.java`](./Solution1544_MakeTheStringGreat.java) | [Open Problem](https://leetcode.com/problems/make-the-string-great/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s` of lower and upper case English letters.

A good string is a string which doesn't have **two adjacent characters** `s[i]` and `s[i + 1]` where:

  * `0 <= i <= s.length - 2`
  * `s[i]` is a lower-case letter and `s[i + 1]` is the same letter but in upper-case or **vice-versa**.



To make the string good, you can choose **two adjacent** characters that make the string bad and remove them. You can keep doing this until the string becomes good.

Return _the string_ after making it good. The answer is guaranteed to be unique under the given constraints.

**Notice** that an empty string is also good.

**Example 1:**
    
    
    **Input:** s = "leEeetcode"
    **Output:** "leetcode"
    **Explanation:** In the first step, either you choose i = 1 or i = 2, both will result "leEeetcode" to be reduced to "leetcode".
    

**Example 2:**
    
    
    **Input:** s = "abBAcC"
    **Output:** ""
    **Explanation:** We have many possible scenarios, and all lead to the same answer. For example:
    "abBAcC" --> "aAcC" --> "cC" --> ""
    "abBAcC" --> "abBA" --> "aA" --> ""
    

**Example 3:**
    
    
    **Input:** s = "s"
    **Output:** "s"
    

**Constraints:**

  * `1 <= s.length <= 100`
  * `s` contains only lower and upper case English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1544_MakeTheStringGreat.java`](./Solution1544_MakeTheStringGreat.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

**The problem can be approached using a stack data structure. By iterating through the string, we can check adjacent characters. If they form a `"bad pair"` according to the given conditions, we remove them from consideration. We repeat this process until no more bad pairs are found.**

---
**Approach**

**1. Initialize an empty stack.**

**2. Iterate through each character in the input string.**

**3. For each character, check if it forms a bad pair with the top character of the stack. If it does, pop the character from the stack.**

**4. If the character doesn\'t form a bad pair, push it onto the stack.**

**5. Finally, join the characters left in the stack to form the resultant string.**

---

**Complexity**

- ## Time complexity:
**We iterate through each character of the input string once, resulting in a time complexity of $$O(n)$$, where n is the length of the string.**

- ## Space complexity:
**We utilize a stack to store characters. In the worst-case scenario, we might end up storing all characters in the stack. Therefore, the space complexity is $$O(n)$$, where n is the length of the string.**

---

_Explanation source: [original post](https://leetcode.com/problems/make-the-string-great/solutions/4975146/)_

```java
import java.util.*;

public class Solution1544_MakeTheStringGreat {
    public String makeGood(String s) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1544_MakeTheStringGreatTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1544_make_the_string_great/java/Solution1544_MakeTheStringGreatTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
