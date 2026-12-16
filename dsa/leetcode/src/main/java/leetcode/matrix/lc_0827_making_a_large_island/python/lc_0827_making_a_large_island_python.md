[← Back to Matrices & Grids](../../README.md)

# 🧩 #827 — Making A Large Island (Python)

## 📖 Problem Statement

You are given an `n x n` binary matrix `grid`. You are allowed to change **at most one** `0` to be `1`.

Return _the size of the largest**island** in_ `grid` _after applying this operation_.

An **island** is a 4-directionally connected group of `1`s.

**Example 1:**
    
    
    **Input:** grid = [[1,0],[0,1]]
    **Output:** 3
    **Explanation:** Change one 0 to 1 and connect two 1s, then we get an island with area = 3.
    

**Example 2:**
    
    
    **Input:** grid = [[1,1],[1,0]]
    **Output:** 4
    **Explanation:** Change the 0 to 1 and make the island bigger, only one island with area = 4.

**Example 3:**
    
    
    **Input:** grid = [[1,1],[1,1]]
    **Output:** 4
    **Explanation:** Can't change any 0 to 1, only one island with area = 4.
    

**Constraints:**

  * `n == grid.length`
  * `n == grid[i].length`
  * `1 <= n <= 500`
  * `grid[i][j]` is either `0` or `1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0827_MakingALargeIsland_Approach1_test.py`](../../../../../../test/python/matrix/lc_0827_making_a_large_island/Solution0827_MakingALargeIsland_Approach1_test.py) · [`Solution0827_MakingALargeIsland_Approach2_test.py`](../../../../../../test/python/matrix/lc_0827_making_a_large_island/Solution0827_MakingALargeIsland_Approach2_test.py) · [`Solution0827_MakingALargeIsland_Approach3_test.py`](../../../../../../test/python/matrix/lc_0827_making_a_large_island/Solution0827_MakingALargeIsland_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0827_MakingALargeIsland_Approach1.py`](./Solution0827_MakingALargeIsland_Approach1.py)

```python
class Solution0827_MakingALargeIsland_Approach1:
    def largestIsland(self, grid: List[List[int]]) -> int:
        island_sizes = {}
        island_id = 2

        # Step 1: Mark all islands and calculate their sizes
        for current_row in range(len(grid)):
            for current_column in range(len(grid[0])):
                if grid[current_row][current_column] == 1:
                    island_sizes[island_id] = self.explore_island(
                        grid, island_id, current_row, current_column
                    )
                    island_id += 1

        # If there are no islands, return 1
        if not island_sizes:
            return 1

        # If the entire grid is one island, return its size or size +
        if len(island_sizes) == 1:
            island_id -= 1
            return (
                island_sizes[island_id]
                if island_sizes[island_id] == len(grid) * len(grid[0])
                else island_sizes[island_id] + 1
            )

        max_island_size = 1

        # Step 2: Try converting every 0 to 1 and calculate the resulting island size
        for current_row in range(len(grid)):
            for current_column in range(len(grid[0])):
                if grid[current_row][current_column] == 0:
                    current_island_size = 1
                    neighboring_islands = set()

                    # Check down
                    if (
                        current_row + 1 < len(grid)
                        and grid[current_row + 1][current_column] > 1
                    ):
                        neighboring_islands.add(
                            grid[current_row + 1][current_column]
                        )

                    # Check up
                    if (
                        current_row - 1 >= 0
                        and grid[current_row - 1][current_column] > 1
                    ):
                        neighboring_islands.add(
                            grid[current_row - 1][current_column]
                        )

                    # Check right
                    if (
                        current_column + 1 < len(grid[0])
                        and grid[current_row][current_column + 1] > 1
                    ):
                        neighboring_islands.add(
                            grid[current_row][current_column + 1]
                        )

                    # Check left
                    if (
                        current_column - 1 >= 0
                        and grid[current_row][current_column - 1] > 1
                    ):
                        neighboring_islands.add(
                            grid[current_row][current_column - 1]
                        )

                    # Sum the sizes of all unique neighboring islands
                    for island_id in neighboring_islands:
                        current_island_size += island_sizes[island_id]
                    max_island_size = max(max_island_size, current_island_size)

        return max_island_size

    def explore_island(
        self,
        grid: List[List[int]],
        island_id: int,
        current_row: int,
        current_column: int,
    ) -> int:
        if (
            current_row < 0
            or current_row >= len(grid)
            or current_column < 0
            or current_column >= len(grid[0])
            or grid[current_row][current_column] != 1
        ):
            return 0

        grid[current_row][current_column] = island_id

        return (
            1
            + self.explore_island(
                grid, island_id, current_row + 1, current_column
            )
            + self.explore_island(
                grid, island_id, current_row - 1, current_column
            )
            + self.explore_island(
                grid, island_id, current_row, current_column + 1
            )
            + self.explore_island(
                grid, island_id, current_row, current_column - 1
            )
        )
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0827_MakingALargeIsland_Approach2.py`](./Solution0827_MakingALargeIsland_Approach2.py)

```python
class DisjointSet:
    def __init__(self, n: int):
        self.parent = [i for i in range(n)]
        self.island_size = [1] * n

    # Function to find the root of a node with path compression
    def find_root(self, node: int) -> int:

        if self.parent[node] == node:
            return node

        self.parent[node] = self.find_root(self.parent[node])
        return self.parent[node]

    # Function to union two sets based on size
    def union_nodes(self, node_a: int, node_b: int):

        root_a = self.find_root(node_a)
        root_b = self.find_root(node_b)

        # Already in the same set
        if root_a == root_b:
            return

        # Union by size: Attach the smaller island to the larger one
        if self.island_size[root_a] < self.island_size[root_b]:
            # Attach root_a to root_b
            self.parent[root_a] = root_b
            # Update size of root_b's island
            self.island_size[root_b] += self.island_size[root_a]
        else:
            # Attach root_b to root_a
            self.parent[root_b] = root_a
            # Update size of root_a's island
            self.island_size[root_a] += self.island_size[root_b]


class Solution0827_MakingALargeIsland_Approach2:
    def largestIsland(self, grid: list[list[int]]) -> int:
        rows = len(grid)
        columns = len(grid[0])

        # Initialize DSU for the entire grid
        ds = DisjointSet(rows * columns)

        # Direction vectors for traversing up, down, left, and right
        row_directions = [1, -1, 0, 0]
        column_directions = [0, 0, 1, -1]

        # Step 1: Union adjacent `1`s in the grid
        for current_row in range(rows):
            for current_column in range(columns):
                if grid[current_row][current_column] == 1:

                    # Flatten 2D index to 1D
                    current_node = (columns * current_row) + current_column

                    for direction in range(4):
                        neighbor_row = current_row + row_directions[direction]
                        neighbor_column = (
                            current_column + column_directions[direction]
                        )

                        # Check bounds and ensure the neighbor is also `1`
                        if (
                            0 <= neighbor_row < rows
                            and 0 <= neighbor_column < columns
                            and grid[neighbor_row][neighbor_column] == 1
                        ):
                            neighbor_node = (
                                columns * neighbor_row + neighbor_column
                            )

                            ds.union_nodes(current_node, neighbor_node)

        # Step 2: Calculate the maximum possible island size
        max_island_size = 0

        # Flag to check if there are any zeros in the grid
        has_zero = False

        # To store unique roots for a `0`'s neighbors
        unique_roots = set()

        for current_row in range(rows):
            for current_column in range(columns):
                if grid[current_row][current_column] == 0:
                    has_zero = True

                    # Start with the flipped `0`
                    current_island_size = 1

                    for direction in range(4):
                        neighbor_row = current_row + row_directions[direction]
                        neighbor_column = (
                            current_column + column_directions[direction]
                        )

                        # Check bounds and ensure the neighbor is `1`
                        if (
                            0 <= neighbor_row < rows
                            and 0 <= neighbor_column < columns
                            and grid[neighbor_row][neighbor_column] == 1
                        ):
                            neighbor_node = (
                                columns * neighbor_row + neighbor_column
                            )

                            root = ds.find_root(neighbor_node)
                            unique_roots.add(root)

                    # Sum up the sizes of unique neighboring islands
                    for root in unique_roots:
                        current_island_size += ds.island_size[root]

                    # Clear the set for the next `0`
                    unique_roots.clear()

                    # Update the result with the largest island size found
                    max_island_size = max(max_island_size, current_island_size)

        # If there are no zeros, the largest island is the entire grid
        if not has_zero:
            return rows * columns
        return max_island_size
```

### 🐍 Python 3: UnionFind with Size member vs DFS vs BFS||39ms Beats 99.53% — [`Solution0827_MakingALargeIsland_Approach3.py`](./Solution0827_MakingALargeIsland_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Try UnionFind to solve. Since the question asks the size of the largest island by flipping at most 1 extra 0-cell; the Size -optimization is used instead of rank.

Python code is made.
2nd approach uses DFS; 3rd approach uses BFS.
**Approach**

<!-- Describe your approach to solving the problem. -->
[Please turn on English subtitle if necessary]
1. Define the Union find class, make all member public, especially `Size`
2. let `n` be a member variable for the class Solution
3. define function  bool `inside(int i, int j)` to check if `(i, j)` is within the `grid`
4. define the function `idx(int i,  int j)` as the mapping value `i*n+j`
5. In `largestIsland(vector<vector<int>>& grid)`, let `n=|grid|, N=n*n`
6. let `int d[5]={0,1,0,-1,0}`  denote the 4 directions  for adjacent cell.
7. Declare the UnionFind object `G(N)`
8. `Let maxSz=1`. Proceed a double loop for each `grid[i][j]==1`, it only consider 2 adjacent cells downward & rightward such as for example

9. Use a double loop to transverse `grid[i][j]==0`; it has at most 4 adjacent islands to merge a larger island. Let `int component[4]={N, N, N, N};`

10. If `cz>0`, sort `component`; `sz=1+sum(G.Size[c]  for unique c in component)`; update `maxSz=max(maxSz, sz)`
11. `maxSz` is the answer

**UnionFind makes some quesitions easier**

the Union Find class with members `root`, `Size`, `Find`, `Union`, `connected`! The very crucial fact is that **every vertex in a connected component shares a common root, i.e. x is connected to y** $\iff$ Find(x)==Find(y) $\iff$ root[x]==root[y]

Some problems is good solved by used UnionFind

[1971. Find if Path Exists in Graph](https://leetcode.com/problems/find-if-path-exists-in-graph/solutions/5052126/union-find-is-good-vs-dfs-vs-bfs-193ms-beats-99-93)
[2658. Maximum Number of Fish in a Grid](https://leetcode.com/problems/maximum-number-of-fish-in-a-grid/solutions/6337415/ez-dfsc-beats-100-by-anwendeng-nd07/)
[684. Redundant Connection](https://leetcode.com/problems/redundant-connection/solutions/6341974/unionfind-is-goodbeats-100-by-anwendeng-nhlh/)
[959. Regions Cut By Slashes](https://leetcode.com/problems/regions-cut-by-slashes/solutions/5614770/unionfind-dfs-euler-theorem-v-e-f-2-beats-100/)

[Please turn English subtitles if necessary]
**UnionFind with Size used in this solution**

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n^2\alpha (n^2))$ where $\alpha(\cdot)$ is the inverse Ackermann function which grows very slowly
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(n^2)$
**Code||C++ using Unionfind class with Size| 59 ms Beats 99.33%**

**Python code slow but accepted**

**2nd approach by DFS**

1. The 2nd approach replaces DFS in the place of UnionFind to compute the component sizes; the 2nd  loop keeps the same way. the implementation is also very fast.
2. Each component has a number `comp` which does the similar function of `root` in `UnionFind`; the vector `Size` is for all `component[comp]`
3.  Time complexity is reduced to $O(N)$ where $N=n\times n$
**Code DFS | C++ 39ms Beats 99.53%**

**3rd Approach uses BFS|Just replace dfs in 2nd approach by bfs as follows|87ms Beats 98.81%**

_Explanation source: [original post](https://leetcode.com/problems/making-a-large-island/solutions/6350236/)_

```python
class UnionFind:
    def __init__(self, N):
        self.root = list(range(N))
        self.Size = [1]*N

    def Find(self, x):
        if self.root[x] != x:
            self.root[x] = self.Find(self.root[x])  # path compression
        return self.root[x]

    def Union(self, x, y):
        x = self.Find(x)
        y = self.Find(y)
        if x==y: return False

        if self.Size[x] > self.Size[y]:
            self.Size[x] += self.Size[y]
            self.root[y]=x
        else:
            self.Size[y] += self.Size[x]
            self.root[x]=y
        return True

class Solution0827_MakingALargeIsland_Approach3:
    def largestIsland(self, grid: List[List[int]]) -> int:
        n=len(grid)
        N=n*n
        d=(0, 1, 0, -1, 0)

        def inside(i, j):
            return 0<=i<n and 0<=j<n
        def idx(i, j):
            return i*n+j

        G=UnionFind(N)
        maxSz=1
        for i, row in enumerate(grid):
            for j, x in enumerate(row):
                if x==1:
                    a=idx(i, j)
                    D=grid[i+1][j] if i<n-1 else 0
                    R=grid[i][j+1] if j<n-1 else 0
                    if D>0:
                        b=a+n
                        if G.Union(a, b):
                            maxSz=max(maxSz, G.Size[G.Find(a)])
                    if R>0:
                        b=a+1
                        if G.Union(a, b):
                            maxSz=max(maxSz, G.Size[G.Find(a)])
        for i, row in enumerate(grid):
            for j, x in enumerate(row):
                if x==0:
                    component=set()
                    for a in range(4):
                        r, s=i+d[a], j+d[a+1]
                        if inside(r, s) and grid[r][s]==1:
                            component.add(G.Find(idx(r, s)))
                    if len(component)==0: continue
                    sz=1+sum(G.Size[c] for c in component)
                    maxSz=max(maxSz, sz)
        return maxSz
```
