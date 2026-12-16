<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #365 — Water and Jug Problem

### *Bit Manipulation & Math · Math, Depth-First Search, Breadth-First Search, Bézout's Lemma, Euclidean Algorithm, Greatest Common Divisor, Extended Euclidean Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#365** | 🟡 Medium | Math, Depth-First Search, Breadth-First Search, Bézout's Lemma, Euclidean Algorithm, Greatest Common Divisor, Extended Euclidean Algorithm | [`Solution0365_WaterAndJugProblem.java`](./Solution0365_WaterAndJugProblem.java) | [Open Problem](https://leetcode.com/problems/water-and-jug-problem/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two jugs with capacities `x` liters and `y` liters. You have an infinite water supply. Return whether the total amount of water in both jugs may reach `target` using the following operations:

  * Fill either jug completely with water.
  * Completely empty either jug.
  * Pour water from one jug into another until the receiving jug is full, or the transferring jug is empty.



**Example 1:**

**Input:** x = 3, y = 5, target = 4 

**Output:** true 

**Explanation:**

Follow these steps to reach a total of 4 liters:

  1. Fill the 5-liter jug (0, 5).
  2. Pour from the 5-liter jug into the 3-liter jug, leaving 2 liters (3, 2).
  3. Empty the 3-liter jug (0, 2).
  4. Transfer the 2 liters from the 5-liter jug to the 3-liter jug (2, 0).
  5. Fill the 5-liter jug again (2, 5).
  6. Pour from the 5-liter jug into the 3-liter jug until the 3-liter jug is full. This leaves 4 liters in the 5-liter jug (3, 4).
  7. Empty the 3-liter jug. Now, you have exactly 4 liters in the 5-liter jug (0, 4).



Reference: The [Die Hard](https://www.youtube.com/watch?v=BVtQNK_ZUJg&ab_channel=notnek01) example.

**Example 2:**

**Input:** x = 2, y = 6, target = 5 

**Output:** false 

**Example 3:**

**Input:** x = 1, y = 2, target = 3 

**Output:** true 

**Explanation:** Fill both jugs. The total amount of water in both jugs is equal to 3 now.

**Constraints:**

  * `1 <= x, y, target <= 10^3`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0365_WaterAndJugProblem.java`](./Solution0365_WaterAndJugProblem.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**I would advice people to not skip this code variation of the question and directly jump to the mathematical approach.**

**The interviewer wanted me to give the brute force method first, then optimize it and wanted me to explain every step, every condition properly and was ok even without the mathematical variation.**

------------------------------------------------------
**The idea is to traverse over the possible capacity **states** of the two jugs (Jug1,Jug2).**

**Any jug can be full, semi-full or empty (in any state)**

**At any state (a,b) of the jugs we can do 6 things.**

1. Pour contents of jug1 to jug2. (note that jug1 may still have some water left after pouring water to jug2)
2. Pour contents of jug2 to jug1. (note that jug2 may still have some water left after pouring water to jug1)
3. Empty jug1 completely.
4. Empty jug2 completely.
5. Fill jug1 completely (to its maximum limit)
6. Fill jug2 completely (to its maximum limit)

We are going to keep a note of the already visited states (a,b) of the jugs in a HashSet of string with key being: "a,b" (the capacities of the jugs separated by a comma. This  helps us to avoid redundant calculations).

We are going to start with a queue containing only the state (0,0) (both jugs empty) initially. Apply the above 6 operations on that and add those states to the queue if they weren\'t already visited. Then simply keep checking whether in any of the states we get the summation of the capacities == z.

If we don\'t find any such state. return false.

Also, don\'t skip questions just because they have a low like to dislike ratio (unless the question or the testcases are wrong) because I\'ve observed that interviewers like asking questions which have a lot of loose ends. So try clearing those doubts from the discussion section of leetcode and then try attempting those questions.

_Explanation source: [original post](https://leetcode.com/problems/water-and-jug-problem/solutions/1055738/)_

```java
import java.util.*;

public class Solution0365_WaterAndJugProblem {
    public boolean canMeasureWater(int x, int y, int target) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0365_WaterAndJugProblemTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0365_water_and_jug_problem/java/Solution0365_WaterAndJugProblemTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
