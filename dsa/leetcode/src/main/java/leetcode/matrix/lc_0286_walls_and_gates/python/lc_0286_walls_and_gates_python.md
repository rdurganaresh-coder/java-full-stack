[← Back to Matrices & Grids](../../README.md)

# 🧩 #286 — Walls and Gates (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/walls-and-gates/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution0286_WallsAndGates_test.py`](../../../../../../test/python/matrix/lc_0286_walls_and_gates/Solution0286_WallsAndGates_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution0286_WallsAndGates.py`](./Solution0286_WallsAndGates.py)

```python
class Solution0286_WallsAndGates:
    """
    @param rooms: m x n 2D grid
    @return: nothing
    """

    def walls_and_gates(self, rooms: List[List[int]]):
        ROWS, COLS = len(rooms), len(rooms[0])
        visit = set()
        q = deque()

        def addRooms(r, c):
            if (
                min(r, c) < 0
                or r == ROWS
                or c == COLS
                or (r, c) in visit
                or rooms[r][c] == -1
            ):
                return
            visit.add((r, c))
            q.append([r, c])

        for r in range(ROWS):
            for c in range(COLS):
                if rooms[r][c] == 0:
                    q.append([r, c])
                    visit.add((r, c))

        dist = 0
        while q:
            for i in range(len(q)):
                r, c = q.popleft()
                rooms[r][c] = dist
                addRooms(r + 1, c)
                addRooms(r - 1, c)
                addRooms(r, c + 1)
                addRooms(r, c - 1)
            dist += 1
```
