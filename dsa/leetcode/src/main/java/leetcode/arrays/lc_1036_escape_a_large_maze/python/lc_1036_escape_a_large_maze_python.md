[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #1036 — Escape a Large Maze (Python)

## 📖 Problem Statement

There is a 1 million by 1 million grid on an XY-plane, and the coordinates of each grid square are `(x, y)`.

We start at the `source = [s_x, s_y]` square and want to reach the `target = [t_x, t_y]` square. There is also an array of `blocked` squares, where each `blocked[i] = [x_i, y_i]` represents a blocked square with coordinates `(x_i, y_i)`.

Each move, we can walk one square north, east, south, or west if the square is **not** in the array of `blocked` squares. We are also not allowed to walk outside of the grid.

Return `true` _if and only if it is possible to reach the_`target` _square from the_`source` _square through a sequence of valid moves_.

**Example 1:**
    
    
    **Input:** blocked = [[0,1],[1,0]], source = [0,0], target = [0,2]
    **Output:** false
    **Explanation:** The target square is inaccessible starting from the source square because we cannot move.
    We cannot move north or east because those squares are blocked.
    We cannot move south or west because we cannot go outside of the grid.
    

**Example 2:**
    
    
    **Input:** blocked = [], source = [0,0], target = [999999,999999]
    **Output:** true
    **Explanation:** Because there are no blocked cells, it is possible to reach the target square.
    

**Constraints:**

  * `0 <= blocked.length <= 200`
  * `blocked[i].length == 2`
  * `0 <= x_i, y_i < 10^6`
  * `source.length == target.length == 2`
  * `0 <= s_x, s_y, t_x, t_y < 10^6`
  * `source != target`
  * It is guaranteed that `source` and `target` are not blocked.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1036_EscapeALargeMaze_test.py`](../../../../../../test/python/arrays/lc_1036_escape_a_large_maze/Solution1036_EscapeALargeMaze_test.py)

### 🐍 Python 1: ✔️ 🔥 Simple Solution Based On Area || Beats Everyone || Easy DFS — [`Solution1036_EscapeALargeMaze.py`](./Solution1036_EscapeALargeMaze.py)

#### 📝 Explanation

**🔍 Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- The grid is massive (1 million x 1 million), but the number of blocked cells is small (≤ 200). So instead of searching the entire grid, we only need to check whether source or target is trapped inside a small blocked region.

- A blocked area can trap a region of maximum O(B²) (where B = blocked.size()). If we explore more than B² nodes without hitting the target, we can safely assume the path is not blocked.

**🧠 Approach**

<!-- Describe your approach to solving the problem. -->
1. Use BFS from the source to explore the grid.

2. Keep a visited set to avoid re-visiting.

3. If:
    - You reach the target, return true.

    - You explore more than B² nodes, it means the region is open ⇒ also return true.

4. Otherwise, return false.

5. Do the same BFS from the target to the source to ensure both are not trapped.

6. Final answer is the AND of both BFS results.

**🧮 Time and Space Complexity**

<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- Each BFS explores at most B² cells → O(B²)
Total: O(B²) twice ⇒ O(B²) (B ≤ 200 ⇒ B² ≤ 40,000)

- O(B) for blocked set + O(B²) for visited ⇒ O(B²)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/escape-a-large-maze/solutions/6898653/)_

```python
from collections import deque

class Solution1036_EscapeALargeMaze:
    def isEscapePossible(self, blocked, source, target):
        BLOCKED = set(map(tuple, blocked))
        MAX = len(blocked) * len(blocked)

        def bfs(start, end):
            visited = set()
            queue = deque([tuple(start)])
            visited.add(tuple(start))
            count = 0

            while queue:
                x, y = queue.popleft()
                if [x, y] == end:
                    return True
                if count > MAX:
                    return True

                for dx, dy in [(-1,0),(1,0),(0,-1),(0,1)]:
                    nx, ny = x + dx, y + dy
                    if 0 <= nx < 10**6 and 0 <= ny < 10**6 and (nx, ny) not in visited and (nx, ny) not in BLOCKED:
                        visited.add((nx, ny))
                        queue.append((nx, ny))
                count += 1

            return False

        return bfs(source, target) and bfs(target, source)
```
