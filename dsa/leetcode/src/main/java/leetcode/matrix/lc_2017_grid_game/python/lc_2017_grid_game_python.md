[← Back to Matrices & Grids](../../README.md)

# 🧩 #2017 — Grid Game (Python)

## 📖 Problem Statement

You are given a **0-indexed** 2D array `grid` of size `2 x n`, where `grid[r][c]` represents the number of points at position `(r, c)` on the matrix. Two robots are playing a game on this matrix.

Both robots initially start at `(0, 0)` and want to reach `(1, n-1)`. Each robot may only move to the **right** (`(r, c)` to `(r, c + 1)`) or **down**(`(r, c)` to `(r + 1, c)`).

At the start of the game, the **first** robot moves from `(0, 0)` to `(1, n-1)`, collecting all the points from the cells on its path. For all cells `(r, c)` traversed on the path, `grid[r][c]` is set to `0`. Then, the **second** robot moves from `(0, 0)` to `(1, n-1)`, collecting the points on its path. Note that their paths may intersect with one another.

The **first** robot wants to **minimize** the number of points collected by the **second** robot. In contrast, the **second** robot wants to **maximize** the number of points it collects. If both robots play **optimally** , return _the**number of points** collected by the **second** robot._

**Example 1:**

![](../java/images/lc_2017_grid_game_img1.png)
    
    
    **Input:** grid = [[2,5,4],[1,5,1]]
    **Output:** 4
    **Explanation:** The optimal path taken by the first robot is shown in red, and the optimal path taken by the second robot is shown in blue.
    The cells visited by the first robot are set to 0.
    The second robot will collect 0 + 0 + 4 + 0 = 4 points.
    

**Example 2:**

![](../java/images/lc_2017_grid_game_img2.png)
    
    
    **Input:** grid = [[3,3,1],[8,5,2]]
    **Output:** 4
    **Explanation:** The optimal path taken by the first robot is shown in red, and the optimal path taken by the second robot is shown in blue.
    The cells visited by the first robot are set to 0.
    The second robot will collect 0 + 3 + 1 + 0 = 4 points.
    

**Example 3:**

![](../java/images/lc_2017_grid_game_img3.png)
    
    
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

## 🐍 Python Solutions

**Python tests:** [`Solution2017_GridGame_Approach1_test.py`](../../../../../../test/python/matrix/lc_2017_grid_game/Solution2017_GridGame_Approach1_test.py) · [`Solution2017_GridGame_Approach2_test.py`](../../../../../../test/python/matrix/lc_2017_grid_game/Solution2017_GridGame_Approach2_test.py) · [`Solution2017_GridGame_Approach3_test.py`](../../../../../../test/python/matrix/lc_2017_grid_game/Solution2017_GridGame_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2017_GridGame_Approach1.py`](./Solution2017_GridGame_Approach1.py)

```python
class Solution2017_GridGame_Approach1:
    def gridGame(self, grid: List[List[int]]) -> int:
        first_row_sum = sum(grid[0])
        second_row_sum = 0
        minimum_sum = float("inf")
        for turn_index in range(len(grid[0])):
            first_row_sum -= grid[0][turn_index]
            # Find the minimum maximum value out of first_row_sum and
            # second_row_sum.
            minimum_sum = min(minimum_sum, max(first_row_sum, second_row_sum))
            second_row_sum += grid[1][turn_index]
        return minimum_sum
```

### 🐍 Python 2:  🔥 Top/Bottom Sum 🚫 No Suffix — [`Solution2017_GridGame_Approach2.py`](./Solution2017_GridGame_Approach2.py)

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

```python
class Solution2017_GridGame_Approach2:
    def gridGame(self, grid: List[List[int]]) -> int:
        min_result = float('inf')
        row1_sum = sum(grid[0])
        row2_sum = 0

        for i in range(len(grid[0])):
            row1_sum -= grid[0][i]
            min_result = min(min_result, max(row1_sum, row2_sum))
            row2_sum += grid[1][i]

        return min_result
```

### 🐍 Python 3: ✅🔥Beats 100%✅⚜️ || ⚜️CPP, Python, Java and JavaScript✅ ||🤖 Robot Path Optimization 🚶‍♀️ — [`Solution2017_GridGame_Approach3.py`](./Solution2017_GridGame_Approach3.py)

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

```python
class Solution2017_GridGame_Approach3:
    def gridGame(self, grid):
        top = sum(grid[0])
        bottom = 0
        res = float('inf')

        for i in range(len(grid[0])):
            top -= grid[0][i]
            res = min(res, max(top, bottom))
            bottom += grid[1][i]

        return res
```
