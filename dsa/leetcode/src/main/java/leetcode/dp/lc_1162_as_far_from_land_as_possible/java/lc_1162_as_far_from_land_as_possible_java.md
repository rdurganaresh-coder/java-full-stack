<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1162 — As Far from Land as Possible

### *Dynamic Programming · Array, Dynamic Programming, Breadth-First Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1162** | 🟡 Medium | Array, Dynamic Programming, Breadth-First Search, Matrix | [`Solution1162_AsFarFromLandAsPossible.java`](./Solution1162_AsFarFromLandAsPossible.java) | [Open Problem](https://leetcode.com/problems/as-far-from-land-as-possible/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an `n x n` `grid` containing only values `0` and `1`, where `0` represents water and `1` represents land, find a water cell such that its distance to the nearest land cell is maximized, and return the distance. If no land or water exists in the grid, return `-1`.

The distance used in this problem is the Manhattan distance: the distance between two cells `(x0, y0)` and `(x1, y1)` is `|x0 - x1| + |y0 - y1|`.

**Example 1:**

![](./images/lc_1162_as_far_from_land_as_possible_img1.jpg)
    
    
    **Input:** grid = [[1,0,1],[0,0,0],[1,0,1]]
    **Output:** 2
    **Explanation:** The cell (1, 1) is as far as possible from all the land with distance 2.
    

**Example 2:**

![](./images/lc_1162_as_far_from_land_as_possible_img2.jpg)
    
    
    **Input:** grid = [[1,0,0],[0,0,0],[0,0,0]]
    **Output:** 4
    **Explanation:** The cell (2, 2) is as far as possible from all the land with distance 4.
    

**Constraints:**

  * `n == grid.length`
  * `n == grid[i].length`
  * `1 <= n <= 100`
  * `grid[i][j]` is `0` or `1`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1162_AsFarFromLandAsPossible.java`](./Solution1162_AsFarFromLandAsPossible.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition of this Problem**

Below Diagram will help to understand how bfs work to solve this problem.

<!-- Describe your first thoughts on how to solve this problem. -->
**NOTE - PLEASE READ APPROACH FIRST THEN SEE THE CODE. YOU WILL DEFINITELY UNDERSTAND THE CODE LINE BY LINE AFTER SEEING THE APPROACH.**

**Approach for this Problem**

1. Initialize a queue and add all the land cells to the queue.
2. If the queue is empty or contains all the cells in the grid, return -1. This means there are no water cells or all cells are land cells.
3. Perform a BFS from the land cells and update the distance of each water cell to the nearest land cell.
4. The final answer is the maximum distance among all the water cells, which is the number of iterations in the BFS.
<!-- Describe your approach to solving the problem. -->

**Time Complexity and Space Complexity**

- Time complexity: **O(n^2)**, where n is the size of the grid. In the worst case, we need to visit all the cells in the grid.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: **O(n^2)**, as we need to store all the cells in the queue.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/as-far-from-land-as-possible/solutions/3166138/)_

```java
import java.util.*;

public class Solution1162_AsFarFromLandAsPossible {
    public int maxDistance(int[][] grid) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1162_AsFarFromLandAsPossibleTest.java`](../../../../../../test/java/leetcode/dp/lc_1162_as_far_from_land_as_possible/java/Solution1162_AsFarFromLandAsPossibleTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
