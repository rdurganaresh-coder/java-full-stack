[← Back to Matrices & Grids](../../README.md)

# 🧩 #3311 — Construct 2D Grid Matching Graph Layout (Python)

## 📖 Problem Statement

You are given a 2D integer array `edges` representing an **undirected** graph having `n` nodes, where `edges[i] = [u_i, v_i]` denotes an edge between nodes `u_i` and `v_i`.

Construct a 2D grid that satisfies these conditions:

  * The grid contains **all nodes** from `0` to `n - 1` in its cells, with each node appearing exactly **once**.
  * Two nodes should be in adjacent grid cells (**horizontally** or **vertically**) **if and only if** there is an edge between them in `edges`.



It is guaranteed that `edges` can form a 2D grid that satisfies the conditions.

Return a 2D integer array satisfying the conditions above. If there are multiple solutions, return _any_ of them.

**Example 1:**

**Input:** n = 4, edges = [[0,1],[0,2],[1,3],[2,3]]

**Output:** [[3,1],[2,0]]

**Explanation:**

![](../java/images/lc_3311_construct_2d_grid_matching_graph_layout_img1.png)

**Example 2:**

**Input:** n = 5, edges = [[0,1],[1,3],[2,3],[2,4]]

**Output:** [[4,2,3,1,0]]

**Explanation:**

![](../java/images/lc_3311_construct_2d_grid_matching_graph_layout_img2.png)

**Example 3:**

**Input:** n = 9, edges = [[0,1],[0,4],[0,5],[1,7],[2,3],[2,4],[2,5],[3,6],[4,6],[4,7],[6,8],[7,8]]

**Output:** [[8,6,3],[7,4,2],[1,0,5]]

**Explanation:**

![](../java/images/lc_3311_construct_2d_grid_matching_graph_layout_img3.png)

**Constraints:**

  * `2 <= n <= 5 * 10^4`
  * `1 <= edges.length <= 10^5`
  * `edges[i] = [u_i, v_i]`
  * `0 <= u_i < v_i < n`
  * All the edges are distinct.
  * The input is generated such that `edges` can form a 2D grid that satisfies the conditions.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3311_Construct2dGridMatchingGraphLayout_Approach1_test.py`](../../../../../../test/python/matrix/lc_3311_construct_2d_grid_matching_graph_layout/Solution3311_Construct2dGridMatchingGraphLayout_Approach1_test.py) · [`Solution3311_Construct2dGridMatchingGraphLayout_Approach2_test.py`](../../../../../../test/python/matrix/lc_3311_construct_2d_grid_matching_graph_layout/Solution3311_Construct2dGridMatchingGraphLayout_Approach2_test.py)

### 🐍 Python 1: Find the dimensions - BFS - solve a linear system of 2 equations — [`Solution3311_Construct2dGridMatchingGraphLayout_Approach1.py`](./Solution3311_Construct2dGridMatchingGraphLayout_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
In the following "distance" will mean "shortest distance".
The "coordinates" (i, j) refer to row i and column j in the grid, 0 indexed.

The statement of the problem can be rephrased as such : "for any nodes u,v < n , the distance between u and v in the grid must be equal to the distance between u and v in the graph" . Using that, Let " u " be a node, then if the following are known:

- Dimensions of the grid
- Coordinates of node u in the grid (let's say (i0,j0) )
- Distances from u to any node in the graph (let's call D[k] the distance from u to k in the graph)

For any node v, let's call (i, j) its coordinates in the grid,
then you can write the following equation:
- D[v] (distance from u in the graph) = abs(i - i0) + abs(j - j0) (distance from u in the grid)

Notice that we have two unknowns : i and j . So intuitively, if we can write two equations like that, and ensure they are both linear (so we would want node u to be a corner for the absolute value to disappear) we could get the coordinates of any node and solve the problem.

**Approach**

<!-- Describe your approach to solving the problem. -->
Let's call h the height and w the width of the grid
Without loss of generality (because one could rotate the grid and the solution would still be correct) let's suppose that
- h <= w

Let's get the degree of every node in the graph
- let's call it degree[u] for any node u

Let's treat the following case apart
- when there exists at least one node u such that degree[u] = 1

in that case, the dimensions of the grid are h=1 and w=n .
We don't have two unknowns but just one: for any node v, its coordinates will be (0, j) and we just need to find j.
So we just need to find one corner, let's take any node with degree 1 to be that corner. Then we can consider without loss of generality that it will be the left corner, so its coordinates will be (0, 0)
- run a bfs from that node to get the distances in the graph to that node
- for any node v solve the equation described above and place v inside the grid at its coordinates

Now for the general case, we are looking for:
- the height h and width w of the grid
- two corners

The corners are the nodes with degree 2.
First, we can arbitrarily choose a node with degree 2 to be, without loss of generality, the top-left corner, let's call that node "topleft".

Because the distances in the grid must equal the distances in the graph, the corner which is the closest to "topleft" in the grid (ie. the bottom-left corner) is also the corner which is the closest to topleft in the graph, and the distance to it is h-1.

so the bottom-left is the node with degree 2 which is the closest to topleft. We can find it with a bfs, along with h, let's call the bottom-left corner "bottomleft".

Now that we have topleft, bottomleft and h, we only need w, we can use the fact that the total number of nodes is equal to the number of cells in the grid to find it.
- h*w = n so w = n / h

Once we have:
- h, w, topleft, and bottomleft

we can run a bfs from topleft to get the distances from topleft to any node (let's call d1[v] the distance from topleft to v) and do the same for bottomleft (let's call d2[v] the distance from bottomleft to v), and for any node v, let's call (i, j) the coordinates of v in the grid, then we can write our two equations:
- d1[v] = abs(i-0) + abs(j-0) (topleft has coordinates (0, 0))
- d2[v] = abs(i-(h-1)) + abs(j-0) (bottomleft has coordinates (h-1, 0))

notice that the absolute value can disappear:
- d1[v] = i + j (topleft has coordinates (0, 0))
- d2[v] = h - 1 - i + j (bottomleft has coordinates (h-1, 0))

It's a linear system of 2 equations, we need to solve it to find i and j

adding the two lines gives
- d1[v] + d2[v] = 2*j + h - 1

and finally
- j = (d1[v] + d2[v] - h + 1) / 2
- i = d1[v] - j

so we place node v in the grid at those coordinates.
**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/construct-2d-grid-matching-graph-layout/solutions/6663617/)_

```python
class Solution3311_Construct2dGridMatchingGraphLayout_Approach1:
    def constructGridLayout(self, n: int, edges: List[List[int]]) -> List[List[int]]:
        def bfs(start):
            q=[start]
            d=[-1]*n
            d[start]=0
            for x in q:
                for vx in g[x]:
                    if d[vx] == -1:
                        q.append(vx)
                        d[vx] = d[x] + 1
            return d

        g=[[]for _ in range(n)]
        for e,a in edges:
            g[e].append(a)
            g[a].append(e)
        for e in range(n):
            if len(g[e])==1:
                M=[[0]*n]
                d=bfs(e)
                for i in range(n):
                    M[0][d[i]]=i
                return M

        for topleft in range(n):
            if len(g[topleft])==2:

                q=[topleft]
                d=[-1]*n
                d[topleft]=0

                for x in q:
                    if len(g[x])==2 and x != topleft:
                        h=d[x]+1
                        bottomleft=x
                        w=n//h
                        break
                    for v in g[x]:
                        if d[v] == -1:
                            d[v] = d[x] + 1
                            q.append(v)
                break

        o=[[0]*w for _ in range(h)]
        o[0][0]=topleft
        o[-1][0]=bottomleft
        d1=bfs(topleft)
        d2=bfs(bottomleft)
        for e in range(n):
            #d1[e]=i+j , d2[e]=j-i+h-1

            j=(d1[e]+d2[e]-h+1) >> 1
            i=d1[e] - j

            o[i][j]=e
        return o
```

### 🐍 Python 2: Rebuild the Hidden Grid || Python || Simplest || Dijkstra || Easiest Explanation. 🚀🧠 — [`Solution3311_Construct2dGridMatchingGraphLayout_Approach2.py`](./Solution3311_Construct2dGridMatchingGraphLayout_Approach2.py)

#### 📝 Explanation

**Intuition**

The graph you're given is structured like a 2D grid or a chain. If you can find one row (a path of connected nodes), you can build the rest of the grid by placing neighboring unvisited nodes just below each cell. Think of it like unfolding a grid row by row — once you fix the top row, the rest of the grid can be completed using the connections from each node downward.

So just Fix the top row.

**Approach**

1. Build the Graph:
Represent the connections (edges) using an adjacency list to know which nodes are connected.

2. Identify the Top Row Path:
Use Dijkstra’s algorithm to find a straight-line path (either a chain or one row of a grid), starting from a node with degree 1 (for chains) or 2 (for grids).

3. Form the Grid:
Place the top row using the path found. Then, for each cell below, fill it using any unvisited neighbor of the cell above it.

4. Ensure All Nodes Are Used:
Track already placed nodes (seen set) to avoid placing the same node twice and fill the entire n-sized grid.

**Complexity**

- Time complexity:
$$O(nlogn + m)$$

If any doubts please let me know in the comments.
Happy Coding

_Explanation source: [original post](https://leetcode.com/problems/construct-2d-grid-matching-graph-layout/solutions/7021710/)_

```python
import heapq
import math
from collections import defaultdict as dd, Counter

class Solution3311_Construct2dGridMatchingGraphLayout_Approach2:
    def dijkstra(self, gr, st, n, t):
        h = [[0, st]]
        dis = [math.inf] * n
        dis[st] = 0

        # Dijkstra to find shortest paths
        while h:
            d, node = heapq.heappop(h)
            for nei in gr[node]:
                if dis[nei] > d + 1:
                    dis[nei] = d + 1
                    heapq.heappush(h, [dis[nei], nei])

        # Find nearest node (not start) with degree t
        end = None
        mini = math.inf
        for i in range(n):
            if dis[i] < mini and len(gr[i]) == t and i != st:
                end = i
                mini = dis[i]

        # Reconstruct shortest path from end to start
        res = []
        cur = end
        c_d = dis[end]
        while cur != st:
            res.append(cur)
            for nei in gr[cur]:
                if dis[nei] == c_d - 1:
                    cur = nei
                    c_d -= 1
        res.append(st)
        return res[::-1]

    def constructGridLayout(self, n: int, edges: List[List[int]]) -> List[List[int]]:
        gr = dd(set)
        for u, v in edges:
            gr[u].add(v)
            gr[v].add(u)

        dec = Counter(len(gr[node]) for node in gr)

        # Prefer degree 1 node as start if exists, else degree 2
        st = None
        for node in gr:
            if len(gr[node]) == 2:
                st = node
            elif len(gr[node]) == 1:
                st = node
                break

        # Get top row path
        res = self.dijkstra(gr, st, n, len(gr[st]))

        seen = set(res)
        cc = len(res)                  # Columns
        rr = n // cc                   # Rows
        mat = [[-1] * cc for _ in range(rr)]
        for j in range(cc):
            mat[0][j] = res[j]         # Fill top row

        # Fill remaining rows using neighbors
        for i in range(rr - 1):
            for j in range(cc):
                for nei in gr[mat[i][j]]:
                    if nei not in seen:
                        mat[i + 1][j] = nei
                        seen.add(nei)
                        break
        return mat
```
