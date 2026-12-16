<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #818 — Race Car

### *Dynamic Programming · Dynamic Programming, Heuristic Search, A* Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#818** | 🔴 Hard | Dynamic Programming, Heuristic Search, A* Search | [`Solution0818_RaceCar.java`](./Solution0818_RaceCar.java) | [Open Problem](https://leetcode.com/problems/race-car/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Your car starts at position `0` and speed `+1` on an infinite number line. Your car can go into negative positions. Your car drives automatically according to a sequence of instructions `'A'` (accelerate) and `'R'` (reverse):

  * When you get an instruction `'A'`, your car does the following: 
    * `position += speed`
    * `speed *= 2`
  * When you get an instruction `'R'`, your car does the following: 
    * If your speed is positive then `speed = -1`
    * otherwise `speed = 1`
Your position stays the same.



For example, after commands `"AAR"`, your car goes to positions `0 --> 1 --> 3 --> 3`, and your speed goes to `1 --> 2 --> 4 --> -1`.

Given a target position `target`, return _the length of the shortest sequence of instructions to get there_.

**Example 1:**
    
    
    **Input:** target = 3
    **Output:** 2
    **Explanation:** 
    The shortest instruction sequence is "AA".
    Your position goes from 0 --> 1 --> 3.
    

**Example 2:**
    
    
    **Input:** target = 6
    **Output:** 5
    **Explanation:** 
    The shortest instruction sequence is "AAARA".
    Your position goes from 0 --> 1 --> 3 --> 7 --> 7 --> 6.
    

**Constraints:**

  * `1 <= target <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0818_RaceCar.java`](./Solution0818_RaceCar.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

The DP Solutions are fast, but make my brain hurt. Code readability makes it easier to understand and maintain, even if new developers join a project.
Here is a BFS solution adapted from the python version from this YT video:

_Explanation source: [original post](https://leetcode.com/problems/race-car/solutions/2722348/)_

```java
import java.util.*;

public class Solution0818_RaceCar {
    public int racecar(int target) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0818_RaceCarTest.java`](../../../../../../test/java/leetcode/dp/lc_0818_race_car/java/Solution0818_RaceCarTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
