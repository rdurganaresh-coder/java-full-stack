[← Back to Matrices & Grids](../../README.md)

# 🧩 #803 — Bricks Falling When Hit (Python)

## 📖 Problem Statement

You are given an `m x n` binary `grid`, where each `1` represents a brick and `0` represents an empty space. A brick is **stable** if:

  * It is directly connected to the top of the grid, or
  * At least one other brick in its four adjacent cells is **stable**.



You are also given an array `hits`, which is a sequence of erasures we want to apply. Each time we want to erase the brick at the location `hits[i] = (row_i, col_i)`. The brick on that location (if it exists) will disappear. Some other bricks may no longer be stable because of that erasure and will **fall**. Once a brick falls, it is **immediately** erased from the `grid` (i.e., it does not land on other stable bricks).

Return _an array_`result` _, where each_`result[i]`_is the number of bricks that will**fall** after the _`i^th` _erasure is applied._

**Note** that an erasure may refer to a location with no brick, and if it does, no bricks drop.

**Example 1:**
    
    
    **Input:** grid = [[1,0,0,0],[1,1,1,0]], hits = [[1,0]]
    **Output:** [2]
    **Explanation:** Starting with the grid:
    [[1,0,0,0],
     [_1_ ,1,1,0]]
    We erase the underlined brick at (1,0), resulting in the grid:
    [[1,0,0,0],
     [0,_1_ ,_1_ ,0]]
    The two underlined bricks are no longer stable as they are no longer connected to the top nor adjacent to another stable brick, so they will fall. The resulting grid is:
    [[1,0,0,0],
     [0,0,0,0]]
    Hence the result is [2].
    

**Example 2:**
    
    
    **Input:** grid = [[1,0,0,0],[1,1,0,0]], hits = [[1,1],[1,0]]
    **Output:** [0,0]
    **Explanation:** Starting with the grid:
    [[1,0,0,0],
     [1,_1_ ,0,0]]
    We erase the underlined brick at (1,1), resulting in the grid:
    [[1,0,0,0],
     [1,0,0,0]]
    All remaining bricks are still stable, so no bricks fall. The grid remains the same:
    [[1,0,0,0],
     [_1_ ,0,0,0]]
    Next, we erase the underlined brick at (1,0), resulting in the grid:
    [[1,0,0,0],
     [0,0,0,0]]
    Once again, all remaining bricks are still stable, so no bricks fall.
    Hence the result is [0,0].
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 200`
  * `grid[i][j]` is `0` or `1`.
  * `1 <= hits.length <= 4 * 10^4`
  * `hits[i].length == 2`
  * `0 <= x_i <= m - 1`
  * `0 <= y_i <= n - 1`
  * All `(x_i, y_i)` are unique.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0803_BricksFallingWhenHit_Approach1_test.py`](../../../../../../test/python/matrix/lc_0803_bricks_falling_when_hit/Solution0803_BricksFallingWhenHit_Approach1_test.py) · [`Solution0803_BricksFallingWhenHit_Approach2_test.py`](../../../../../../test/python/matrix/lc_0803_bricks_falling_when_hit/Solution0803_BricksFallingWhenHit_Approach2_test.py) · [`Solution0803_BricksFallingWhenHit_Approach3_test.py`](../../../../../../test/python/matrix/lc_0803_bricks_falling_when_hit/Solution0803_BricksFallingWhenHit_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0803_BricksFallingWhenHit_Approach1.py`](./Solution0803_BricksFallingWhenHit_Approach1.py)

```python
class DSU:
    def __init__(self, R, C):
        #R * C is the source, and isn't a grid square
        self.par = range(R*C + 1)
        self.rnk = [0] * (R*C + 1)
        self.sz = [1] * (R*C + 1)

    def find(self, x):
        if self.par[x] != x:
            self.par[x] = self.find(self.par[x])
        return self.par[x]

    def union(self, x, y):
        xr, yr = self.find(x), self.find(y)
        if xr == yr: return
        if self.rnk[xr] < self.rnk[yr]:
            xr, yr = yr, xr
        if self.rnk[xr] == self.rnk[yr]:
            self.rnk[xr] += 1

        self.par[yr] = xr
        self.sz[xr] += self.sz[yr]

    def size(self, x):
        return self.sz[self.find(x)]

    def top(self):
        # Size of component at ephemeral "source" node at index R*C,
        # minus 1 to not count the source itself in the size
        return self.size(len(self.sz) - 1) - 1

class Solution0803_BricksFallingWhenHit_Approach1(object):
    def hitBricks(self, grid, hits):
        R, C = len(grid), len(grid[0])
        def index(r, c):
            return r * C + c

        def neighbors(r, c):
            for nr, nc in ((r-1, c), (r+1, c), (r, c-1), (r, c+1)):
                if 0 <= nr < R and 0 <= nc < C:
                    yield nr, nc

        A = [row[:] for row in grid]
        for i, j in hits:
            A[i][j] = 0

        dsu = DSU(R, C)
        for r, row in enumerate(A):
            for c, val in enumerate(row):
                if val:
                    i = index(r, c)
                    if r == 0:
                        dsu.union(i, R*C)
                    if r and A[r-1][c]:
                        dsu.union(i, index(r-1, c))
                    if c and A[r][c-1]:
                        dsu.union(i, index(r, c-1))

        ans = []
        for r, c in reversed(hits):
            pre_roof = dsu.top()
            if grid[r][c] == 0:
                ans.append(0)
            else:
                i = index(r, c)
                for nr, nc in neighbors(r, c):
                    if A[nr][nc]:
                        dsu.union(i, index(nr, nc))
                if r == 0:
                    dsu.union(i, R*C)
                A[r][c] = 1
                ans.append(max(0, dsu.top() - pre_roof - 1))
        return ans[::-1]
```

### 🐍 Python 2:  Python3 solution with step by step explanation✅ — [`Solution0803_BricksFallingWhenHit_Approach2.py`](./Solution0803_BricksFallingWhenHit_Approach2.py)

#### 📝 Explanation

**Intuition**

1. The key observation is that bricks only fall if they lose their connection to
          the top row or any other stable brick.

  1. We can use a Union-Find data structure to efficiently track the connectivity  of bricks.

**Approach**

1. **Preprocess:**
           - Connect all initially stable bricks (including those connected to the top row)
             using Union-Find.
        2. **Simulate Hits:**
           - Simulate hits in reverse order:
             - Remove the hit brick and disconnect it from its neighbors.
             - Check if the top row is still connected to the virtual top row.
             - Revert the hit and reconnect the brick to its neighbors.
             - Calculate the difference in the number of stable bricks
               to determine the number of fallen bricks.

**Complexity**

- Time complexity: O(M * N * log(M * N))
          Union-Find operations (find and union) have amortized O(log(N)) time complexity.

- Space complexity: O(M * N)
           To store the grid, Union-Find data structures, and intermediate results.

_Explanation source: [original post](https://leetcode.com/problems/bricks-falling-when-hit/solutions/6336647/)_

```python
class UnionFind:
    def __init__(self, n): 
        self.parent = list(range(n))  # Initialize parent array
        self.rank = [1] * n  # Initialize rank array

    def find(self, p): 
        if p != self.parent[p]: 
            self.parent[p] = self.find(self.parent[p])  # Path compression
        return self.parent[p]

    def union(self, p, q):
        root_p, root_q = self.find(p), self.find(q)
        if root_p == root_q: return False  # Already in the same set
        if self.rank[root_p] > self.rank[root_q]: 
            root_p, root_q = root_q, root_p  # Union by rank
        self.parent[root_p] = root_q
        self.rank[root_q] += self.rank[root_p]
        return True 

class Solution0803_BricksFallingWhenHit_Approach2:
    def hitBricks(self, grid: List[List[int]], hits: List[List[int]]) -> List[int]:
        m, n = len(grid), len(grid[0]) 

        seen = set() 
        for i, j in hits: 
            if grid[i][j]: 
                seen.add((i, j))  # Record hit locations
                grid[i][j] = 0  # Simulate initial hits

        uf = UnionFind(m*n+1)  # Create Union-Find with virtual top row
        for j in range(n): 
            if grid[0][j]: 
                uf.union(j, m*n)  # Connect top row to virtual top row

        for i in range(m): 
            for j in range(n): 
                if grid[i][j]: 
                    for ii, jj in (i-1, j), (i, j-1): 
                        if 0 <= ii < m and 0 <= jj < n and grid[ii][jj]: 
                            uf.union(i*n+j, ii*n+jj)  # Connect adjacent bricks

        ans = []
        prev_stable = uf.rank[uf.find(m*n)]  # Initial stable bricks

        for i, j in reversed(hits): 
            if (i, j) in seen: 
                grid[i][j] = 1  # Revert the hit
                if i == 0: uf.union(j, m*n)  # Reconnect to top if on top row
                for ii, jj in (i-1, j), (i, j-1), (i, j+1), (i+1, j): 
                    if 0 <= ii < m and 0 <= jj < n and grid[ii][jj]: 
                        uf.union(i*n+j, ii*n+jj)  # Reconnect to neighbors
                curr_stable = uf.rank[uf.find(m*n)]  # Count stable bricks
                ans.append(max(0, curr_stable - prev_stable - 1))  # Calculate fallen bricks
                prev_stable = curr_stable
            else: 
                ans.append(0)  # No bricks fall if initially empty

        return ans[::-1]
```

### 🐍 Python 3: Fast and Simple Python Union Find Solution  — [`Solution0803_BricksFallingWhenHit_Approach3.py`](./Solution0803_BricksFallingWhenHit_Approach3.py)

#### 📝 Explanation

**Intuition**

The key idea is to determine how many bricks become connected to the “roof” (i.e. the top row) after a series of hits are reversed. In the original grid, when a brick is hit (removed), some bricks that were previously connected to the top may lose their support and fall. Instead of simulating the falling process in a forward manner (which is tricky due to cascading effects), the solution works in reverse:

**Reverse Thinking**

Remove all the bricks indicated in the hits first. Then, reconnect the remaining grid using a union-find (disjoint-set) data structure so that each brick is associated with a connected component.

**Connecting to the Roof**

Treat the top row (or a dummy “roof” node) as the source of stability. When bricks are connected to this roof node, they are “stable” and will not fall.

**Reversal Process**

Add back the bricks one by one in the reverse order of the hits. For each brick added back, union it with its 4 neighbors (if present) and possibly with the roof if it lies on the top row. By comparing the size of the roof-connected component before and after this union operation, you can infer how many additional bricks (besides the one just added) become stable, which, in the forward process, corresponds to the number of bricks that would have fallen.

**Approach**

**1. Preprocessing the Grid**

- Create a copy of the original grid and decrement the brick value at each hit location so that the brick is “removed” (note that if a brick was hit more than once, the grid value could go below zero).

**2. Initial Union-Find Setup**

- Create arrays for parent and size of each component (with an extra element for the "roof" node).
- Treat each grid cell as an index. The roof is a special index at the end.
- Connect bricks in the new grid copy (after hits) that remain (value ≥1).
- If a brick is in the top row, union it with the roof node.
- Only connect with the left and top neighbor as you iterate row-wise, ensuring every brick is connected to already processed neighbors.

**3. Processing Hits in Reverse**

- Initialize an empty result list.
- For each hit (in reverse order), first record the current size of the roof component.
- If the position hit originally is not a brick anymore, the result is 0 (no brick is recovered).
- Otherwise, restore the brick and union it with its four neighbors. If the brick is in the top row, union it directly with the roof.
- Compare the size of the roof component after the unions with the size before. The difference (excluding the restored brick itself) gives the number of bricks that become connected (i.e. they “fall back” into place in the original scenario).
- Append this difference to the result list.
- Finally, reverse the result list to match the order of the original hits.

**Complexity**

- Time complexity:
    O( m × n + hits × 4 × α(m × n) ) where α is the inverse Ackermann function

- Space complexity:
    O(mxn)

_Explanation source: [original post](https://leetcode.com/problems/bricks-falling-when-hit/solutions/6710934/)_

```python
class Solution0803_BricksFallingWhenHit_Approach3:
    def hitBricks(self, grid: List[List[int]], hits: List[List[int]]) -> List[int]:

        m,n = len(grid), len(grid[0])
        roof = m * n
        parent = [ i for i in range(roof + 1)]
        size = [1] * (roof + 1)
        # setting size to large number, so that all nodes have roof as parent
        size[roof] = int(1e7)

        def index(i,j): return i * n + j

        def union(x,y):

            par_x = find(x)
            par_y = find(y)

            if par_x == par_y: return
            if size[par_x] > size[par_y]:
                parent[par_y] = par_x
                size[par_x] += size[par_y]
            else:
                parent[par_x] = par_y
                size[par_y] += size[par_x]

        def find(x):
            if x != parent[x]:
                parent[x] = find(parent[x])
            return parent[x]

        # using union find to keep track of connected components
        # setting roof as the parent for all nodes 
        # create a copy of grid where all erasures are applied
        # then do the hits in reverse and see which components connect back
        # by keeping track of size before and after unioning with its 4 neighbours if they exist
        # the size difference is number of blocks that will drop when that erasure is applied
        gridCopy = [r[:] for r in grid]
        for (i,j) in hits:
            gridCopy[i][j] -= 1

        for i in range(m):
            for j in range(n):
                # do not apply for empty nodes
                if gridCopy[i][j] <= 0: continue

                ind = index(i,j)
                # if node in first row, connect to roof
                # this is to make it easy to code
                # so that only roof needs to be tracked, else all top row 
                # elements need to be tracked for size change
                if i == 0:
                    union(ind, roof)

                # only unioning with the left and top to avoid duplicate work
                # only left and top elements will be unioned before since we are going row wise down
                for r,c in ((0,-1), (-1,0)):
                    di,dj = i+r, j+c
                    if 0 <= di < m and 0 <= dj < n and gridCopy[di][dj] == 1:
                        union(index(di,dj), ind)

        res = []
        dir = ((1,0), (-1,0), (0,-1), (0,1))
        for (i,j) in reversed(hits):

            # size of all connected nodes before
            roofSize = size[roof]
            # reverse erasure
            gridCopy[i][j] += 1

            if gridCopy[i][j] != 1:
                # if empty node, no bricks drop
                res.append(0)
            else:
                # check all 4 neighbours and union them if bricks
                ind = index(i,j)

                if i == 0:
                    # union with roof in case it was never unioned before
                    union(ind, roof) 

                for (r,c) in dir:
                    di, dj = i+r, j+c
                    if 0 <= di < m and 0 <= dj < n and gridCopy[di][dj] > 0:
                        union(index(di,dj), ind)

                # add size difference to result
                newRoofSize = size[roof]
                res.append(max(0, newRoofSize - roofSize - 1))

        # reverse result and return for correct order
        return res[::-1]
```
