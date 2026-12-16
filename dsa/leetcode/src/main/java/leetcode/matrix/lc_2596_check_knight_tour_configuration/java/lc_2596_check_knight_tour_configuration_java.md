<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2596 — Check Knight Tour Configuration

### *Matrices & Grids · Array, Depth-First Search, Breadth-First Search, Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2596** | 🟡 Medium | Array, Depth-First Search, Breadth-First Search, Matrix, Simulation | [`Solution2596_CheckKnightTourConfiguration.java`](./Solution2596_CheckKnightTourConfiguration.java) | [Open Problem](https://leetcode.com/problems/check-knight-tour-configuration/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a knight on an `n x n` chessboard. In a valid configuration, the knight starts **at the top-left cell** of the board and visits every cell on the board **exactly once**.

You are given an `n x n` integer matrix `grid` consisting of distinct integers from the range `[0, n * n - 1]` where `grid[row][col]` indicates that the cell `(row, col)` is the `grid[row][col]^th` cell that the knight visited. The moves are **0-indexed**.

Return `true` _if_ `grid` _represents a valid configuration of the knight's movements or_ `false` _otherwise_.

**Note** that a valid knight move consists of moving two squares vertically and one square horizontally, or two squares horizontally and one square vertically. The figure below illustrates all the possible eight moves of a knight from some cell.

![](./images/lc_2596_check_knight_tour_configuration_img1.png)

**Example 1:**

![](./images/lc_2596_check_knight_tour_configuration_img2.png)
    
    
    **Input:** grid = [[0,11,16,5,20],[17,4,19,10,15],[12,1,8,21,6],[3,18,23,14,9],[24,13,2,7,22]]
    **Output:** true
    **Explanation:** The above diagram represents the grid. It can be shown that it is a valid configuration.
    

**Example 2:**

![](./images/lc_2596_check_knight_tour_configuration_img3.png)
    
    
    **Input:** grid = [[0,3,6],[5,8,1],[2,7,4]]
    **Output:** false
    **Explanation:** The above diagram represents the grid. The 8^th move of the knight is not valid considering its position after the 7^th move.
    

**Constraints:**

  * `n == grid.length == grid[i].length`
  * `3 <= n <= 7`
  * `0 <= grid[row][col] < n * n`
  * All integers in `grid` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy || clean || Explanation || Kinght -tour — [`Solution2596_CheckKnightTourConfiguration.java`](./Solution2596_CheckKnightTourConfiguration.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- The grid contains numbers from 0 to n*n - 1.
- Each number represents the knight’s move order.
- You start at (0,0) with expectedVal = 0 and recursively check if the knight can follow the sequence correctly.

**Approach**

<!-- Describe your approach to solving the problem. -->

1. **Entry Point**
    public boolean checkValidGrid(int[][] grid) {
        return checkValid(grid, 0, 0, grid.length, 0);
    }
- Begin at the top-left cell (0,0) expecting value 0.
- If the knight’s tour is valid, recursion will eventually return true.

2. **Base Case for Invalid Moves**
- If the knight goes outside the board (r < 0, c < 0, r >= n, c >= n) → invalid.
- If the current cell does not match the expected sequence number → invalid.
- This prevents illegal moves.

3. **Base Case for Success**
- If you’ve reached the last number (n*n - 1), it means the knight successfully visited all squares in order → valid tour.

4. **Recursive Exploration**
    boolean ans2 = checkValid(grid, r - 1, c + 2, n, expectedVal + 1);
    boolean ans1 = checkValid(grid, r - 2, c + 1, n, expectedVal + 1);
    ...
    boolean ans8 = checkValid(grid, r - 2, c - 1, n, expectedVal + 1);

- You try all 8 possible knight moves from the current position.
- Each move checks if the next cell contains expectedVal + 1.
- If any path leads to success, recursion returns true.

5. **Combining Results**
    return ans1 || ans2 || ans3 || ans4 || ans5 || ans6 || ans7 ||  ans8;
- If any of the 8 recursive calls returns true, the knight’s tour is valid.
- Otherwise, return false.

**Complexity**

- Time complexity: O(8^{n^2}) worst case (exponential)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n^2) due to recursion depth
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/check-knight-tour-configuration/solutions/7538922/)_

```java
import java.util.*;

public class Solution2596_CheckKnightTourConfiguration {
    public boolean checkValidGrid(int[][] grid) {

        if(grid[0][0] != 0) return false;
        return checkValid(grid, 0,0,grid.length, 0);
    }
    private boolean checkValid(int[][] grid, int r, int c, int n, int expectedVal){
        // base case for false value
        if(r < 0 || c < 0 || r >= n || c >= n || grid[r][c] != expectedVal){ 
            return false;
        }
        // base case for true value
        if(expectedVal == n*n -1) return true;

        // Total knight moves are 8
        boolean ans1 = checkValid(grid, r - 2, c + 1, n, expectedVal + 1);
        boolean ans2 = checkValid(grid, r - 1, c + 2, n, expectedVal + 1);
        boolean ans3 = checkValid(grid, r + 1, c + 2, n, expectedVal + 1);
        boolean ans4 = checkValid(grid, r + 2, c + 1, n, expectedVal + 1);
        boolean ans5 = checkValid(grid, r + 2, c - 1, n, expectedVal + 1);
        boolean ans6 = checkValid(grid, r + 1, c - 2, n, expectedVal + 1);
        boolean ans7 = checkValid(grid, r - 1, c - 2, n, expectedVal + 1);
        boolean ans8 = checkValid(grid, r - 2, c - 1, n, expectedVal + 1);

        return ans1 || ans2 || ans3 || ans4 || ans5 || ans6 || ans7 || ans8;
    }
    
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2596_CheckKnightTourConfigurationTest.java`](../../../../../../test/java/leetcode/matrix/lc_2596_check_knight_tour_configuration/java/Solution2596_CheckKnightTourConfigurationTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
