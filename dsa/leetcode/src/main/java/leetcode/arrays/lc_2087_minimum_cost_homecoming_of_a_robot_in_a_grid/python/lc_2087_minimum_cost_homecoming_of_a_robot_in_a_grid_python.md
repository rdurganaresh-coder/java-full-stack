[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2087 — Minimum Cost Homecoming of a Robot in a Grid (Python)

## 📖 Problem Statement

There is an `m x n` grid, where `(0, 0)` is the top-left cell and `(m - 1, n - 1)` is the bottom-right cell. You are given an integer array `startPos` where `startPos = [start_row, start_col]` indicates that **initially** , a **robot** is at the cell `(start_row, start_col)`. You are also given an integer array `homePos` where `homePos = [home_row, home_col]` indicates that its **home** is at the cell `(home_row, home_col)`.

The robot needs to go to its home. It can move one cell in four directions: **left** , **right** , **up** , or **down** , and it can not move outside the boundary. Every move incurs some cost. You are further given two **0-indexed** integer arrays: `rowCosts` of length `m` and `colCosts` of length `n`.

  * If the robot moves **up** or **down** into a cell whose **row** is `r`, then this move costs `rowCosts[r]`.
  * If the robot moves **left** or **right** into a cell whose **column** is `c`, then this move costs `colCosts[c]`.



Return _the**minimum total cost** for this robot to return home_.

**Example 1:**

![](../java/images/lc_2087_minimum_cost_homecoming_of_a_robot_in_a_grid_img1.png)
    
    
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

## 🐍 Python Solutions

**Python tests:** [`Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach1_test.py`](../../../../../../test/python/arrays/lc_2087_minimum_cost_homecoming_of_a_robot_in_a_grid/Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach1_test.py) · [`Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach2_test.py`](../../../../../../test/python/arrays/lc_2087_minimum_cost_homecoming_of_a_robot_in_a_grid/Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach2_test.py) · [`Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach3_test.py`](../../../../../../test/python/arrays/lc_2087_minimum_cost_homecoming_of_a_robot_in_a_grid/Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach1.py`](./Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach1.py)

```python
class Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach1:
    def minCost(
        self,
        startPos: List[int],
        homePos: List[int],
        rowCosts: List[int],
        colCosts: List[int],
    ) -> int:
        r1, c1 = startPos[0], startPos[1]
        r2, c2 = homePos[0], homePos[1]
        res = 0  # total cost
        # move to the row where the home is located, determine the direction of movement between rows, and calculate the corresponding cost
        if r2 >= r1:
            for i in range(r1 + 1, r2 + 1):
                res += rowCosts[i]
        else:
            for i in range(r2, r1):
                res += rowCosts[i]
        # move to the location of the house, determine the direction of movement between columns, and calculate the corresponding cost
        if c2 >= c1:
            for i in range(c1 + 1, c2 + 1):
                res += colCosts[i]
        else:
            for i in range(c2, c1):
                res += colCosts[i]
        return res
```

### 🐍 Python 2: Orthogonal Decomposition — [`Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach2.py`](./Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach2.py)

#### 📝 Explanation

**The Theoretical Basis**

The cost function in this problem is **Separable**. The total cost of a path $\mathcal{P}$ is defined as:

$$\text{Cost}(\mathcal{P}) = \sum_{r \in \text{Rows}(\mathcal{P})} \text{rowCosts}[r] + \sum_{c \in \text{Cols}(\mathcal{P})} \text{colCosts}[c]$$

Because $rowCosts$ and $colCosts$ are independent and non-negative, the objective function is minimized when we minimize the set of visited rows and columns. This occurs when the robot moves monotonically toward the target.

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-homecoming-of-a-robot-in-a-grid/solutions/7782185/)_

```python
class Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach2:
    def minCost(self, startPos: List[int], homePos: List[int], rowCosts: List[int], colCosts: List[int]) -> int:
        total_cost = 0

        # 1. Decompose the problem into orthogonal 1D traversals
        start_r, start_c = startPos
        home_r, home_c = homePos

        # 2. Accumulate Row Costs
        # We move from start_r to home_r. 
        # If home_r > start_r, we move down; if home_r < start_r, we move up.
        step_r = 1 if home_r >= start_r else -1
        for r in range(start_r + step_r, home_r + step_r, step_r):
            total_cost += rowCosts[r]

        # 3. Accumulate Column Costs
        step_c = 1 if home_c >= start_c else -1
        for c in range(start_c + step_c, home_c + step_c, step_c):
            total_cost += colCosts[c]

        return total_cost
```

### 🐍 Python 3: 2087. Minimum Cost Homecoming of a Robot in a Grid - Solution — [`Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach3.py`](./Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach3.py)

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

```python
class Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach3:
    def minCost(self, startPos, homePos, rowCosts, colCosts):
        x1, y1 = startPos
        x2, y2 = homePos
        cost = 0

        # Move in rows
        if x2 > x1:
            for i in range(x1 + 1, x2 + 1):
                cost += rowCosts[i]
        else:
            for i in range(x1 - 1, x2 - 1, -1):
                cost += rowCosts[i]

        # Move in columns
        if y2 > y1:
            for i in range(y1 + 1, y2 + 1):
                cost += colCosts[i]
        else:
            for i in range(y1 - 1, y2 - 1, -1):
                cost += colCosts[i]

        return cost
```
