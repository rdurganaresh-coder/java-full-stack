<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #1678 — Goal Parser Interpretation

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1678** | 🟢 Easy | String | [`Solution1678_GoalParserInterpretation.java`](./Solution1678_GoalParserInterpretation.java) | [Open Problem](https://leetcode.com/problems/goal-parser-interpretation/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You own a **Goal Parser** that can interpret a string `command`. The `command` consists of an alphabet of `"G"`, `"()"` and/or `"(al)"` in some order. The Goal Parser will interpret `"G"` as the string `"G"`, `"()"` as the string `"o"`, and `"(al)"` as the string `"al"`. The interpreted strings are then concatenated in the original order.

Given the string `command`, return _the**Goal Parser** 's interpretation of _`command`.

**Example 1:**
    
    
    **Input:** command = "G()(al)"
    **Output:** "Goal"
    **Explanation:** The Goal Parser interprets the command as follows:
    G -> G
    () -> o
    (al) -> al
    The final concatenated result is "Goal".
    

**Example 2:**
    
    
    **Input:** command = "G()()()()(al)"
    **Output:** "Gooooal"
    

**Example 3:**
    
    
    **Input:** command = "(al)G(al)()()G"
    **Output:** "alGalooG"
    

**Constraints:**

  * `1 <= command.length <= 100`
  * `command` consists of `"G"`, `"()"`, and/or `"(al)"` in some order.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1678_GoalParserInterpretation.java`](./Solution1678_GoalParserInterpretation.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Runtime: 0 ms, faster than 100.00% of Java online submissions for Goal Parser Interpretation.
Memory Usage: 37.4 MB, less than 69.26% of Java online submissions for Goal Parser Interpretation.

Note: using StringBuilder reduce time from 1ms to 0ms.

_Explanation source: [original post](https://leetcode.com/problems/goal-parser-interpretation/solutions/975844/)_

```java
import java.util.*;

public class Solution1678_GoalParserInterpretation {
    public String interpret(String command) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1678_GoalParserInterpretationTest.java`](../../../../../../test/java/leetcode/strings/lc_1678_goal_parser_interpretation/java/Solution1678_GoalParserInterpretationTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
