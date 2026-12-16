[← Back to Heaps & Priority Queues](../../README.md)

# 🧩 #778 — Swim in Rising Water (Python)

## 📖 Problem Statement

You are given an `n x n` integer matrix `grid` where each value `grid[i][j]` represents the elevation at that point `(i, j)`.

It starts raining, and water gradually rises over time. At time `t`, the water level is `t`, meaning **any** cell with elevation less than equal to `t` is submerged or reachable.

You can swim from a square to another 4-directionally adjacent square if and only if the elevation of both squares individually are at most `t`. You can swim infinite distances in zero time. Of course, you must stay within the boundaries of the grid during your swim.

Return _the minimum time until you can reach the bottom right square_`(n - 1, n - 1)`_if you start at the top left square_`(0, 0)`.

**Example 1:**

![](../java/images/lc_0778_swim_in_rising_water_img1.jpg)
    
    
    **Input:** grid = [[0,2],[1,3]]
    **Output:** 3
    Explanation:
    At time 0, you are in grid location (0, 0).
    You cannot go anywhere else because 4-directionally adjacent neighbors have a higher elevation than t = 0.
    You cannot reach point (1, 1) until time 3.
    When the depth of water is 3, we can swim anywhere inside the grid.
    

**Example 2:**

![](../java/images/lc_0778_swim_in_rising_water_img2.jpg)
    
    
    **Input:** grid = [[0,1,2,3,4],[24,23,22,21,5],[12,13,14,15,16],[11,17,18,19,20],[10,9,8,7,6]]
    **Output:** 16
    **Explanation:** The final route is shown.
    We need to wait until time 16 so that (0, 0) and (4, 4) are connected.
    

**Constraints:**

  * `n == grid.length`
  * `n == grid[i].length`
  * `1 <= n <= 50`
  * `0 <= grid[i][j] < n^2`
  * Each value `grid[i][j]` is **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0778_SwimInRisingWater_Approach1_test.py`](../../../../../../test/python/heaps/lc_0778_swim_in_rising_water/Solution0778_SwimInRisingWater_Approach1_test.py) · [`Solution0778_SwimInRisingWater_Approach2_test.py`](../../../../../../test/python/heaps/lc_0778_swim_in_rising_water/Solution0778_SwimInRisingWater_Approach2_test.py) · [`Solution0778_SwimInRisingWater_Approach3_test.py`](../../../../../../test/python/heaps/lc_0778_swim_in_rising_water/Solution0778_SwimInRisingWater_Approach3_test.py)

### 🐍 Python 1: DFS+ Binary Search || Easy Explantion || Beats 100% || JAVA,C++,PYTHON — [`Solution0778_SwimInRisingWater_Approach1.py`](./Solution0778_SwimInRisingWater_Approach1.py)

#### 📝 Explanation

**🌊 Swim in Rising Water — DFS + Binary Search Approach**

**🧠 Intuition**

You are given a grid where each cell represents the **elevation** at that point.
At time `t`, water has risen to level `t`.
You can only swim to a cell if its height ≤ `t`.
You need to reach from `(0, 0)` to `(n-1, n-1)` in the **minimum time** possible.

**Key Idea**

We can **binary search** the minimum `t` (time) such that you can reach the end:
- For a given `t`, check if there exists a path from start to end **where all cells ≤ t**.
- If reachable → try smaller `t`.
- Else → increase `t`.

To check reachability, use **DFS** or **BFS**.

---

**⚙️ Approach**

1. Binary search on `t` in range `[0, n*n - 1]`.
2. For each `mid`, run DFS from `(0,0)` to see if `(n-1,n-1)` is reachable.
3. If reachable, update answer and try smaller `t`.
4. Return the smallest such `t`.

---

**⏱️ Complexity**

- **Time:** `O(n² log n)` → DFS (O(n²)) for each log search.
- **Space:** `O(n²)` → visited matrix + recursion stack.

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/swim-in-rising-water/solutions/7252699/)_

```python
class Solution0778_SwimInRisingWater_Approach1:
    def swimInWater(self, grid: List[List[int]]) -> int:
        n = len(grid)
        dirs = [(0,-1),(0,1),(-1,0),(1,0)]

        def dfs(x, y, t, vis):
            if x == n-1 and y == n-1:
                return True
            vis[x][y] = True
            for dx, dy in dirs:
                nx, ny = x+dx, y+dy
                if 0 <= nx < n and 0 <= ny < n and not vis[nx][ny] and grid[nx][ny] <= t:
                    if dfs(nx, ny, t, vis):
                        return True
            return False

        low, high, ans = 0, n*n - 1, float('inf')
        while low <= high:
            mid = (low + high) // 2
            vis = [[False]*n for _ in range(n)]
            if grid[0][0] <= mid and dfs(0, 0, mid, vis):
                ans = mid
                high = mid - 1
            else:
                low = mid + 1
        return ans
```

### 🐍 Python 2: 🌟 28ms | Beats 58.75% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0778_SwimInRisingWater_Approach2.py`](./Solution0778_SwimInRisingWater_Approach2.py)

#### 📝 Explanation

**🌟 Daily LeetCode Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

1. Use a min-heap (priority queue). Each heap entry stores `(time, r, c)` where `time` = the earliest time I can stand on cell `(r,c)` — equivalently, the maximum elevation seen on the path to `(r,c)`.
2. Start with `(grid[0][0], 0, 0)` because initially I must wait at least `grid[0][0]`.
3. Repeatedly pop the smallest time entry. If I reach `(n-1, n-1)` return that time.
4. For each 4-directional neighbor `(nr,nc)`, new time becomes `max(current_time, grid[nr][nc])`. If neighbor not visited, push `(new_time, nr, nc)` to heap.
5. Use a `visited` grid and mark when a cell is popped (the first time we pop it is the minimum possible time to reach it).
6. The first time we pop destination is the answer.

---

_Explanation source: [original post](https://leetcode.com/problems/swim-in-rising-water/solutions/7252360/)_

```python
import heapq
from typing import List

class Solution0778_SwimInRisingWater_Approach2:
    def swimInWater(self, grid: List[List[int]]) -> int:
        n = len(grid)
        visited = [[False] * n for _ in range(n)]
        heap = [(grid[0][0], 0, 0)]
        heapq.heapify(heap)
        dirs = [(1,0),(-1,0),(0,1),(0,-1)]

        while heap:
            t, r, c = heapq.heappop(heap)
            if visited[r][c]:
                continue
            visited[r][c] = True
            if r == n - 1 and c == n - 1:
                return t
            for dr, dc in dirs:
                nr, nc = r + dr, c + dc
                if 0 <= nr < n and 0 <= nc < n and not visited[nr][nc]:
                    nt = max(t, grid[nr][nc])
                    heapq.heappush(heap, (nt, nr, nc))
        return -1
```

### 🐍 Python 3: ✅ Seven Simple Lines of Code — [`Solution0778_SwimInRisingWater_Approach3.py`](./Solution0778_SwimInRisingWater_Approach3.py)

#### 📝 Explanation

**Code #1 - Binary Search + BFS**

Time complexity: $$O(n^2*log(n))$$. Space complexity: $$O(n^2)$$.

**Code #2 - Heap**

Time complexity: $$O(n^2*log(n))$$. Space complexity: $$O(n^2)$$.

[Ref](https://leetcode.com/problems/swim-in-rising-water/solutions/113770/c-python-priorityqueue/)

_Explanation source: [original post](https://leetcode.com/problems/swim-in-rising-water/solutions/7253506/)_

```python
class Solution0778_SwimInRisingWater_Approach3:
    def swimInWater(self, g: List[List[int]]) -> int:
        def bfs(t):
            seen,q = {(0,0)},[(0,0)]*(g[0][0]<=t)
            while q and (len(g)-1,)*2 not in q:
                seen.update(q:={(ii,jj) for i,j in q for ii,jj in ((i+1,j),(i,j+1),(i-1,j),(i,j-1))
                    if 0<=ii<len(g)>jj>=0 and g[ii][jj]<=t and (ii,jj) not in seen})
            return (len(g)-1,)*2 in q

        return bisect_left(range(max(chain(*g))),1,key=bfs)
```
