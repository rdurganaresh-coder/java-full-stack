<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #980 — Unique Paths III

### *Backtracking · Array, Backtracking, Bit Manipulation, Matrix, Hamiltonian Path*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#980** | 🔴 Hard | Array, Backtracking, Bit Manipulation, Matrix, Hamiltonian Path | [`Solution0980_UniquePathsIii.java`](./Solution0980_UniquePathsIii.java) | [Open Problem](https://leetcode.com/problems/unique-paths-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` integer array `grid` where `grid[i][j]` could be:

  * `1` representing the starting square. There is exactly one starting square.
  * `2` representing the ending square. There is exactly one ending square.
  * `0` representing empty squares we can walk over.
  * `-1` representing obstacles that we cannot walk over.



Return _the number of 4-directional walks from the starting square to the ending square, that walk over every non-obstacle square exactly once_.

**Example 1:**

![](./images/lc_0980_unique_paths_iii_img1.jpg)
    
    
    **Input:** grid = [[1,0,0,0],[0,0,0,0],[0,0,2,-1]]
    **Output:** 2
    **Explanation:** We have the following two paths: 
    1. (0,0),(0,1),(0,2),(0,3),(1,3),(1,2),(1,1),(1,0),(2,0),(2,1),(2,2)
    2. (0,0),(1,0),(2,0),(2,1),(1,1),(0,1),(0,2),(0,3),(1,3),(1,2),(2,2)
    

**Example 2:**

![](./images/lc_0980_unique_paths_iii_img2.jpg)
    
    
    **Input:** grid = [[1,0,0,0],[0,0,0,0],[0,0,0,2]]
    **Output:** 4
    **Explanation:** We have the following four paths: 
    1. (0,0),(0,1),(0,2),(0,3),(1,3),(1,2),(1,1),(1,0),(2,0),(2,1),(2,2),(2,3)
    2. (0,0),(0,1),(1,1),(1,0),(2,0),(2,1),(2,2),(1,2),(0,2),(0,3),(1,3),(2,3)
    3. (0,0),(1,0),(2,0),(2,1),(2,2),(1,2),(1,1),(0,1),(0,2),(0,3),(1,3),(2,3)
    4. (0,0),(1,0),(2,0),(2,1),(1,1),(0,1),(0,2),(0,3),(1,3),(1,2),(2,2),(2,3)
    

**Example 3:**

![](./images/lc_0980_unique_paths_iii_img3.jpg)
    
    
    **Input:** grid = [[0,1],[2,0]]
    **Output:** 0
    **Explanation:** There is no path that walks over every empty square exactly once.
    Note that the starting and ending square can be anywhere in the grid.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 20`
  * `1 <= m * n <= 20`
  * `-1 <= grid[i][j] <= 2`
  * There is exactly one starting cell and one ending cell.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0980_UniquePathsIii.java`](./Solution0980_UniquePathsIii.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Hey Programmers,
I solve this problem using DFS + Backtracking approach

* First find out where the start and the end is.
* Also We need to know the number of empty cells.
* We try to explore a cell,
* Let\'s understand it using an example :-

* it will change 0 to -1 and do a dfs in 4 direction.

* If we hit the target and pass all empty cells, increment the result.

I hope this will help you to understand. Thanks (:

_Explanation source: [original post](https://leetcode.com/problems/unique-paths-iii/solutions/1553873/)_

```java
import java.util.*;

public class Solution0980_UniquePathsIii {
    public int uniquePathsIII(int[][] grid) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0980_UniquePathsIiiTest.java`](../../../../../../test/java/leetcode/backtracking/lc_0980_unique_paths_iii/java/Solution0980_UniquePathsIiiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
