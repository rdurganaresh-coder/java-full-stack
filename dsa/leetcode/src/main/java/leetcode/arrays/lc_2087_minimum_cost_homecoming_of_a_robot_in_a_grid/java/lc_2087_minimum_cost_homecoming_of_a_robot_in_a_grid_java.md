<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2087 — Minimum Cost Homecoming of a Robot in a Grid

### *Arrays, Hashing & Greedy · Array, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2087** | 🟡 Medium | Array, Greedy | [`Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach1.java`](./Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach1.java) · [`Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach2.java`](./Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach2.java) · [`Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach3.java`](./Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-homecoming-of-a-robot-in-a-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an `m x n` grid, where `(0, 0)` is the top-left cell and `(m - 1, n - 1)` is the bottom-right cell. You are given an integer array `startPos` where `startPos = [start_row, start_col]` indicates that **initially** , a **robot** is at the cell `(start_row, start_col)`. You are also given an integer array `homePos` where `homePos = [home_row, home_col]` indicates that its **home** is at the cell `(home_row, home_col)`.

The robot needs to go to its home. It can move one cell in four directions: **left** , **right** , **up** , or **down** , and it can not move outside the boundary. Every move incurs some cost. You are further given two **0-indexed** integer arrays: `rowCosts` of length `m` and `colCosts` of length `n`.

  * If the robot moves **up** or **down** into a cell whose **row** is `r`, then this move costs `rowCosts[r]`.
  * If the robot moves **left** or **right** into a cell whose **column** is `c`, then this move costs `colCosts[c]`.



Return _the**minimum total cost** for this robot to return home_.

**Example 1:**

![](./images/lc_2087_minimum_cost_homecoming_of_a_robot_in_a_grid_img1.png)
    
    
    **Input:** startPos = [1, 0], homePos = [2, 3], rowCosts = [5, 4, 3], colCosts = [8, 2, 6, 7]
    **Output:** 18
    **Explanation:** One optimal path is that:
    Starting from (1, 0)
    -> It goes down to (_**2**_ , 0). This move costs rowCosts[2] = 3.
    -> It goes right to (2, _**1**_). This move costs colCosts[1] = 2.
    -> It goes right to (2, _**2**_). This move costs colCosts[2] = 6.
    -> It goes right to (2, _**3**_). This move costs colCosts[3] = 7.
    The total cost is 3 + 2 + 6 + 7 = 18

**Example 2:**
    
    
    **Input:** startPos = [0, 0], homePos = [0, 0], rowCosts = [5], colCosts = [26]
    **Output:** 0
    **Explanation:** The robot is already at its home. Since no moves occur, the total cost is 0.
    

**Constraints:**

  * `m == rowCosts.length`
  * `n == colCosts.length`
  * `1 <= m, n <= 10^5`
  * `0 <= rowCosts[r], colCosts[c] <= 10^4`
  * `startPos.length == 2`
  * `homePos.length == 2`
  * `0 <= start_row, home_row < m`
  * `0 <= start_col, home_col < n`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach1.java`](./Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach1.java)

```java
import java.util.*;

public class Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach1 {

    public int minCost(
        int[] startPos,
        int[] homePos,
        int[] rowCosts,
        int[] colCosts
    ) {
        int r1 = startPos[0];
        int c1 = startPos[1];
        int r2 = homePos[0];
        int c2 = homePos[1];
        int res = 0; // total cost

        // move to the row where the home is located, determine the direction of movement between rows, and calculate the corresponding cost
        if (r2 >= r1) {
            for (int i = r1 + 1; i <= r2; i++) {
                res += rowCosts[i];
            }
        } else {
            for (int i = r2; i < r1; i++) {
                res += rowCosts[i];
            }
        }

        // move to the location of the house, determine the direction of movement between columns, and calculate the corresponding cost
        if (c2 >= c1) {
            for (int i = c1 + 1; i <= c2; i++) {
                res += colCosts[i];
            }
        } else {
            for (int i = c2; i < c1; i++) {
                res += colCosts[i];
            }
        }

        return res;
    }
}
```

### 💡 Approach 2: Simple Straight Solution | O(1) Space, O(m*n) Time, with explanations (Java, Python, C++) — [`Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach2.java`](./Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach2.java)

#### 📝 Explanation

**Intuition**

The problem involves finding the minimum cost for a robot to move from a starting position to its home position on a grid. The robot can move in four directions (up, down, left, right), and each move incurs a cost based on the row or column it moves into. The goal is to calculate the total cost efficiently.

**Approach**

1.  Identify the Direction of Movement: Determine whether the robot needs to move up/down or left/right to reach the home position from the starting position.
2.  Calculate Row Costs: If the robot needs to move vertically (up or down), sum the costs of the rows it traverses.
3.  Calculate Column Costs: If the robot needs to move horizontally (left or right), sum the costs of the columns it traverses.
4.  Sum the Costs: The total cost is the sum of the row costs and column costs.

**Complexity**

- Time complexity: the time complexity is O(m + n), where m is the number of rows and n is the number of columns. This is because we iterate through the rows and columns between the start and home positions.

- Space complexity: the space complexity is O(1) as we only use a few variables to store the intermediate results.

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-homecoming-of-a-robot-in-a-grid/solutions/6470285/)_

```java
import java.util.*;

public class Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach2 {
    public int minCost(int[] startPos, int[] homePos, int[] rowCosts, int[] colCosts) {
        int rowCost = 0;
        int colCost = 0;
    
        // Calculate the cost for moving vertically (up or down)
        if (startPos[0] < homePos[0]) {
            for (int row = startPos[0]; row < homePos[0]; row++) {
                rowCost += rowCosts[row + 1];
            }
        } else {
            for (int row = startPos[0]; row > homePos[0]; row--) {
                rowCost += rowCosts[row - 1];
            }
        }
    
        // Calculate the cost for moving horizontally (left or right)
        if (startPos[1] < homePos[1]) {
            for (int col = startPos[1]; col < homePos[1]; col++) {
                colCost += colCosts[col + 1];
            }
        } else {
            for (int col = startPos[1]; col > homePos[1]; col--) {
                colCost += colCosts[col - 1];
            }
        }
    
        // Return the total cost
        return rowCost + colCost;
    }
}
```

### 💡 Approach 3: 2087. Minimum Cost Homecoming of a Robot in a Grid - Solution — [`Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach3.java`](./Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach3.java)

#### 📝 Explanation

**Leetcode - Minimum Cost Homecoming of a Robot in a Grid**

**🧠 Intuition**

The robot starts at `startPos` and needs to reach `homePos` in a 2D grid. It can move **up/down** (changing row index) and **left/right** (changing column index). Every movement costs based on the row or column it enters. Our goal is to find the minimum total cost for the robot to reach its home.

This problem doesn’t require pathfinding or graph traversal because the cost is only determined by the **rows and columns visited**, and **diagonal movement is not allowed**. Hence, the shortest path is a direct axis-aligned path.

---

**🔍 Approach**

1. Extract the starting coordinates `(x1, y1)` and home coordinates `(x2, y2)`.
2. Move row-wise from `x1` to `x2`:
   - If `x2 > x1`, move **down** row by row and accumulate the cost of each new row entered.
   - If `x2 < x1`, move **up** row by row and accumulate similarly.
3. Move column-wise from `y1` to `y2`:
   - If `y2 > y1`, move **right** through columns and add column costs.
   - If `y2 < y1`, move **left** through columns and add costs.
4. Return the total accumulated cost.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(n)$$
  We traverse rows and columns once at most.

- **Space Complexity:** $$O(1)$$
  No extra space used except for a few variables.

---

**✅ Code**

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-homecoming-of-a-robot-in-a-grid/solutions/6910043/)_

```java
import java.util.*;

public class Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach3 {
    public int minCost(int[] startPos, int[] homePos, int[] rowCosts, int[] colCosts) {
        int x1 = startPos[0], y1 = startPos[1];
        int x2 = homePos[0], y2 = homePos[1];
        int cost = 0;

        // Move in rows
        if (x2 > x1) {
            for (int i = x1 + 1; i <= x2; i++) cost += rowCosts[i];
        } else {
            for (int i = x1 - 1; i >= x2; i--) cost += rowCosts[i];
        }

        // Move in columns
        if (y2 > y1) {
            for (int i = y1 + 1; i <= y2; i++) cost += colCosts[i];
        } else {
            for (int i = y1 - 1; i >= y2; i--) cost += colCosts[i];
        }

        return cost;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2087_minimum_cost_homecoming_of_a_robot_in_a_grid/java/Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach1Test.java)
- [`Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2087_minimum_cost_homecoming_of_a_robot_in_a_grid/java/Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach2Test.java)
- [`Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2087_minimum_cost_homecoming_of_a_robot_in_a_grid/java/Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
