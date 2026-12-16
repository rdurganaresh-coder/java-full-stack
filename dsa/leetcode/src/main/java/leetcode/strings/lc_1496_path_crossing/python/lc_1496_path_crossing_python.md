[← Back to Strings](../../README.md)

# 🧩 #1496 — Path Crossing (Python)

## 📖 Problem Statement

Given a string `path`, where `path[i] = 'N'`, `'S'`, `'E'` or `'W'`, each representing moving one unit north, south, east, or west, respectively. You start at the origin `(0, 0)` on a 2D plane and walk on the path specified by `path`.

Return `true` _if the path crosses itself at any point, that is, if at any time you are on a location you have previously visited_. Return `false` otherwise.

**Example 1:**

![](../java/images/lc_1496_path_crossing_img1.png)
    
    
    **Input:** path = "NES"
    **Output:** false 
    **Explanation:** Notice that the path doesn't cross any point more than once.
    

**Example 2:**

![](../java/images/lc_1496_path_crossing_img2.png)
    
    
    **Input:** path = "NESWW"
    **Output:** true
    **Explanation:** Notice that the path visits the origin twice.

**Constraints:**

  * `1 <= path.length <= 10^4`
  * `path[i]` is either `'N'`, `'S'`, `'E'`, or `'W'`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1496_PathCrossing_test.py`](../../../../../../test/python/strings/lc_1496_path_crossing/Solution1496_PathCrossing_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1496_PathCrossing.py`](./Solution1496_PathCrossing.py)

```python
class Solution1496_PathCrossing:
    def isPathCrossing(self, path: str) -> bool:
        moves = {
            "N": (0, 1),
            "S": (0, -1),
            "W": (-1, 0),
            "E": (1, 0)
        }

        visited = {(0, 0)}
        x = 0
        y = 0

        for c in path:
            dx, dy = moves[c]
            x += dx
            y += dy

            if (x, y) in visited:
                return True

            visited.add((x, y))

        return False
```
