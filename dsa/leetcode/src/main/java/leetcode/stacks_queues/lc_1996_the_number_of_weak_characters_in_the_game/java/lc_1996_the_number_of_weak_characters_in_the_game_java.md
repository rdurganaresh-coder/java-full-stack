<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1996 — The Number of Weak Characters in the Game

### *Stacks & Queues · Array, Stack, Greedy, Sorting, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1996** | 🟡 Medium | Array, Stack, Greedy, Sorting, Monotonic Stack | [`Solution1996_TheNumberOfWeakCharactersInTheGame.java`](./Solution1996_TheNumberOfWeakCharactersInTheGame.java) | [Open Problem](https://leetcode.com/problems/the-number-of-weak-characters-in-the-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are playing a game that contains multiple characters, and each of the characters has **two** main properties: **attack** and **defense**. You are given a 2D integer array `properties` where `properties[i] = [attack_i, defense_i]` represents the properties of the `i^th` character in the game.

A character is said to be **weak** if any other character has **both** attack and defense levels **strictly greater** than this character's attack and defense levels. More formally, a character `i` is said to be **weak** if there exists another character `j` where `attack_j > attack_i` and `defense_j > defense_i`.

Return _the number of**weak** characters_.

**Example 1:**
    
    
    **Input:** properties = [[5,5],[6,3],[3,6]]
    **Output:** 0
    **Explanation:** No character has strictly greater attack and defense than the other.
    

**Example 2:**
    
    
    **Input:** properties = [[2,2],[3,3]]
    **Output:** 1
    **Explanation:** The first character is weak because the second character has a strictly greater attack and defense.
    

**Example 3:**
    
    
    **Input:** properties = [[1,5],[10,4],[4,3]]
    **Output:** 1
    **Explanation:** The third character is weak because the second character has a strictly greater attack and defense.
    

**Constraints:**

  * `2 <= properties.length <= 10^5`
  * `properties[i].length == 2`
  * `1 <= attack_i, defense_i <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1996_TheNumberOfWeakCharactersInTheGame.java`](./Solution1996_TheNumberOfWeakCharactersInTheGame.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**:
1. It is a 2-demision problem
2. We can regard the players as points in 2-demision coordinate axis
3. As we put all of the points on the graph, it will form a curve like this: (wek points are inside of the area made by the curve and x/y axis)

So we can describe this curve as an int[] maxH, the index stands for x value and y stands for maxH.
To form maxH, firstly we traverse all the points and makes finds out the max height of points with the same x value. Then we traverse the maxH from 100001 to zero, which guarantees every points with index i has the max height among i to 100001

Then we make our greedy approach: if the point[y] is less than maxH(point[x]+1), it\'s weak.

**Time Complexity**: O(100002)
**Space Complexity**: O(100002)

vote if it really helps you :)

_Explanation source: [original post](https://leetcode.com/problems/the-number-of-weak-characters-in-the-game/solutions/1445215/)_

```java
import java.util.*;

public class Solution1996_TheNumberOfWeakCharactersInTheGame {
    public int numberOfWeakCharacters(int[][] properties) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1996_TheNumberOfWeakCharactersInTheGameTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1996_the_number_of_weak_characters_in_the_game/java/Solution1996_TheNumberOfWeakCharactersInTheGameTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
