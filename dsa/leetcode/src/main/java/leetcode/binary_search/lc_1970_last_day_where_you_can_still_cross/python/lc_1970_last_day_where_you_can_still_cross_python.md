[← Back to Binary Search](../../README.md)

# 🧩 #1970 — Last Day Where You Can Still Cross (Python)

## 📖 Problem Statement

There is a **1-based** binary matrix where `0` represents land and `1` represents water. You are given integers `row` and `col` representing the number of rows and columns in the matrix, respectively.

Initially on day `0`, the **entire** matrix is **land**. However, each day a new cell becomes flooded with **water**. You are given a **1-based** 2D array `cells`, where `cells[i] = [r_i, c_i]` represents that on the `i^th` day, the cell on the `r_i^th` row and `c_i^th` column (**1-based** coordinates) will be covered with **water** (i.e., changed to `1`).

You want to find the **last** day that it is possible to walk from the **top** to the **bottom** by only walking on land cells. You can start from **any** cell in the top row and end at **any** cell in the bottom row. You can only travel in the**four** cardinal directions (left, right, up, and down).

Return _the**last** day where it is possible to walk from the **top** to the **bottom** by only walking on land cells_.

**Example 1:**

![](../java/images/lc_1970_last_day_where_you_can_still_cross_img1.png)
    
    
    **Input:** row = 2, col = 2, cells = [[1,1],[2,1],[1,2],[2,2]]
    **Output:** 2
    **Explanation:** The above image depicts how the matrix changes each day starting from day 0.
    The last day where it is possible to cross from top to bottom is on day 2.
    

**Example 2:**

![](../java/images/lc_1970_last_day_where_you_can_still_cross_img2.png)
    
    
    **Input:** row = 2, col = 2, cells = [[1,1],[1,2],[2,1],[2,2]]
    **Output:** 1
    **Explanation:** The above image depicts how the matrix changes each day starting from day 0.
    The last day where it is possible to cross from top to bottom is on day 1.
    

**Example 3:**

![](../java/images/lc_1970_last_day_where_you_can_still_cross_img3.png)
    
    
    **Input:** row = 3, col = 3, cells = [[1,2],[2,1],[3,3],[2,2],[1,1],[1,3],[2,3],[3,2],[3,1]]
    **Output:** 3
    **Explanation:** The above image depicts how the matrix changes each day starting from day 0.
    The last day where it is possible to cross from top to bottom is on day 3.
    

**Constraints:**

  * `2 <= row, col <= 2 * 10^4`
  * `4 <= row * col <= 2 * 10^4`
  * `cells.length == row * col`
  * `1 <= r_i <= row`
  * `1 <= c_i <= col`
  * All the values of `cells` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1970_LastDayWhereYouCanStillCross_Approach1_test.py`](../../../../../../test/python/binary_search/lc_1970_last_day_where_you_can_still_cross/Solution1970_LastDayWhereYouCanStillCross_Approach1_test.py) · [`Solution1970_LastDayWhereYouCanStillCross_Approach2_test.py`](../../../../../../test/python/binary_search/lc_1970_last_day_where_you_can_still_cross/Solution1970_LastDayWhereYouCanStillCross_Approach2_test.py) · [`Solution1970_LastDayWhereYouCanStillCross_Approach3_test.py`](../../../../../../test/python/binary_search/lc_1970_last_day_where_you_can_still_cross/Solution1970_LastDayWhereYouCanStillCross_Approach3_test.py)

### 🐍 Python 1: Binary Search + BFS  | Goodbye 2025 👋 — [`Solution1970_LastDayWhereYouCanStillCross_Approach1.py`](./Solution1970_LastDayWhereYouCanStillCross_Approach1.py)

#### 📝 Explanation

**Intuition**

Let's break down the problem step by step:

- **What we need**: Find the LAST day we can walk from top row to bottom row
- **Key observation 1**: If we can cross on day X, we can definitely cross on all days < X (monotonic property)
- **Key observation 2**: If we cannot cross on day X, we cannot cross on any day > X
- **This screams**: Binary Search on the answer!
- **Why not simulate day by day?** Would be too slow!
- **Better approach**: Binary search the day + verify with BFS
- **The trick**: Don't ask "what happens each day?" Ask "can we cross on day X?"

**Visual intuition:**

**Approach**

Breaking down the solution into clear steps:

**Step 1: Binary Search Setup**
- Search space: days from 1 to total_cells
- Goal: Find the maximum day where crossing is still possible
- Use standard binary search template with "maximize valid answer" pattern

**Step 2: For Each Candidate Day (mid)**
- Build the grid state after `mid` days
- Mark cells[0] to cells[mid-1] as water (1)
- Rest are land (0)

**Step 3: BFS Path Finding**
- Start: All land cells (value 0) in the TOP row
- Goal: Reach ANY cell in the BOTTOM row
- Explore: 4 directions (up, down, left, right)
- Track: Visited array to avoid revisiting cells

**Step 4: Binary Search Logic**
- If `canCross(mid)` returns TRUE → try later days → `left = mid + 1`, save `answer = mid`
- If `canCross(mid)` returns FALSE → try earlier days → `right = mid - 1`
- Continue until `left > right`

**Step 5: Return Answer**
- The last valid day we found is our answer

**Complexity**

- Time complexity: $$O(row \times col \times \log(row \times col))$$

- Space complexity: $$O(row \times col)$$

**Algorithms Used**

**Primary Technique:** Binary Search + BFS (Breadth-First Search)

**Breakdown:**
- **Binary Search**: To find the optimal day (the answer)
- **BFS**: To check if a path exists from top row to bottom row for a given day

**Alternative Approaches & Optimizations**

**Other algorithms that can solve this problem:**
1. Binary Search + DFS (Depth-First Search) - Use DFS instead of BFS for path checking
2. Union-Find (Disjoint Set Union) - Process cells in reverse order
3. Bidirectional BFS - Search from both top and bottom simultaneously
4. A* Search Algorithm - If actual path is needed
5. Dynamic Programming with memoization

_Explanation source: [original post](https://leetcode.com/problems/last-day-where-you-can-still-cross/solutions/7452102/)_

```python
class Solution1970_LastDayWhereYouCanStillCross_Approach1:
    def latestDayToCross(self, row: int, col: int, cells: List[List[int]]) -> int:
        def canCross(day):
            grid = [[0] * col for _ in range(row)]

            for i in range(day):
                r, c = cells[i][0] - 1, cells[i][1] - 1
                grid[r][c] = 1

            queue = deque()
            visited = [[False] * col for _ in range(row)]

            for c in range(col):
                if grid[0][c] == 0:
                    queue.append((0, c))
                    visited[0][c] = True

            directions = [(1,0), (-1,0), (0,1), (0,-1)]

            while queue:
                r, c = queue.popleft()

                if r == row - 1:
                    return True

                for dr, dc in directions:
                    nr, nc = r + dr, c + dc

                    if 0 <= nr < row and 0 <= nc < col and \
                       not visited[nr][nc] and grid[nr][nc] == 0:
                        visited[nr][nc] = True
                        queue.append((nr, nc))

            return False

        left, right = 1, len(cells)
        answer = 0

        while left <= right:
            mid = (left + right) // 2

            if canCross(mid):
                answer = mid
                left = mid + 1
            else:
                right = mid - 1

        return answer
```

### 🐍 Python 2: UnionFind vs BFS using minheap waterway|beats 100% — [`Solution1970_LastDayWhereYouCanStillCross_Approach2.py`](./Solution1970_LastDayWhereYouCanStillCross_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
1. Dijkstra like algorithm done very long ago [Ref](https://leetcode.com/problems/last-day-where-you-can-still-cross/solutions/3698696/c-using-bfs-water-waypriority-queue-own-viypg/). Replace the hashmap for`visited` by using a `bitset` for the old code.
2. Added a Union-Find approach based on the waterway idea, in response to @Sergei’s comment.

[The short animation visualizes Dijkstra like (BFS / min-heap) behavior using a waterway concept which is made by C++ with openCV]

The idea is to find a connected waterway from column 1 to column col. A waterway has 8 directions to cut off the landway. BFS using priority queue is the 1st approach.

To optimize performance and prevent TLE issues with large input data, the code uses unordered_set data structures with a custom hash function.**The revised version uses bitset by considering the constrainst.**

**Approach**

<!-- Describe your approach to solving the problem. -->
It uses a priority queue to process cells in increasing order of their indexes. Starting from cells in the first column, it explores adjacent cells in a breadth-first manner until reaching the last column or exhausting all paths.

It keeps track of the maximum index encountered, which represents the latest day. The code utilizes data structures like vectors, maps, sets, and custom hashing to store cell information and track visited cells efficiently. If it cannot find a path to the last column, it returns -1.

The algorithm explores adjacent cells in eight directions to create a waterway. The eight directions include moving diagonally, horizontally, and vertically.

This allows for a more flexible traversal compared to a land-based path, which typically involves only four directions (up, down, left, and right). By considering all eight directions, the algorithm can efficiently navigate through the water cells in the grid and determine the latest day on which it is possible to cross from one side to the other.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O((col * row) * \log (col * row))$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(col * row) $
**Old Code|44ms Beats 83.51%**

**Code done at end of 2025|8ms Beats 99.21%**

---
**Union Find is good|0ms [see submission](https://leetcode.com/problems/last-day-where-you-can-still-cross/submissions/1869871240/)**

[[1971. Find if Path Exists in Graph](https://leetcode.com/problems/find-if-path-exists-in-graph/solutions/5052126/union-find-is-good-vs-dfs-vs-bfs-193ms-beats-99-93/). Please turn on English subtitles if necessary]

1. Use the usual Union Find class with members `root`, `rank`, `Find`, `Union`, `connected`! The very crucial fact is that **every vertex in a connected component shares a common root, i.e. x is connected to y** $\iff$ Find(x)==Find(y) $\iff$ root[x]==root[y]
2. Add 2 cells East=n-2 & West=n-1
3. Let isWater be a bitset to record the cell becoming water cell.
4. Trasverse the whole cells as follows

5. For more on UnionFind, it is suggested to confer Leetcode's [Optimized “disjoint set” with Path Compression and Union by Rank](https://leetcode.com/explore/learn/card/graph/618/disjoint-set/3843/)
6. Add a C version.
7. Add a Python code
**Code using UnionFind & Waterway|C++ 0ms|C 6ms beats 100%|Python 176ms beats 95.03%**

_Explanation source: [original post](https://leetcode.com/problems/last-day-where-you-can-still-cross/solutions/7452062/)_

```python
class Solution1970_LastDayWhereYouCanStillCross_Approach2:
    def latestDayToCross(self, row: int, col: int, cells: List[List[int]]) -> int:
        n=len(cells)+2
        root=[i for i in range(n)]
        rank=[1]*n
        isWater=[False]*n

        def Find(x):
            if x!=root[x]:
                root[x]=Find(root[x])
            return root[x]
        def Union(x, y):
            x, y=Find(x), Find(y)
            if x==y: return
            if rank[x]>rank[y]: x, y=y, x
            root[x]=y
            if rank[x]==rank[y]: rank[y]+=1
        def connected(x, y):
            return Find(x)==Find(y)
        def key(i, j):
            return (i-1)*col+j-1
        East, West=n-2, n-1
        for t, (i, j) in enumerate(cells):
            idx0=key(i,j)
            isWater[idx0]=True
            if j==1: Union(West, idx0)
            if j==col: Union(East, idx0)
            adj=((i+1, j-1), (i+1, j), (i+1, j+1), 
                (i, j+1), (i-1, j+1), (i-1, j), (i-1, j-1), (i, j-1))
            for a, b in adj:
                if a<=0 or a>row or b<=0 or b>col: continue
                idx1=key(a, b)
                if not isWater[idx1]: continue
                Union(idx0, idx1)
                if connected(East, West): return t
        return 0
```

### 🐍 Python 3: ⚡ BEATS 96% ⚡DSU - UNION FIND ✅ EXPLAINED ✅ — [`Solution1970_LastDayWhereYouCanStillCross_Approach3.py`](./Solution1970_LastDayWhereYouCanStillCross_Approach3.py)

#### 📝 Explanation

Originally solved in **Java**. Used AI tools to generate other codes.
**What happens in a nutshell? *Simple Explanation**

1. Start with all cells as water.
1. Process days in reverse order (last day → first day).
1. Each day, turn one water cell into land.
1. Treat each land cell as a node.
1. Connect (union) this cell with any adjacent land cells (up/down/left/right).
1. If the cell is in the top row, connect it to a virtual top node.
1. If the cell is in the bottom row, connect it to a virtual bottom node.
1. After unions, check if top and bottom are connected.
1. The first day this happens is the latest day you can cross.

_Explanation source: [original post](https://leetcode.com/problems/last-day-where-you-can-still-cross/solutions/7452238/)_

```python
class Solution1970_LastDayWhereYouCanStillCross_Approach3(object):
    def latestDayToCross(self, row, col, cells):
        n = row * col
        top, bottom = n, n + 1
        parent = list(range(n + 2))
        rank = [0] * (n + 2)
        land = [False] * n

        def find(x):
            if parent[x] != x:
                parent[x] = find(parent[x])
            return parent[x]

        def unite(a, b):
            a, b = find(a), find(b)
            if a == b: return
            if rank[a] < rank[b]: parent[a] = b
            elif rank[a] > rank[b]: parent[b] = a
            else: parent[b] = a; rank[a] += 1

        for d in range(len(cells) - 1, -1, -1):
            r, c = cells[d][0] - 1, cells[d][1] - 1
            id = r * col + c
            land[id] = True

            for dr, dc in ((1,0),(-1,0),(0,1),(0,-1)):
                nr, nc = r + dr, c + dc
                if 0 <= nr < row and 0 <= nc < col:
                    nid = nr * col + nc
                    if land[nid]:
                        unite(id, nid)

            if r == 0: unite(id, top)
            if r == row - 1: unite(id, bottom)

            if find(top) == find(bottom):
                return d
        return 0
```
