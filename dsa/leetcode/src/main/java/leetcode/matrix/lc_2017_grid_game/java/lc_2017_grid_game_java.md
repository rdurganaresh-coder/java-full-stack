<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2017 — Grid Game

### *Matrices & Grids · Array, Matrix, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2017** | 🟡 Medium | Array, Matrix, Prefix Sum | [`Solution2017_GridGame_Approach1.java`](./Solution2017_GridGame_Approach1.java) · [`Solution2017_GridGame_Approach2.java`](./Solution2017_GridGame_Approach2.java) · [`Solution2017_GridGame_Approach3.java`](./Solution2017_GridGame_Approach3.java) | [Open Problem](https://leetcode.com/problems/grid-game/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** 2D array `grid` of size `2 x n`, where `grid[r][c]` represents the number of points at position `(r, c)` on the matrix. Two robots are playing a game on this matrix.

Both robots initially start at `(0, 0)` and want to reach `(1, n-1)`. Each robot may only move to the **right** (`(r, c)` to `(r, c + 1)`) or **down**(`(r, c)` to `(r + 1, c)`).

At the start of the game, the **first** robot moves from `(0, 0)` to `(1, n-1)`, collecting all the points from the cells on its path. For all cells `(r, c)` traversed on the path, `grid[r][c]` is set to `0`. Then, the **second** robot moves from `(0, 0)` to `(1, n-1)`, collecting the points on its path. Note that their paths may intersect with one another.

The **first** robot wants to **minimize** the number of points collected by the **second** robot. In contrast, the **second** robot wants to **maximize** the number of points it collects. If both robots play **optimally** , return _the**number of points** collected by the **second** robot._

**Example 1:**

![](./images/lc_2017_grid_game_img1.png)
    
    
    **Input:** grid = [[2,5,4],[1,5,1]]
    **Output:** 4
    **Explanation:** The optimal path taken by the first robot is shown in red, and the optimal path taken by the second robot is shown in blue.
    The cells visited by the first robot are set to 0.
    The second robot will collect 0 + 0 + 4 + 0 = 4 points.
    

**Example 2:**

![](./images/lc_2017_grid_game_img2.png)
    
    
    **Input:** grid = [[3,3,1],[8,5,2]]
    **Output:** 4
    **Explanation:** The optimal path taken by the first robot is shown in red, and the optimal path taken by the second robot is shown in blue.
    The cells visited by the first robot are set to 0.
    The second robot will collect 0 + 3 + 1 + 0 = 4 points.
    

**Example 3:**

![](./images/lc_2017_grid_game_img3.png)
    
    
    **Input:** grid = [[1,3,1,15],[1,3,3,1]]
    **Output:** 7
    **Explanation:** The optimal path taken by the first robot is shown in red, and the optimal path taken by the second robot is shown in blue.
    The cells visited by the first robot are set to 0.
    The second robot will collect 0 + 1 + 3 + 3 + 0 = 7 points.
    

**Constraints:**

  * `grid.length == 2`
  * `n == grid[r].length`
  * `1 <= n <= 5 * 10^4`
  * `1 <= grid[r][c] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2017_GridGame_Approach1.java`](./Solution2017_GridGame_Approach1.java)

```java
import java.util.*;

public class Solution2017_GridGame_Approach1 {

    public long gridGame(int[][] grid) {
        // Calculate the sum of all the elements for the first row
        long firstRowSum = 0;
        for (int num : grid[0]) {
            firstRowSum += num;
        }
        long secondRowSum = 0;
        long minimumSum = Long.MAX_VALUE;
        for (int turnIndex = 0; turnIndex < grid[0].length; ++turnIndex) {
            firstRowSum -= grid[0][turnIndex];
            // Find the minimum maximum value out of firstRowSum and
            // secondRowSum.
            minimumSum = Math.min(
                minimumSum,
                Math.max(firstRowSum, secondRowSum)
            );
            secondRowSum += grid[1][turnIndex];
        }
        return minimumSum;
    }
}
```

### 💡 Approach 2:  🔥 Top/Bottom Sum 🚫 No Suffix — [`Solution2017_GridGame_Approach2.java`](./Solution2017_GridGame_Approach2.java)

#### 📝 Explanation

**Intuition 💭**

The problem involves two players moving from left to right on a grid, with one player starting on the top row and the other on the bottom row. As they move, the goal is to minimize the maximum score at each step. The score is determined by the sum of the values they’ve picked from their respective rows.

Our approach is simple: **track the current scores for both players** as they move, and at each column, calculate the score (which is the maximum between the two players' scores) to find the **minimum maximum score** that can be achieved.

**Key Idea 🎯**

- We start by calculating the sum of the entire top row (for the first player) and set the bottom player's sum to 0.
- Then, for each column, we adjust the current sums and track the minimum maximum score, which gives us the desired result.

**Approach 🔍**

**Steps**

1. **Initial Setup** 🛠️:
   - Start by calculating the total sum of the top row for the top player's score.
   - Initialize the bottom player's score to 0.

2. **Iterate through each column** 🔄:
   - For each column, subtract the value of the top row from the `row1_sum` (since the top player moves to the next cell).
   - Add the value of the bottom row to the `row2_sum` (as the bottom player moves to the next cell).

3. **Update the minimum score** 💡:
   - After adjusting the sums for both players, calculate the **maximum** of the two player’s scores at that step.
   - Track the **minimum** of all the maximum scores encountered.

4. **Return the result** 🎉:
   - After iterating through the grid, return the minimum score obtained.

**Why This Works 🌟**

The solution ensures that the highest score at each step is minimized by comparing the top and bottom player's sums and adjusting them dynamically as the players move across the grid.

**Complexity 📈**

- **Time Complexity** ⏱️: $$O(n)$$, where n is the number of columns. We process each column in constant time.

- **Space Complexity** 💾: $$O(1)$$, as we only use a few variables to track the sums and the result, regardless of the grid size.

**22 Jan No BFS Solution Detailed**

**[LEETCODE](https://leetcode.com/problems/map-of-highest-peak/solutions/6313071/no-bfs-simple-loop-detailed-explanation/)**

---

**Code 🖥️**

_Explanation source: [original post](https://leetcode.com/problems/grid-game/solutions/6308917/)_

```java
import java.util.*;

public class Solution2017_GridGame_Approach2 {
    public long gridGame(int[][] grid) {
        long minResult = Long.MAX_VALUE;
        long row1Sum = 0;
        for (int i = 0; i < grid[0].length; ++i) {
            row1Sum += grid[0][i];
        }
        long row2Sum = 0;

        for (int i = 0; i < grid[0].length; ++i) {
            row1Sum -= grid[0][i];
            minResult = Math.min(minResult, Math.max(row1Sum, row2Sum));
            row2Sum += grid[1][i];
        }

        return minResult;
    }
}
```

### 💡 Approach 3: ✅🔥Beats 100%✅⚜️ || ⚜️CPP, Python, Java and JavaScript✅ ||🤖 Robot Path Optimization 🚶‍♀️ — [`Solution2017_GridGame_Approach3.java`](./Solution2017_GridGame_Approach3.java)

#### 📝 Explanation

**🧠 Intuition**

The task involves finding the minimum possible "maximum score" for the second robot after the first robot completes its path. 🚶‍♂️🤖 The goal is to strategically reduce the score left for the second robot 🏆 to minimize the worst-case scenario. 😎

<!-- **My account**:- https://leetcode.com/u/hari_veera_venkat/ -->

**🛠️ Approach**

1. **Step 1: Sum the Top Row** ➕
   - Calculate the total sum of the top row (`grid[0]`).
   - This represents the score available to the second robot 🧑‍🤖 initially if the first robot doesn’t take any cells from the top row.
   - **Why?** The top row sum decreases as the first robot progresses 🚀.

2. **Step 2: Traverse Columns** 🔄
   - Use a sliding window approach 🪟:
     - Deduct the value of the current column from the top row's sum (representing the first robot collecting these cells).
     - Add the value of the current column to the bottom row's cumulative sum (`bottom`).
     - Calculate the maximum score left for the second robot using `max(top, bottom)` 📈.
     - Track the minimum "maximum score" possible using `res` 🏁.

3. **Step 3: Minimize the Maximum** 🔽
   - The goal is to minimize the "worst-case scenario" for the second robot 🏎️, ensuring a balanced outcome ⚖️.

**Explanation: (Updated)**

**Input** :- grid = [[2, 5, 4], [1, 5, 1]]
1. **Top Row Sum:** Initially, `top = 2 + 5 + 4 = 11` 🧮

2. **Bottom Row Sum:** `bottom = 0`

3. **Traverse Columns:**

    * **Column 0:**
        * `top = 11 - 2 = 9`, `bottom = 0`
        * `max(top, bottom) = max(9, 0) = 9`, `res = min(∞, 9) = 9`
        * `bottom = 0 + 1 = 1`

    * **Column 1:**
        * `top = 9 - 5 = 4`, `bottom = 1`
        * `max(top, bottom) = max(4, 1) = 4`, `res = min(9, 4) = 4`
        * `bottom = 1 + 5 = 6`

    * **Column 2:**
        * `top = 4 - 4 = 0`, `bottom = 6`
        * `max(top, bottom) = max(0, 6) = 6`, `res = min(4, 6) = 4`
        * `bottom = 6 + 1 = 7`

**Output**

The result is **4** 🎉.

**📊 Complexity**

- **Time Complexity:**
    - $$O(n)$$, where \(n\) is the number of columns. We iterate over the grid columns once 🏃‍♂️.

- **Space Complexity:**
    - $$O(1)$$, as only a few variables are used for calculations 🧮.

**Spent one hour trying DP and encountered tons of bugs, then see this...**

**💻 Code**

**Advantages of Solving This Problem**

1. **Optimized Resource Allocation** 📊: The problem helps in efficiently managing resources (robot paths) to minimize the worst-case scenario.
2. **Real-World Application** 🏗️: It simulates scenarios where multiple agents (robots) interact in shared environments, relevant in robotics and automation.
3. **Improved Problem-Solving Skills** 💡: The problem enhances strategic thinking by using sliding window and dynamic programming concepts.
4. **Efficiency** ⚡: Solving it with a time complexity of O(n) improves performance, making it scalable for larger inputs.

_Explanation source: [original post](https://leetcode.com/problems/grid-game/solutions/6308886/)_

```java
import java.util.*;

public class Solution2017_GridGame_Approach3 {
    public long gridGame(int[][] grid) {
        long top = 0;
        for (int i = 0; i < grid[0].length; i++) {
            top += grid[0][i];
        }
        
        long bottom = 0, res = Long.MAX_VALUE;
        for (int i = 0; i < grid[0].length; i++) {
            top -= grid[0][i];
            res = Math.min(res, Math.max(top, bottom));
            bottom += grid[1][i];
        }
        
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2017_GridGame_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_2017_grid_game/java/Solution2017_GridGame_Approach1Test.java)
- [`Solution2017_GridGame_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_2017_grid_game/java/Solution2017_GridGame_Approach2Test.java)
- [`Solution2017_GridGame_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_2017_grid_game/java/Solution2017_GridGame_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
