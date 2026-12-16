<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2383 — Minimum Hours of Training to Win a Competition

### *Arrays, Hashing & Greedy · Array, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2383** | 🟢 Easy | Array, Greedy | [`Solution2383_MinimumHoursOfTrainingToWinACompetition.java`](./Solution2383_MinimumHoursOfTrainingToWinACompetition.java) | [Open Problem](https://leetcode.com/problems/minimum-hours-of-training-to-win-a-competition/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are entering a competition, and are given two **positive** integers `initialEnergy` and `initialExperience` denoting your initial energy and initial experience respectively.

You are also given two **0-indexed** integer arrays `energy` and `experience`, both of length `n`.

You will face `n` opponents **in order**. The energy and experience of the `i^th` opponent is denoted by `energy[i]` and `experience[i]` respectively. When you face an opponent, you need to have both **strictly** greater experience and energy to defeat them and move to the next opponent if available.

Defeating the `i^th` opponent **increases** your experience by `experience[i]`, but **decreases** your energy by `energy[i]`.

Before starting the competition, you can train for some number of hours. After each hour of training, you can **either** choose to increase your initial experience by one, or increase your initial energy by one.

Return _the**minimum** number of training hours required to defeat all _`n` _opponents_.

**Example 1:**
    
    
    **Input:** initialEnergy = 5, initialExperience = 3, energy = [1,4,3,2], experience = [2,6,3,1]
    **Output:** 8
    **Explanation:** You can increase your energy to 11 after 6 hours of training, and your experience to 5 after 2 hours of training.
    You face the opponents in the following order:
    - You have more energy and experience than the 0^th opponent so you win.
      Your energy becomes 11 - 1 = 10, and your experience becomes 5 + 2 = 7.
    - You have more energy and experience than the 1^st opponent so you win.
      Your energy becomes 10 - 4 = 6, and your experience becomes 7 + 6 = 13.
    - You have more energy and experience than the 2^nd opponent so you win.
      Your energy becomes 6 - 3 = 3, and your experience becomes 13 + 3 = 16.
    - You have more energy and experience than the 3^rd opponent so you win.
      Your energy becomes 3 - 2 = 1, and your experience becomes 16 + 1 = 17.
    You did a total of 6 + 2 = 8 hours of training before the competition, so we return 8.
    It can be proven that no smaller answer exists.
    

**Example 2:**
    
    
    **Input:** initialEnergy = 2, initialExperience = 4, energy = [1], experience = [3]
    **Output:** 0
    **Explanation:** You do not need any additional energy or experience to win the competition, so we return 0.
    

**Constraints:**

  * `n == energy.length == experience.length`
  * `1 <= n <= 100`
  * `1 <= initialEnergy, initialExperience, energy[i], experience[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2383_MinimumHoursOfTrainingToWinACompetition.java`](./Solution2383_MinimumHoursOfTrainingToWinACompetition.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Any suggestions and improvements are always welcome*.**
___________________
_________________
***Q2383. Minimum Hours of Training to Win a Competition***
____________________________________________________________________________________________________________________
____________________________________________________________________________________________________________________
\u2705 **Python  Code** :

____________________________________________________________________________________________________________________
____________________________________________________________________________________________________________________

\u2705 **Java Code** :

____________________________________________________________________________________________________________________
____________________________________________________________________________________________________________________
\u2705 **C++  Code** :

____________________________________________________________________________________________________________________
____________________________________________________________________________________________________________________
For any questions, or discussions, comment below. \uD83D\uDC47\uFE0F

_Explanation source: [original post](https://leetcode.com/problems/minimum-hours-of-training-to-win-a-competition/solutions/2600984/)_

```java
import java.util.*;

public class Solution2383_MinimumHoursOfTrainingToWinACompetition {
    public int minNumberOfHours(int initialEnergy, int initialExperience, int[] energy, int[] experience) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2383_MinimumHoursOfTrainingToWinACompetitionTest.java`](../../../../../../test/java/leetcode/arrays/lc_2383_minimum_hours_of_training_to_win_a_competition/java/Solution2383_MinimumHoursOfTrainingToWinACompetitionTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
