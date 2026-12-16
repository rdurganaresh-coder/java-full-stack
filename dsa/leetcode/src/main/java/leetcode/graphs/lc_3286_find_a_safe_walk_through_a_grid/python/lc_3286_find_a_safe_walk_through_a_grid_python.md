[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #3286 — Find a Safe Walk Through a Grid (Python)

## 📖 Problem Statement

You are given an `m x n` binary matrix `grid` and an integer `health`.

You start on the upper-left corner `(0, 0)` and would like to get to the lower-right corner `(m - 1, n - 1)`.

You can move up, down, left, or right from one cell to another adjacent cell as long as your health _remains_ **positive**.

Cells `(i, j)` with `grid[i][j] = 1` are considered **unsafe** and reduce your health by 1.

Return `true` if you can reach the final cell with a health value of 1 or more, and `false` otherwise.

**Example 1:**

**Input:** grid = [[0,1,0,0,0],[0,1,0,1,0],[0,0,0,1,0]], health = 1

**Output:** true

**Explanation:**

The final cell can be reached safely by walking along the gray cells below.

![](../java/images/lc_3286_find_a_safe_walk_through_a_grid_img1.png)

**Example 2:**

**Input:** grid = [[0,1,1,0,0,0],[1,0,1,0,0,0],[0,1,1,1,0,1],[0,0,1,0,1,0]], health = 3

**Output:** false

**Explanation:**

A minimum of 4 health points is needed to reach the final cell safely.

![](../java/images/lc_3286_find_a_safe_walk_through_a_grid_img2.png)

**Example 3:**

**Input:** grid = [[1,1,1],[1,0,1],[1,1,1]], health = 5

**Output:** true

**Explanation:**

The final cell can be reached safely by walking along the gray cells below.

![](../java/images/lc_3286_find_a_safe_walk_through_a_grid_img3.png)

Any path that does not go through the cell `(1, 1)` is unsafe since your health will drop to 0 when reaching the final cell.

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 50`
  * `2 <= m * n`
  * `1 <= health <= m + n`
  * `grid[i][j]` is either 0 or 1.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3286_FindASafeWalkThroughAGrid_Approach1_test.py`](../../../../../../test/python/graphs/lc_3286_find_a_safe_walk_through_a_grid/Solution3286_FindASafeWalkThroughAGrid_Approach1_test.py) · [`Solution3286_FindASafeWalkThroughAGrid_Approach2_test.py`](../../../../../../test/python/graphs/lc_3286_find_a_safe_walk_through_a_grid/Solution3286_FindASafeWalkThroughAGrid_Approach2_test.py) · [`Solution3286_FindASafeWalkThroughAGrid_Approach3_test.py`](../../../../../../test/python/graphs/lc_3286_find_a_safe_walk_through_a_grid/Solution3286_FindASafeWalkThroughAGrid_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3286_FindASafeWalkThroughAGrid_Approach1.py`](./Solution3286_FindASafeWalkThroughAGrid_Approach1.py)

```python
class Solution3286_FindASafeWalkThroughAGrid_Approach1:
    def findSafeWalk(self, grid: List[List[int]], health: int) -> bool:
        m, n = len(grid), len(grid[0])
        dis = [[-1] * n for _ in range(m)]
        dirs = [(0, 1), (1, 0), (-1, 0), (0, -1)]

        pq = [(grid[0][0], 0, 0)]  # (cost, x, y)
        while pq:
            val, cx, cy = heapq.heappop(pq)
            if dis[cx][cy] >= 0:
                continue
            dis[cx][cy] = val
            for dx, dy in dirs:
                nx, ny = cx + dx, cy + dy
                if 0 <= nx < m and 0 <= ny < n and dis[nx][ny] == -1:
                    heapq.heappush(pq, (val + grid[nx][ny], nx, ny))
        return dis[m - 1][n - 1] < health
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3286_FindASafeWalkThroughAGrid_Approach2.py`](./Solution3286_FindASafeWalkThroughAGrid_Approach2.py)

```python
class Solution3286_FindASafeWalkThroughAGrid_Approach2:
    def findSafeWalk(self, grid: List[List[int]], health: int) -> bool:
        m, n = len(grid), len(grid[0])
        dirs = [(0, 1), (0, -1), (1, 0), (-1, 0)]
        dis = [[float("inf")] * n for _ in range(m)]

        q = deque()
        q.appendleft((0, 0))
        dis[0][0] = grid[0][0]

        while q:
            cx, cy = q.popleft()
            # the first time it leaves the queue, the shortest distance is guaranteed
            if cx == m - 1 and cy == n - 1:
                return True

            for dx, dy in dirs:
                nx, ny = cx + dx, cy + dy
                if nx < 0 or ny < 0 or nx >= m or ny >= n:
                    continue

                cost = dis[cx][cy] + grid[nx][ny]
                # pruning: the new distance does not meet health requirements
                if cost >= health:
                    continue

                if cost < dis[nx][ny]:
                    dis[nx][ny] = cost
                    if grid[nx][ny] == 0:
                        q.appendleft((nx, ny))
                    else:
                        q.append((nx, ny))

        return False
```

### 🐍 Python 3: BFS over deque|C++ 0ms Py3 — [`Solution3286_FindASafeWalkThroughAGrid_Approach3.py`](./Solution3286_FindASafeWalkThroughAGrid_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
[This video explains the question as a case of shortest path. It has the English subtitles & English sound track. Please turn on if necessary]
**📺 Video Explanation**

Again a graphical question. Since there are 2 kinds of weights, i.e. 0 & 1, just use BFS over deque.

It's good to know: To solve the shortest path problem
- all weights are same, just use BFS over queue
- 2 kinds of weights>=0, like in this question, use BFS over deque
- different positive weights, BFS over priority queue (Dijkstra-like)

The implementation of deque is using C-array `q` with 2 variables `front & back`. The C++ code has the elapsed time 0ms.

 Python's implementation uses `deque` from `collections`
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Set some global variables

2. define the function `inline int idx(int i, int j, int c){ return i*c+j; }`
3. define the function `bool outSide(int i, int j, int r, int c){
        return i<0||i>=r||j<0||j>=c;
    }`
4. let `r=|grid|`, `c=|grid[0]|`
5. reset `maxH` by filling with -1
6. Reset the deque `q` by setting `front=back=N/2`
7. push back 0=`idx(0, 0, c)`  to `q` by `q[back++]=0`
8. Set `maxH[0]=health-grid[0][0]`
9. Proceed BFS process as follows:

10. Add the Python code
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(rc)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(rc)$
**Code|0ms**

**Python code**

_Explanation source: [original post](https://leetcode.com/problems/find-a-safe-walk-through-a-grid/solutions/8370580/)_

```python
class Solution3286_FindASafeWalkThroughAGrid_Approach3:
    def findSafeWalk(self, grid: List[List[int]], health: int) -> bool:
        d=(0, 1, 0, -1, 0)
        r, c=len(grid), len(grid[0])
        N=r*c
        def idx(i, j):
            return i*c+j
        maxH=[-1]*N
        q=deque()
        q.append(0)
        maxH[0]=health-grid[0][0]
        while q:
            ij=q.popleft()
            curH=maxH[ij]
            if ij==N-1:
                return curH>0
            i, j=divmod(ij, c)
            for a in range(4):
                s, t=i+d[a], j+d[a+1]
                st=idx(s, t)
                if s<0 or s>=r or t<0 or t>=c:
                    continue
                H2=curH-grid[s][t]
                if H2>maxH[st]:
                    maxH[st]=H2
                    if grid[s][t]==0:
                        q.appendleft(st)
                    else:
                        q.append(st)
        return False
```
