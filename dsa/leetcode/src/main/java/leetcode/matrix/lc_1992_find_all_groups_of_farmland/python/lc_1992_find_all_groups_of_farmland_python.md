[← Back to Matrices & Grids](../../README.md)

# 🧩 #1992 — Find All Groups of Farmland (Python)

## 📖 Problem Statement

You are given a **0-indexed** `m x n` binary matrix `land` where a `0` represents a hectare of forested land and a `1` represents a hectare of farmland.

To keep the land organized, there are designated rectangular areas of hectares that consist **entirely** of farmland. These rectangular areas are called **groups**. No two groups are adjacent, meaning farmland in one group is **not** four-directionally adjacent to another farmland in a different group.

`land` can be represented by a coordinate system where the top left corner of `land` is `(0, 0)` and the bottom right corner of `land` is `(m-1, n-1)`. Find the coordinates of the top left and bottom right corner of each **group** of farmland. A **group** of farmland with a top left corner at `(r_1, c_1)` and a bottom right corner at `(r_2, c_2)` is represented by the 4-length array `[r_1, c_1, r_2, c_2].`

Return _a 2D array containing the 4-length arrays described above for each**group** of farmland in _`land` _. If there are no groups of farmland, return an empty array. You may return the answer in**any order**_.

**Example 1:**

![](../java/images/lc_1992_find_all_groups_of_farmland_img1.png)
    
    
    **Input:** land = [[1,0,0],[0,1,1],[0,1,1]]
    **Output:** [[0,0,0,0],[1,1,2,2]]
    **Explanation:**
    The first group has a top left corner at land[0][0] and a bottom right corner at land[0][0].
    The second group has a top left corner at land[1][1] and a bottom right corner at land[2][2].
    

**Example 2:**

![](../java/images/lc_1992_find_all_groups_of_farmland_img2.png)
    
    
    **Input:** land = [[1,1],[1,1]]
    **Output:** [[0,0,1,1]]
    **Explanation:**
    The first group has a top left corner at land[0][0] and a bottom right corner at land[1][1].
    

**Example 3:**

![](../java/images/lc_1992_find_all_groups_of_farmland_img3.png)
    
    
    **Input:** land = [[0]]
    **Output:** []
    **Explanation:**
    There are no groups of farmland.
    

**Constraints:**

  * `m == land.length`
  * `n == land[i].length`
  * `1 <= m, n <= 300`
  * `land` consists of only `0`'s and `1`'s.
  * Groups of farmland are **rectangular** in shape.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1992_FindAllGroupsOfFarmland_Approach1_test.py`](../../../../../../test/python/matrix/lc_1992_find_all_groups_of_farmland/Solution1992_FindAllGroupsOfFarmland_Approach1_test.py) · [`Solution1992_FindAllGroupsOfFarmland_Approach2_test.py`](../../../../../../test/python/matrix/lc_1992_find_all_groups_of_farmland/Solution1992_FindAllGroupsOfFarmland_Approach2_test.py) · [`Solution1992_FindAllGroupsOfFarmland_Approach3_test.py`](../../../../../../test/python/matrix/lc_1992_find_all_groups_of_farmland/Solution1992_FindAllGroupsOfFarmland_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1992_FindAllGroupsOfFarmland_Approach1.py`](./Solution1992_FindAllGroupsOfFarmland_Approach1.py)

```python
class Solution1992_FindAllGroupsOfFarmland_Approach1:
    def __init__(self):
        # The four directions in which traversal will be done.
        self.dirs = [(-1, 0), (0, -1), (0, 1), (1, 0)]
        # Global variables with 0 value initially.
        self.row2, self.col2 = 0, 0

    # Returns true if the coordinate is within the boundary of the matrix.
    def is_within_farm(self, x: int, y: int, n: int, m: int) -> bool:
        return 0 <= x < n and 0 <= y < m

    def dfs(self, land: List[List[int]], visited: List[List[bool]], x: int, y: int):
        visited[x][y] = True
        # Maximum x and y for the bottom-right cell.
        self.row2 = max(self.row2, x)
        self.col2 = max(self.col2, y)

        for dir in self.dirs:
            # Neighbor cell coordinates.
            new_x, new_y = x + dir[0], y + dir[1]

            # If the neighbor is within the matrix and is a farmland cell and is not visited yet.
            if (
                self.is_within_farm(new_x, new_y, len(land), len(land[0]))
                and not visited[new_x][new_y]
                and land[new_x][new_y] == 1
            ):
                self.dfs(land, visited, new_x, new_y)

    def findFarmland(self, land: List[List[int]]) -> List[List[int]]:
        visited = [[False] * len(land[0]) for _ in range(len(land))]
        ans = []

        for row1 in range(len(land)):
            for col1 in range(len(land[0])):
                if land[row1][col1] == 1 and not visited[row1][col1]:
                    self.row2, self.col2 = 0, 0

                    self.dfs(land, visited, row1, col1)

                    ans.append([row1, col1, self.row2, self.col2])

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1992_FindAllGroupsOfFarmland_Approach2.py`](./Solution1992_FindAllGroupsOfFarmland_Approach2.py)

```python
class Solution1992_FindAllGroupsOfFarmland_Approach2:
    # The four directions in which traversal will be done.
    dirs = [(-1, 0), (0, -1), (0, 1), (1, 0)]

    # Returns true if the coordinate is within the boundary of the matrix.
    def is_within_farm(self, x: int, y: int, n: int, m: int) -> bool:
        return 0 <= x < n and 0 <= y < m

    def bfs(self, q: deque, land: List[List[int]], visited: List[List[bool]]) -> tuple:
        curr = (0, 0)

        while q:
            curr = q.popleft()
            x, y = curr

            for dir in self.dirs:
                # Neighbor cell coordinates.
                new_x, new_y = x + dir[0], y + dir[1]

                # If the neighbor is within the matrix, is a farmland cell, and is not visited yet.
                if self.is_within_farm(new_x, new_y, len(land), len(land[0])) and not visited[new_x][new_y] and land[new_x][new_y] == 1:
                    visited[new_x][new_y] = True
                    q.append((new_x, new_y))

        return curr

    def findFarmland(self, land: List[List[int]]) -> List[List[int]]:
        visited = [[False] * len(land[0]) for _ in range(len(land))]
        ans = []

        for row1 in range(len(land)):
            for col1 in range(len(land[0])):
                if land[row1][col1] == 1 and not visited[row1][col1]:
                    q = deque([(row1, col1)])
                    visited[row1][col1] = True

                    last = self.bfs(q, land, visited)

                    ans.append([row1, col1, last[0], last[1]])

        return ans
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1992_FindAllGroupsOfFarmland_Approach3.py`](./Solution1992_FindAllGroupsOfFarmland_Approach3.py)

```python
class Solution1992_FindAllGroupsOfFarmland_Approach3:
    def findFarmland(self, land: List[List[int]]) -> List[List[int]]:
        m, n = len(land), len(land[0])
        res = []

        for row1 in range(m):
            for col1 in range(n):
                if land[row1][col1]:
                    x, y = row1, col1

                    while x < m and land[x][col1]:
                        y = col1
                        while y < n and land[x][y]:
                            land[x][y] = 0
                            y += 1
                        x += 1

                    res.append([row1, col1, x - 1, y - 1])

        return res
```
