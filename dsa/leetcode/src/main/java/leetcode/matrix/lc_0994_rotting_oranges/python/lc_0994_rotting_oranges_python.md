[← Back to Matrices & Grids](../../README.md)

# 🧩 #994 — Rotting Oranges (Python)

## 📖 Problem Statement

You are given an `m x n` `grid` where each cell can have one of three values:

  * `0` representing an empty cell,
  * `1` representing a fresh orange, or
  * `2` representing a rotten orange.



Every minute, any fresh orange that is **4-directionally adjacent** to a rotten orange becomes rotten.

Return _the minimum number of minutes that must elapse until no cell has a fresh orange_. If _this is impossible, return_ `-1`.

**Example 1:**

![](../java/images/lc_0994_rotting_oranges_img1.png)
    
    
    **Input:** grid = [[2,1,1],[1,1,0],[0,1,1]]
    **Output:** 4
    

**Example 2:**
    
    
    **Input:** grid = [[2,1,1],[0,1,1],[1,0,1]]
    **Output:** -1
    **Explanation:** The orange in the bottom left corner (row 2, column 0) is never rotten, because rotting only happens 4-directionally.
    

**Example 3:**
    
    
    **Input:** grid = [[0,2]]
    **Output:** 0
    **Explanation:** Since there are already no fresh oranges at minute 0, the answer is just 0.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 10`
  * `grid[i][j]` is `0`, `1`, or `2`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0994_RottingOranges_Approach1_test.py`](../../../../../../test/python/matrix/lc_0994_rotting_oranges/Solution0994_RottingOranges_Approach1_test.py) · [`Solution0994_RottingOranges_Approach2_test.py`](../../../../../../test/python/matrix/lc_0994_rotting_oranges/Solution0994_RottingOranges_Approach2_test.py)

### 🐍 Python 1: Python BFS: Easy-to-understand with Explanation — [`Solution0994_RottingOranges_Approach1.py`](./Solution0994_RottingOranges_Approach1.py)

#### 📝 Explanation

**Preamble**

I've posted a solution about a similar problem before: [#980 Uinque Paths III](https://leetcode.com/problems/unique-paths-iii/). In my opinion, the solution to this problem follows a similar train of thought, albeit using a different recursive method (BFS instead of DFS). You can read my post for problem #980 [here](https://leetcode.com/problems/unique-paths-iii/discuss/1535158/Python-Backtracking:-Easy-to-understand-with-Explanation) to understand the thought process better before continuing with this post.

---

**Introduction**

The goal is to traverse from every rotting orange (`grid[x][y]`$= 2$) through every fresh orange (`grid[x][y]`$= 1$) until all fresh oranges have been visited once (i.e. all fresh oranges have rotten) or no more traversion is possible (i.e. no adjacent fresh oranges are found).

Since, for each passing minute, all adjacent fresh oranges become rotten, we need to recursively check for the coordinates of rotting oranges after each iteration. More specifically, we only need to keep track of the oranges that have rotten in that iteration, since 1) that particular coordinate has never been reached before and thus needs to be checked for adjacent oranges; and 2) all previous coordinates have been checked previously and need not be checked again. For this purpose, we can implement a queue:

We also need to keep track of all fresh oranges, since this is our success condition. Fresh oranges are: 1) to be visited, otherwise we should return $-1$ if the orange stays fresh, and 2) visited only once, since upon visiting it becomes rotten. To perform membership checks (`(x, y) in lst`) and the deletion of $(x, y)$ in $O(1)$ time, we can utilise a set:

This leaves us with the initial population of the data structures, and the actual BFS. We can thus derive the following implementation:

1. Loop through `grid` and find the fresh and rotten oranges.
2. While there are fresh and rotten oranges to loop through, determine if any fresh oranges will become rotten in that iteration. Repeat for as many iterations as needed (BFS style).
3. Return the number of iterations, checking if there are fresh oranges remaining.

---

_Explanation source: [original post](https://leetcode.com/problems/rotting-oranges/solutions/1546489/)_

```python
class Solution0994_RottingOranges_Approach1:
    def orangesRotting(self, grid: List[List[int]]) -> int:
        visit, curr = set(), deque()
		# find all fresh and rotten oranges
        for i, j in product(range(len(grid)), range(len(grid[0]))):
            if grid[i][j] == 1:
                visit.add((i, j))
            elif grid[i][j] == 2:
                curr.append((i, j))

        result = 0
        while visit and curr:
			# BFS iteration
            for _ in range(len(curr)):
                i, j = curr.popleft()  # obtain recent rotten orange
                for coord in ((i - 1, j), (i + 1, j), (i, j - 1), (i, j + 1)):
                    if coord in visit:  # check if adjacent orange is fresh
                        visit.remove(coord)
                        curr.append(coord)
            result += 1

		# check if fresh oranges remain and return accordingly
        return -1 if visit else result
```

### 🐍 Python 2: NeetCode Python — [`Solution0994_RottingOranges_Approach2.py`](./Solution0994_RottingOranges_Approach2.py)

```python
class Solution0994_RottingOranges_Approach2:
    def orangesRotting(self, grid: List[List[int]]) -> int:
        q = collections.deque()
        fresh = 0
        time = 0

        for r in range(len(grid)):
            for c in range(len(grid[0])):
                if grid[r][c] == 1:
                    fresh += 1
                if grid[r][c] == 2:
                    q.append((r, c))

        directions = [[0, 1], [0, -1], [1, 0], [-1, 0]]
        while fresh > 0 and q:
            length = len(q)
            for i in range(length):
                r, c = q.popleft()

                for dr, dc in directions:
                    row, col = r + dr, c + dc
                    # if in bounds and nonrotten, make rotten
                    # and add to q
                    if (
                        row in range(len(grid))
                        and col in range(len(grid[0]))
                        and grid[row][col] == 1
                    ):
                        grid[row][col] = 2
                        q.append((row, col))
                        fresh -= 1
            time += 1
        return time if fresh == 0 else -1
```
