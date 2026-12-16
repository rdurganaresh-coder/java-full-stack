[← Back to Matrices & Grids](../../README.md)

# 🧩 #200 — Number of Islands (Python)

## 📖 Problem Statement

Given an `m x n` 2D binary grid `grid` which represents a map of `'1'`s (land) and `'0'`s (water), return _the number of islands_.

An **island** is surrounded by water and is formed by connecting adjacent lands horizontally or vertically. You may assume all four edges of the grid are all surrounded by water.

**Example 1:**
    
    
    **Input:** grid = [
      ["1","1","1","1","0"],
      ["1","1","0","1","0"],
      ["1","1","0","0","0"],
      ["0","0","0","0","0"]
    ]
    **Output:** 1
    

**Example 2:**
    
    
    **Input:** grid = [
      ["1","1","0","0","0"],
      ["1","1","0","0","0"],
      ["0","0","1","0","0"],
      ["0","0","0","1","1"]
    ]
    **Output:** 3
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 300`
  * `grid[i][j]` is `'0'` or `'1'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0200_NumberOfIslands_Approach1_test.py`](../../../../../../test/python/matrix/lc_0200_number_of_islands/Solution0200_NumberOfIslands_Approach1_test.py) · [`Solution0200_NumberOfIslands_Approach2_test.py`](../../../../../../test/python/matrix/lc_0200_number_of_islands/Solution0200_NumberOfIslands_Approach2_test.py)

### 🐍 Python 1: 【Video】Check 4 directions + Bonus Solutions — [`Solution0200_NumberOfIslands_Approach1.py`](./Solution0200_NumberOfIslands_Approach1.py)

#### 📝 Explanation

**Intuition**

Check 4 directions.

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

Actually, there isn't much to explation. We will check `4 direcitons`(`top`, `right`, `bottom`, `left`) from each place.

If we find `"1"`, we will keep the place(`row` and `column`).

But one problem is that we will keep the places where we already visited, so to prevent revisiting the same places, we also keep the places where we already visited.

---

⭐️ Points

- Check `4 directions` from each place
- If we find `"1"` and `the place is not visited yet`, keep it.

**This algorithm will visit all `"1"` places with one BFS operation if the places are connected in the same island, that means every time we start new BFS operation, the place is one of new islands.**

---

Easy!😄
Let's see solution codes!

---

---

**Complexity**

- Time complexity: $$O(r * c)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(r * c)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**Step 1: Initialize Variables**

- `islands`: A counter to keep track of the number of islands found.
- `visited`: A set to track the cells that have already been processed to avoid reprocessing them.
- `rows` and `cols`: Store the dimensions of the grid. `rows` is the number of rows, and `cols` is the number of columns.

**Step 2: Define the BFS Function**

- `bfs(r, c)`: A helper function that uses Breadth-First Search (BFS) to explore and mark all cells of the island starting from cell `(r, c)`.
- `q = deque()`: Initialize a queue to process cells. `deque` is used for efficient popping from the front.
- `visited.add((r, c))`: Mark the starting cell `(r, c)` as visited.
- `q.append((r, c))`: Add the starting cell to the queue.

**Step 3: Process the Queue**

- `while q`: Process cells in the queue until it’s empty.
- `row, col = q.popleft()`: Dequeue the front cell.
- `directions = [[1,0],[-1,0],[0,1],[0,-1]]`: Define the four possible movement directions (down, up, right, left).

**Step 4: Explore Neighbors**

- `for dr, dc in directions`: Iterate through each direction.
- `r, c = row + dr, col + dc`: Compute the new cell’s coordinates.
- `if 0 <= r < rows and 0 <= c < cols and grid[r][c] == "1" and (r, c) not in visited`: Check if the new cell is within bounds, is land (`"1"`), and has not been visited.
  - If true, add the new cell to the queue and mark it as visited.

**Step 5: Process Each Cell in Grid**

- `for r in range(rows)`: Loop through each row.
- `for c in range(cols)`: Loop through each column in the current row.
- `if grid[r][c] == "1" and (r, c) not in visited`: Check if the cell is land and hasn’t been visited.
  - If true, increment the `islands` counter and call `bfs(r, c)` to mark all connected land cells of this island.

**Step 6: Return the Result**

- After processing all cells, return the total count of `islands`.

---

**Bonus**

If we can update `grid` directly, we can write solutions below.

---

**⭐️ Subscribe URL**

**⭐️ My previous video - #217 Contains Duplicate**

_Explanation source: [original post](https://leetcode.com/problems/number-of-islands/solutions/6744132/)_

```python
class Solution0200_NumberOfIslands_Approach1:
    def numIslands(self, grid: List[List[str]]) -> int:
        islands = 0
        visited = set()
        rows, cols = len(grid), len(grid[0])

        def bfs(r, c):
            q = deque()
            visited.add((r, c))
            q.append((r, c))

            while q:
                row, col = q.popleft()
                directions = [[1,0],[-1,0],[0,1],[0,-1]]

                for dr, dc in directions:
                    r, c = row + dr, col + dc
                    if 0 <= r < rows and 0 <= c < cols and grid[r][c] == "1" and (r, c) not in visited:
                        q.append((r, c))
                        visited.add((r, c))

        for r in range(rows):
            for c in range(cols):
                if grid[r][c] == "1" and (r, c) not in visited:
                    islands += 1
                    bfs(r, c)

        return islands
```

### 🐍 Python 2: ✅ 🔥 2 ms Runtime Beats 99.67% User confirm 🔥|| Step By Steps Solution ✅ ||  Beginner Friendly  ✅ | — [`Solution0200_NumberOfIslands_Approach2.py`](./Solution0200_NumberOfIslands_Approach2.py)

#### 📝 Explanation

**Intuition**

This problem is a classic **graph traversal** task where each cell in the grid can be treated as a node. An island is defined as a connected component of '1's (land), and we need to count how many such components exist in the grid.

---

**Approach**

1. **Traversal Strategy**:
   - Use either Depth-First Search (DFS) or Breadth-First Search (BFS) to explore each island starting from a '1'.
   - Mark visited cells to avoid recounting.
2. **Implementation Steps**:
   - Iterate through all cells in the grid.
   - When a cell with '1' is found, increment the island count and start a DFS/BFS to mark all connected land cells as visited.
   - Continue until all cells are processed.
3. **Edge Cases**:
   - Grid with all '0's (output: 0 islands).
   - Grid with all '1's (output: 1 island).

---

**Complexity**

- **Time Complexity**: \( O(m \times n) \), where \( m \) and \( n \) are the dimensions of the grid, as we visit each cell once.
- **Space Complexity**:
  - DFS: \( O(m \times n) \) in the worst case due to recursion stack.
  - BFS: \( O(\min(m, n)) \) for the queue.

---

**C++ Code**

---

**Java Code**

---

**Python 3 Code**

---

**Explanation of Example 2**

**Input**:

- Island 1: Cells \((0,0), (0,1), (1,0), (1,1)\).
- Island 2: Cell \((2,2)\).
- Island 3: Cells \((3,3), (3,4)\).

**Output**: \( 3 \).

_Explanation source: [original post](https://leetcode.com/problems/number-of-islands/solutions/6056636/)_

```python
class Solution0200_NumberOfIslands_Approach2:
    def dfs(self, grid, i, j):
        m, n = len(grid), len(grid[0])
        if i < 0 or j < 0 or i >= m or j >= n or grid[i][j] == '0':
            return
        grid[i][j] = '0'
        self.dfs(grid, i + 1, j)
        self.dfs(grid, i - 1, j)
        self.dfs(grid, i, j + 1)
        self.dfs(grid, i, j - 1)

    def numIslands(self, grid: List[List[str]]) -> int:
        m, n = len(grid), len(grid[0])
        count = 0
        for i in range(m):
            for j in range(n):
                if grid[i][j] == '1':
                    count += 1
                    self.dfs(grid, i, j)
        return count
```
