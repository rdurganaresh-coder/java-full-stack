[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #1591 — Strange Printer II (Python)

## 📖 Problem Statement

There is a strange printer with the following two special requirements:

  * On each turn, the printer will print a solid rectangular pattern of a single color on the grid. This will cover up the existing colors in the rectangle.
  * Once the printer has used a color for the above operation, **the same color cannot be used again**.



You are given a `m x n` matrix `targetGrid`, where `targetGrid[row][col]` is the color in the position `(row, col)` of the grid.

Return `true` _if it is possible to print the matrix_`targetGrid` _,__otherwise, return_`false`.

**Example 1:**

![](../java/images/lc_1591_strange_printer_ii_img1.jpg)
    
    
    **Input:** targetGrid = [[1,1,1,1],[1,2,2,1],[1,2,2,1],[1,1,1,1]]
    **Output:** true
    

**Example 2:**

![](../java/images/lc_1591_strange_printer_ii_img2.jpg)
    
    
    **Input:** targetGrid = [[1,1,1,1],[1,1,3,3],[1,1,3,4],[5,5,1,4]]
    **Output:** true
    

**Example 3:**
    
    
    **Input:** targetGrid = [[1,2,1],[2,1,2],[1,2,1]]
    **Output:** false
    **Explanation:** It is impossible to form targetGrid because it is not allowed to print the same color in different turns.
    

**Constraints:**

  * `m == targetGrid.length`
  * `n == targetGrid[i].length`
  * `1 <= m, n <= 60`
  * `1 <= targetGrid[row][col] <= 60`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1591_StrangePrinterIi_Approach1_test.py`](../../../../../../test/python/graphs/lc_1591_strange_printer_ii/Solution1591_StrangePrinterIi_Approach1_test.py) · [`Solution1591_StrangePrinterIi_Approach2_test.py`](../../../../../../test/python/graphs/lc_1591_strange_printer_ii/Solution1591_StrangePrinterIi_Approach2_test.py) · [`Solution1591_StrangePrinterIi_Approach3_test.py`](../../../../../../test/python/graphs/lc_1591_strange_printer_ii/Solution1591_StrangePrinterIi_Approach3_test.py)

### 🐍 Python 1: Topological Sort | Kahn’s Algorithm — [`Solution1591_StrangePrinterIi_Approach1.py`](./Solution1591_StrangePrinterIi_Approach1.py)

#### 📝 Explanation

**Intuition**

---

**Approach**

1. **Find Bounding Rectangles**:
   For each color, find the smallest rectangle that contains all of its appearances in the grid.

2. **Build a Dependency Graph**:
   For each color, if its rectangle contains any cell of another color, it depends on that color. So we add a directed edge from the current color to the overlapping color.

3. **Topological Sort**:
   We use Kahn's algorithm (BFS-based topological sorting). If we can process all colors with no cycles in the dependency graph, the print sequence is valid.

**Complexity**

- Time complexity:
  $$O(n \times m \times C)$$
  - `O(n × m)` to find color boundaries.
  - In the worst case, we scan each color’s rectangle (`O(n × m)` again) leading to `O(n × m × C)`.

- Space complexity:
  $$O(C + E)$$
  - Where `C` is the number of unique colors and `E` is the number of dependencies (edges in the graph).

_Explanation source: [original post](https://leetcode.com/problems/strange-printer-ii/solutions/6686781/)_

```python
class Solution1591_StrangePrinterIi_Approach1:
    def isPrintable(self, targetGrid: List[List[int]]) -> bool:
        n, m = len(targetGrid), len(targetGrid[0])
        boundaries = defaultdict(lambda : [float('inf'), -1, float('inf'), -1])  # left, right, top, bottom

        #  Find boundaries for each color
        for r in range(n):
            for c in range(m):
                color = targetGrid[r][c]
                boundaries[color][0] = min(boundaries[color][0], c)  # left
                boundaries[color][1] = max(boundaries[color][1], c)  # right
                boundaries[color][2] = min(boundaries[color][2], r)  # top
                boundaries[color][3] = max(boundaries[color][3], r)  # bottom

        # Build the graph of dependencies
        graph = defaultdict(set)
        incoming = defaultdict(int)

        for color in boundaries:
            left, right, top, bottom = boundaries[color]
            for r in range(top, bottom + 1):
                for c in range(left, right + 1):
                    other_color = targetGrid[r][c]
                    if other_color != color and other_color not in graph[color]:
                        graph[color].add(other_color)
                        incoming[other_color] += 1

        # Topological Sort (Kahn’s Algorithm)
        q = deque()
        for color in boundaries:
            if incoming[color] == 0:
                q.append(color)

        processed = 0
        while q:
            node = q.popleft()
            processed += 1
            for nei in graph[node]:
                incoming[nei] -= 1
                if incoming[nei] == 0:
                    q.append(nei)

        return processed == len(boundaries)
```

### 🐍 Python 2: Strange Printer II — Topological Sorting & Dependency Graph Optimization. — [`Solution1591_StrangePrinterIi_Approach2.py`](./Solution1591_StrangePrinterIi_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/strange-printer-ii/solutions/8098309/)_

```python
class Solution1591_StrangePrinterIi_Approach2:
    def isPrintable(self, targetGrid: List[List[int]]) -> bool:

        def dp(color: int) -> bool:

            rows, cols = list(zip(*colors[color]))

            mn_r, mx_r, mn_c, mx_c = (min(rows), max(rows) + 1,
                                      min(cols), max(cols) + 1)

            for i, j in product(range(mn_r, mx_r), range(mn_c, mx_c)):
                if targetGrid[i][j] != color and targetGrid[i][j] > 0:
                    return False

            for i in range(mn_r, mx_r):
                targetGrid[i][mn_c: mx_c] = [0]*(mx_c - mn_c)

            return True


        m, n = len(targetGrid), len(targetGrid[0])
        colors = defaultdict(list)

        for i, j in product(range(m), range(n)):
            colors[targetGrid[i][j]].append((i,j))

        color_set = set(colors)

        while color_set:
            tmp = set(filter(lambda x: dp(x), color_set))
            if not tmp: return False
            color_set-= tmp

        return True
```

### 🐍 Python 3: Simple Python Solution - Beats 100% — [`Solution1591_StrangePrinterIi_Approach3.py`](./Solution1591_StrangePrinterIi_Approach3.py)

```python
from collections import deque, defaultdict

class Solution1591_StrangePrinterIi_Approach3:
    def isPrintable(self, targetGrid: list[list[int]]) -> bool:
        m, n = len(targetGrid), len(targetGrid[0])
        minR, maxR = {}, {}
        minC, maxC = {}, {}
        colors = set()
        for i in range(m):
            for j in range(n):
                c = targetGrid[i][j]
                colors.add(c)
                if c not in minR:
                    minR[c], maxR[c] = i, i
                    minC[c], maxC[c] = j, j
                else:
                    minR[c], maxR[c] = min(minR[c], i), max(maxR[c], i)
                    minC[c], maxC[c] = min(minC[c], j), max(maxC[c], j)
        graph = defaultdict(set)
        degrees = {c: 0 for c in colors}
        for c in colors:
            for i in range(minR[c], maxR[c]+1):
                for j in range(minC[c], maxC[c]+1):
                    deg = targetGrid[i][j]
                    if deg != c and deg not in graph[c]:
                        graph[c].add(deg)
                        degrees[deg] += 1
        queue = deque([c for c in colors if degrees[c] == 0])
        seen = 0
        while queue:
            u = queue.popleft()
            seen += 1
            for v in graph[u]:
                degrees[v] -= 1
                if degrees[v] == 0:
                    queue.append(v)
        return seen == len(colors)
```
