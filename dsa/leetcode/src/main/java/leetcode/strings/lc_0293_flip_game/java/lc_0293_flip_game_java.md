<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #293 — Flip Game

### *Strings · String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#293** | 🟢 Easy | String | [`Solution0293_FlipGame.java`](./Solution0293_FlipGame.java) | [Open Problem](https://leetcode.com/problems/flip-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/flip-game/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0293_FlipGame.java`](./Solution0293_FlipGame.java)

```java
import java.util.*;

public class Solution0293_FlipGame {
    public List<String> generatePossibleNextMoves(String currentState) {
        // List to store all possible next states after making one move.
        List<String> nextPossibleStates = new ArrayList<>();

        // Iterate through the 'currentState' string characters from left to right.
        for (int index = 0; index < currentState.length() - 1; ++index) {
            // If two adjacent characters of the 'currentState' string are '+', 
            // replace them with '-' and store the new state string.
            if (currentState.charAt(index) == '+' && currentState.charAt(index + 1) == '+') {
                String nextState = (
                    currentState.substring(0, index) + 
                    "--" + 
                    currentState.substring(index + 2)
                );
                nextPossibleStates.add(nextState);
            }
        }

        // Return 'nextPossibleStates' list.
        return nextPossibleStates;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0293_FlipGameTest.java`](../../../../../../test/java/leetcode/strings/lc_0293_flip_game/java/Solution0293_FlipGameTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
