[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #554 — Brick Wall (Python)

## 📖 Problem Statement

There is a rectangular brick wall in front of you with `n` rows of bricks. The `i^th` row has some number of bricks each of the same height (i.e., one unit) but they can be of different widths. The total width of each row is the same.

Draw a vertical line from the top to the bottom and cross the least bricks. If your line goes through the edge of a brick, then the brick is not considered as crossed. You cannot draw a line just along one of the two vertical edges of the wall, in which case the line will obviously cross no bricks.

Given the 2D array `wall` that contains the information about the wall, return _the minimum number of crossed bricks after drawing such a vertical line_.

**Example 1:**

![](../java/images/lc_0554_brick_wall_img1.png)
    
    
    **Input:** wall = [[1,2,2,1],[3,1,2],[1,3,2],[2,4],[3,1,2],[1,3,1,1]]
    **Output:** 2
    

**Example 2:**
    
    
    **Input:** wall = [[1],[1],[1]]
    **Output:** 3
    

**Constraints:**

  * `n == wall.length`
  * `1 <= n <= 10^4`
  * `1 <= wall[i].length <= 10^4`
  * `1 <= sum(wall[i].length) <= 2 * 10^4`
  * `sum(wall[i])` is the same for each row `i`.
  * `1 <= wall[i][j] <= 2^31 - 1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0554_BrickWall_test.py`](../../../../../../test/python/arrays/lc_0554_brick_wall/Solution0554_BrickWall_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution0554_BrickWall.py`](./Solution0554_BrickWall.py)

```python
class Solution0554_BrickWall:
    def leastBricks(self, wall: List[List[int]]) -> int:
        countGap = { 0 : 0 }    # { Position : Gap count }

        for r in wall:
            total = 0   # Position
            for b in r[:-1]:
                total += b
                countGap[total] = 1 + countGap.get(total, 0)

        return len(wall) - max(countGap.values())    # Total number of rows - Max gap
```
