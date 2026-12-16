[← Back to Matrices & Grids](../../README.md)

# 🧩 #1034 — Coloring A Border (Python)

## 📖 Problem Statement

You are given an `m x n` integer matrix `grid`, and three integers `row`, `col`, and `color`. Each value in the grid represents the color of the grid square at that location.

Two squares are called **adjacent** if they are next to each other in any of the 4 directions.

Two squares belong to the same **connected component** if they have the same color and they are adjacent.

The **border of a connected component** is all the squares in the connected component that are either adjacent to (at least) a square not in the component, or on the boundary of the grid (the first or last row or column).

You should color the **border** of the **connected component** that contains the square `grid[row][col]` with `color`.

Return _the final grid_.

**Example 1:**
    
    
    **Input:** grid = [[1,1],[1,2]], row = 0, col = 0, color = 3
    **Output:** [[3,3],[3,2]]
    

**Example 2:**
    
    
    **Input:** grid = [[1,2,2],[2,3,2]], row = 0, col = 1, color = 3
    **Output:** [[1,3,3],[2,3,3]]
    

**Example 3:**
    
    
    **Input:** grid = [[1,1,1],[1,1,1],[1,1,1]], row = 1, col = 1, color = 2
    **Output:** [[2,2,2],[2,1,2],[2,2,2]]
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 50`
  * `1 <= grid[i][j], color <= 1000`
  * `0 <= row < m`
  * `0 <= col < n`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1034_ColoringABorder_Approach1_test.py`](../../../../../../test/python/matrix/lc_1034_coloring_a_border/Solution1034_ColoringABorder_Approach1_test.py) · [`Solution1034_ColoringABorder_Approach2_test.py`](../../../../../../test/python/matrix/lc_1034_coloring_a_border/Solution1034_ColoringABorder_Approach2_test.py)

### 🐍 Python 1: 🎨 Coloring a Border (BFS – Simple Grid Traversal) — [`Solution1034_ColoringABorder_Approach1.py`](./Solution1034_ColoringABorder_Approach1.py)

#### 📝 Explanation

---

**🧠 Intuition**

We are given:

* A starting cell `(row, col)`
* A grid with colors
* A new `color`

All connected cells with the **same original color** form a component.
But we **only need to recolor the border cells** of this component — **not the internal cells**.

👉 A cell is a **border cell** if:

* It lies on the edge of the grid, **OR**
* It has at least one neighboring cell with a **different color**

---

**📐 Diagram Explanation**

**Example**

**Connected Component (color = 2)**

**Border Cells (marked B)**

After coloring:

✅ Only **border cells** are recolored

---

**⚙️ Approach (BFS – Flood Fill)**

1. Start BFS from `(row, col)`
2. Store visited cells to avoid repetition
3. For each cell:

   * Check its **4 directions**
   * Mark it as border if:

     * It goes out of grid bounds
     * OR neighbor has different color
4. Save all border cells
5. After BFS, recolor only the border cells

---

**📊 Complexity**

* **Time Complexity:**
  [
  O(m \times n)
  ]
  Each cell is processed once.

* **Space Complexity:**
  [
  O(m \times n)
  ]
  For the visited set and BFS queue.

---

**🧑‍💻 Code (Python – Clean & Commented)**

---

**⭐ Why This Solution Is Easy to Understand**

✔ BFS explores the full connected component
✔ Clear border detection logic
✔ Only recolors after traversal (safe)
✔ Beginner-friendly grid traversal

Your support really helps me keep writing simple explanations 😄

_Explanation source: [original post](https://leetcode.com/problems/coloring-a-border/solutions/7488321/)_

```python
class Solution1034_ColoringABorder_Approach1:
    def colorBorder(self, grid: List[List[int]], row: int, col: int, color: int) -> List[List[int]]:
        queue = [(row, col)]
        visited = set()
        directions = [[1,0], [0,1], [-1,0], [0,-1]]

        result = []
        m = len(grid)
        n = len(grid[0])
        original_color = grid[row][col]

        while queue:
            x, y = queue.pop(0)
            visited.add((x, y))
            is_border = False

            for direction in directions:
                newX = x + direction[0]
                newY = y + direction[1]

                if newX < 0 or newX >= m or newY < 0 or newY >= n:
                    is_border = True

                elif grid[newX][newY] != original_color:
                    is_border = True

                elif grid[newX][newY] == original_color and (newX, newY) not in visited:
                    queue.append((newX, newY))

            if is_border:
                result.append((x, y))

        for x, y in result:
            grid[x][y] = color

        return grid
```

### 🐍 Python 2: Simple BFS Approach — [`Solution1034_ColoringABorder_Approach2.py`](./Solution1034_ColoringABorder_Approach2.py)

#### 📝 Explanation

**Intuition**

My first thoughts were that this is a typical BFS problem where you want to start on the given index and perform a typical BFS with some constraints unique to the problem.

**Approach**

My intuition was correct and the constraints to this problem were finding the 'border'. Essentially the border is when the next element in the BFS has a different color and when the grid element is at the edge of the 2d array. This is implemented with the if statements within the BFS, one for checking if its at the array's edge and another for checking if the next element in the BFS is a different color, or else it appends it like usual.

**Complexity**

- Time complexity: O(m*n)

- Space complexity: O(m*n)

_Explanation source: [original post](https://leetcode.com/problems/coloring-a-border/solutions/6321583/)_

```python
class Solution1034_ColoringABorder_Approach2:
    def colorBorder(self, grid: List[List[int]], row: int, col: int, color: int) -> List[List[int]]:
        rows, columns = len(grid), len(grid[0])
        visited = [[False for _ in range(columns)] for _ in range(rows)]
        dir = [(1, 0), (-1, 0), (0, 1), (0, -1)]

        queue = deque([(row, col)])
        targetColor = grid[row][col]
        visited[row][col] = True

        while queue:
            x, y = queue.popleft()
            visited[x][y] = True

            if x==rows-1 or x==0 or y==columns-1 or y==0: 
                grid[x][y] = color

            for dx, dy in dir:
                nx, ny = x + dx, y + dy
                if 0<=nx<rows and 0<=ny<columns and not visited[nx][ny]:
                    if (grid[nx][ny] != targetColor):
                        grid[x][y] = color
                    else:
                        queue.append((nx, ny))
        return grid
```
