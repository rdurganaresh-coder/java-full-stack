[← Back to Matrices & Grids](../../README.md)

# 🧩 #3552 — Grid Teleportation Traversal (Python)

## 📖 Problem Statement

You are given a 2D character grid `matrix` of size `m x n`, represented as an array of strings, where `matrix[i][j]` represents the cell at the intersection of the `i^th` row and `j^th` column. Each cell is one of the following:

  * `'.'` representing an empty cell.
  * `'#'` representing an obstacle.
  * An uppercase letter (`'A'`-`'Z'`) representing a teleportation portal.



You start at the top-left cell `(0, 0)`, and your goal is to reach the bottom-right cell `(m - 1, n - 1)`. You can move from the current cell to any adjacent cell (up, down, left, right) as long as the destination cell is within the grid bounds and is not an obstacle**.**

If you step on a cell containing a portal letter and you haven't used that portal letter before, you may instantly teleport to any other cell in the grid with the same letter. This teleportation does not count as a move, but each portal letter can be used**at most** once during your journey.

Return the **minimum** number of moves required to reach the bottom-right cell. If it is not possible to reach the destination, return `-1`.

**Example 1:**

**Input:** matrix = ["A..",".A.","..."]

**Output:** 2

**Explanation:**

![](../java/images/lc_3552_grid_teleportation_traversal_img1.png)

  * Before the first move, teleport from `(0, 0)` to `(1, 1)`.
  * In the first move, move from `(1, 1)` to `(1, 2)`.
  * In the second move, move from `(1, 2)` to `(2, 2)`.



**Example 2:**

**Input:** matrix = [".#...",".#.#.",".#.#.","...#."]

**Output:** 13

**Explanation:**

![](../java/images/lc_3552_grid_teleportation_traversal_img2.gif)

**Constraints:**

  * `1 <= m == matrix.length <= 10^3`
  * `1 <= n == matrix[i].length <= 10^3`
  * `matrix[i][j]` is either `'#'`, `'.'`, or an uppercase English letter.
  * `matrix[0][0]` is not an obstacle.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3552_GridTeleportationTraversal_Approach1_test.py`](../../../../../../test/python/matrix/lc_3552_grid_teleportation_traversal/Solution3552_GridTeleportationTraversal_Approach1_test.py) · [`Solution3552_GridTeleportationTraversal_Approach2_test.py`](../../../../../../test/python/matrix/lc_3552_grid_teleportation_traversal/Solution3552_GridTeleportationTraversal_Approach2_test.py) · [`Solution3552_GridTeleportationTraversal_Approach3_test.py`](../../../../../../test/python/matrix/lc_3552_grid_teleportation_traversal/Solution3552_GridTeleportationTraversal_Approach3_test.py)

### 🐍 Python 1: Python3 ||  tree bfs   || T/S: 98% / 99% — [`Solution3552_GridTeleportationTraversal_Approach1.py`](./Solution3552_GridTeleportationTraversal_Approach1.py)

#### 📝 Explanation

Here's the intuition:

Common sense tells us that each cell in matrix should be visited no more than once, so the graph we wish to traverse is a tree.

For example, below is the tree for Example 1 in the *Description*:

Note that the node labeled "A" is a so-called "super node."

We reach the goal (2,2) in the second level, so we return 2 as the answer.

[https://leetcode.com/problems/grid-teleportation-traversal/submissions/1642289817/](https://leetcode.com/problems/grid-teleportation-traversal/submissions/1642289817/)

I could be wrong, but I think that time complexity is *O*(*MN*) and space complexity is *O*(*MN*), in which *M*, *N* ~ `m, n`.

_Explanation source: [original post](https://leetcode.com/problems/grid-teleportation-traversal/solutions/6773706/)_

```python
class Solution3552_GridTeleportationTraversal_Approach1:
    def minMoves(self, matrix: List[str]) -> int:

        def updateQueue (r: int, c: int)->None: # Updates the node to next level

            if mat[r][c] =='.':                 # Regular node
                queue.append((r,c))
                mat[r][c] ='#'

            elif mat[r][c] in teleport:         # Super-node
                queue.extend(teleport[mat[r][c]])
                teleport.pop(mat[r][c])


        m, n,  ans = len(matrix), len(matrix[0]), 0
        mat, queue = list(map(list, matrix)), deque()
        teleport = defaultdict(list)
        dir = ((0,1), (0,-1), (1,0), (-1,0))

        for r, c in product(range(m), range(n)):  # Build each super-node
            if mat[r][c].isalpha():
                teleport[mat[r][c]].append((r,c))

        updateQueue(0,0) # Initiate the queue with starting position

        while queue:     # Each iteration creates the next 
                         # level of tree from the current level

            if (m - 1, n - 1) in queue: return ans

            for _ in range(len(queue)):
                r, c = queue.popleft()

                for dr, dc in dir:
                    row, col = r + dr, c + dc
                    if 0 <= row < m and 0 <= col < n:
                        updateQueue(row, col)
            ans +=1

        return -1
```

### 🐍 Python 2: With and Without Priority Queue | Python — [`Solution3552_GridTeleportationTraversal_Approach2.py`](./Solution3552_GridTeleportationTraversal_Approach2.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
We use a priority queue to find the shortest path starting from the top-left. When we reach a cell we haven't visited before, we add all the neighbors of the cell that aren't obstacles, regardless if the cell has a letter on it or not. Then, for cells with letters on it, we add to the priority queue all the locations of the other letters. We only need to do this part once per letter since if we visited a letter again it will always have been the minimum number of moves to reach that letter.

We use a boolean array to keep track of visited cells and a list of size 26 to efficiently store the locations in `matrix` for each letter.

**Complexity**

- Time complexity: $$O((m \cdot n) log(m \cdot n))$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(m \cdot n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Edit**

You can also do this without the priority queue and by using a deque and adding teleports to the front and regular moves to the end.
- Time complexity: $$O(m \cdot n)$$

_Explanation source: [original post](https://leetcode.com/problems/grid-teleportation-traversal/solutions/6754962/)_

```python
class Solution3552_GridTeleportationTraversal_Approach2:
    def minMoves(self, matrix: List[str]) -> int:
        m = len(matrix)
        n = len(matrix[0])
        pq = [(0, 0, 0)]

        directions = [(1,0), (-1,0), (0,1), (0,-1)]
        locations = [[] for _ in range(26)]

        for r in range(m):
            for c in range(n):
                if matrix[r][c] != '.' and matrix[r][c] != '#':
                    locations[ord(matrix[r][c]) - ord('A')].append((r, c))

        mask = 0
        visited = [[False] * n for _ in range(m)]

        while pq:
            moves, r, c = heapq.heappop(pq)
            if visited[r][c]:
                continue
            visited[r][c] = True
            if r == m - 1 and c == n - 1:
                return moves

            for dr, dc in directions:
                nr, nc = r + dr, c + dc
                if 0 <= nr < m and 0 <= nc < n and matrix[nr][nc] != '#' and not visited[nr][nc]:
                    heapq.heappush(pq, (moves + 1, nr, nc))

            bit = 1 << (ord(matrix[r][c]) - ord('A')) if matrix[r][c].isalpha() else 0
            if matrix[r][c].isalpha() and not (mask & bit):
                mask |= bit
                for x, y in locations[ord(matrix[r][c]) - ord('A')]:
                    if matrix[x][y] != '#' and not visited[x][y]:
                        heapq.heappush(pq, (moves, x, y))
        return -1
```

### 🐍 Python 3: ✅BFS + 0-1 Deque 🔥 C++ || Java || Python — [`Solution3552_GridTeleportationTraversal_Approach3.py`](./Solution3552_GridTeleportationTraversal_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem is a grid traversal problem with an extra twist: teleportation via uppercase letters.
Each uppercase letter can act as a teleport portal to all other cells with the same letter, usable only once.
Since teleportation is cost-free (doesn't add a move), we want to prioritize it when it helps us reach the goal faster.

**Approach**

<!-- Describe your approach to solving the problem. -->
- Use a 0-1 BFS (Breadth-First Search with a deque) because:
    - Regular grid movement costs 1.
    - Teleportation costs 0.
- Track distances from the start using a 2D vector `dist`.
- Store teleport portals in a hashmap `mp` keyed by character.
- Maintain a boolean vector `used` to ensure each teleport character is used only once.
- Push teleportation moves to the front of the deque (since they're cost 0) and normal moves to the back (cost 1).(Why teleportation moves pushed to back? Answer is:You always want to try the teleport first, before taking the next physical step — because it might land you closer to the goal for free.)
- Pushing teleportation to the front ensures we explore cheaper (better) paths first, maintaining the optimality of the BFS.
- Continue BFS until you reach the bottom-right cell or all possibilities are exhausted.
**Complexity**

- **Time complexity**:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- O(m * n *K): Each cell is visited at most once.
-  Where K is the total number of teleport positions (at most 26 * m * n in theory, but practically much lower).
- **Overall: O(m * n)**

- **Space complexity**:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
- O(m * n) for:
    - `dist` matrix to store distances.
    - BFS deque.
- O(26 * k) for the teleportation map `mp`, where `k` is the average number of positions per portal letter.
- **Overall: O(m * n)**

_Explanation source: [original post](https://leetcode.com/problems/grid-teleportation-traversal/solutions/6755199/)_

```python
from collections import deque, defaultdict

class Solution3552_GridTeleportationTraversal_Approach3:
    def minMoves(self, matrix: list[str]) -> int:
        m = len(matrix)
        if m == 0:
            return -1
        n = len(matrix[0])

        mp = defaultdict(list)
        for i in range(m):
            for j in range(n):
                c = matrix[i][j]
                if 'A' <= c <= 'Z':
                    mp[c].append((i, j))

        return self.solve(0, 0, matrix, mp)

    def solve(self, sx, sy, grid, mp):
        m, n = len(grid), len(grid[0])
        INF = float('inf')
        dist = [[INF] * n for _ in range(m)]
        used = [False] * 26
        dq = deque()

        dist[sx][sy] = 0
        dq.append((sx, sy))

        d4 = [(-1,0), (0,1), (1,0), (0,-1)]

        while dq:
            x, y = dq.popleft()
            d = dist[x][y]
            c = grid[x][y]

            if 'A' <= c <= 'Z' and not used[ord(c) - ord('A')]:
                used[ord(c) - ord('A')] = True
                for nx, ny in mp[c]:
                    if dist[nx][ny] > d:
                        dist[nx][ny] = d
                        dq.appendleft((nx, ny))

            for dx, dy in d4:
                nx, ny = x + dx, y + dy
                if 0 <= nx < m and 0 <= ny < n and grid[nx][ny] != '#':
                    if dist[nx][ny] > d + 1:
                        dist[nx][ny] = d + 1
                        dq.append((nx, ny))

        return -1 if dist[m-1][n-1] == INF else dist[m-1][n-1]
```
