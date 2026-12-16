<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #200 — Number of Islands

### *Matrices & Grids · Array, Depth-First Search, Breadth-First Search, Union-Find, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#200** | 🟡 Medium | Array, Depth-First Search, Breadth-First Search, Union-Find, Matrix | [`Solution0200_NumberOfIslands_Approach1.java`](./Solution0200_NumberOfIslands_Approach1.java) · [`Solution0200_NumberOfIslands_Approach2.java`](./Solution0200_NumberOfIslands_Approach2.java) | [Open Problem](https://leetcode.com/problems/number-of-islands/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Check 4 directions + Bonus Solutions — [`Solution0200_NumberOfIslands_Approach1.java`](./Solution0200_NumberOfIslands_Approach1.java)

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

```java
import java.util.*;

public class Solution0200_NumberOfIslands_Approach1 {
    public int numIslands(char[][] grid) {
        int islands = 0;
        int rows = grid.length;
        int cols = grid[0].length;
        Set<String> visited = new HashSet<>();

        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1' && !visited.contains(r + "," + c)) {
                    islands++;
                    bfs(grid, r, c, visited, directions, rows, cols);
                }
            }
        }

        return islands;        
    }

    private void bfs(char[][] grid, int r, int c, Set<String> visited, int[][] directions, int rows, int cols) {
        Queue<int[]> q = new LinkedList<>();
        visited.add(r + "," + c);
        q.add(new int[]{r, c});

        while (!q.isEmpty()) {
            int[] point = q.poll();
            int row = point[0], col = point[1];

            for (int[] direction : directions) {
                int nr = row + direction[0], nc = col + direction[1];
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == '1' && !visited.contains(nr + "," + nc)) {
                    q.add(new int[]{nr, nc});
                    visited.add(nr + "," + nc);
                }
            }
        }
    }    
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0200_NumberOfIslands_Approach2.java`](./Solution0200_NumberOfIslands_Approach2.java)

```java
import java.util.*;

public class Solution0200_NumberOfIslands_Approach2 {

    public int numIslands(char[][] grid) {
        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == '1') {
                    dfs(grid, i, j);
                    count++;
                }
            }
        }
        return count;
    }

    public void dfs(char[][] grid, int i, int j) {
        if (
            i < 0 ||
            j < 0 ||
            i >= grid.length ||
            j >= grid[0].length ||
            grid[i][j] == '0'
        ) {
            return;
        }
        grid[i][j] = '0';
        dfs(grid, i + 1, j);
        dfs(grid, i, j + 1);
        dfs(grid, i - 1, j);
        dfs(grid, i, j - 1);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0200_NumberOfIslands_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0200_number_of_islands/java/Solution0200_NumberOfIslands_Approach1Test.java)
- [`Solution0200_NumberOfIslands_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0200_number_of_islands/java/Solution0200_NumberOfIslands_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
