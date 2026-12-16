[← Back to Trees & Tries](../../README.md)

# 🧩 #850 — Rectangle Area II (Python)

## 📖 Problem Statement

You are given a 2D array of axis-aligned `rectangles`. Each `rectangle[i] = [x_i1, y_i1, x_i2, y_i2]` denotes the `i^th` rectangle where `(x_i1, y_i1)` are the coordinates of the **bottom-left corner** , and `(x_i2, y_i2)` are the coordinates of the **top-right corner**.

Calculate the **total area** covered by all `rectangles` in the plane. Any area covered by two or more rectangles should only be counted **once**.

Return _the**total area**_. Since the answer may be too large, return it **modulo** `10^9 + 7`.

**Example 1:**

![](../java/images/lc_0850_rectangle_area_ii_img1.png)
    
    
    **Input:** rectangles = [[0,0,2,2],[1,0,2,3],[1,0,3,1]]
    **Output:** 6
    **Explanation:** A total area of 6 is covered by all three rectangles, as illustrated in the picture.
    From (1,1) to (2,2), the green and red rectangles overlap.
    From (1,0) to (2,3), all three rectangles overlap.
    

**Example 2:**
    
    
    **Input:** rectangles = [[0,0,1000000000,1000000000]]
    **Output:** 49
    **Explanation:** The answer is 10^18 modulo (10^9 + 7), which is 49.
    

**Constraints:**

  * `1 <= rectangles.length <= 200`
  * `rectanges[i].length == 4`
  * `0 <= x_i1, y_i1, x_i2, y_i2 <= 10^9`
  * `x_i1 <= x_i2`
  * `y_i1 <= y_i2`
  * All rectangles have non zero area.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0850_RectangleAreaIi_Approach1_test.py`](../../../../../../test/python/trees/lc_0850_rectangle_area_ii/Solution0850_RectangleAreaIi_Approach1_test.py) · [`Solution0850_RectangleAreaIi_Approach2_test.py`](../../../../../../test/python/trees/lc_0850_rectangle_area_ii/Solution0850_RectangleAreaIi_Approach2_test.py) · [`Solution0850_RectangleAreaIi_Approach3_test.py`](../../../../../../test/python/trees/lc_0850_rectangle_area_ii/Solution0850_RectangleAreaIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0850_RectangleAreaIi_Approach1.py`](./Solution0850_RectangleAreaIi_Approach1.py)

```python
class Solution0850_RectangleAreaIi_Approach1:
    def rectangleArea(self, rectangles: List[List[int]]) -> int:
        N = len(rectangles)
        x_vals, y_vals = set(), set()
        for x1, y1, x2, y2 in rectangles:
            x_vals.add(x1)
            x_vals.add(x2)
            y_vals.add(y1)
            y_vals.add(y2)

        imapx = sorted(x_vals)
        imapy = sorted(y_vals)
        mapx = {x: i for i, x in enumerate(imapx)}
        mapy = {y: i for i, y in enumerate(imapy)}

        grid = [[0] * len(imapy) for _ in imapx]
        for x1, y1, x2, y2 in rectangles:
            for x in range(mapx[x1], mapx[x2]):
                for y in range(mapy[y1], mapy[y2]):
                    grid[x][y] = 1

        ans = 0
        for x, row in enumerate(grid):
            for y, val in enumerate(row):
                if val:
                    ans += (imapx[x+1] - imapx[x]) * (imapy[y+1] - imapy[y])
        return ans % (10**9 + 7)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0850_RectangleAreaIi_Approach2.py`](./Solution0850_RectangleAreaIi_Approach2.py)

```python
class Solution0850_RectangleAreaIi_Approach2:
    def rectangleArea(self, rectangles: List[List[int]]) -> int:
        # Populate events
        OPEN, CLOSE = 0, 1
        events = []
        for x1, y1, x2, y2 in rectangles:
            events.append((y1, OPEN, x1, x2))
            events.append((y2, CLOSE, x1, x2))
        events.sort()

        def query():
            ans = 0
            cur = -1
            for x1, x2 in active:
                cur = max(cur, x1)
                ans += max(0, x2 - cur)
                cur = max(cur, x2)
            return ans

        active = []
        cur_y = events[0][0]
        ans = 0
        for y, typ, x1, x2 in events:
            # For all vertical ground covered, update answer
            ans += query() * (y - cur_y)

            # Update active intervals
            if typ is OPEN:
                active.append((x1, x2))
                active.sort()
            else:    
                active.remove((x1, x2))

            cur_y = y

        return ans % (10**9 + 7)
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0850_RectangleAreaIi_Approach3.py`](./Solution0850_RectangleAreaIi_Approach3.py)

```python
class Node:
    def __init__(self, start: int, end: int, X: List[int]) -> None:
        self.start, self.end = start, end
        self.total = self.count = 0
        self._left = self._right = None
        self.X = X

    @property
    def mid(self):
        return (self.start + self.end) // 2

    @property
    def left(self):
        self._left = self._left or Node(self.start, self.mid, self.X)
        return self._left

    @property
    def right(self):
        self._right = self._right or Node(self.mid, self.end, self.X)
        return self._right

    def update(self, i: int, j: int, val: int) -> int:
        if i >= j: return 0
        if self.start == i and self.end == j:
            self.count += val
        else:
            self.left.update(i, min(self.mid, j), val)
            self.right.update(max(self.mid, i), j, val)

        if self.count > 0:
            self.total = self.X[self.end] - self.X[self.start]
        else:
            self.total = self.left.total + self.right.total

        return self.total

class Solution0850_RectangleAreaIi_Approach3:
    def rectangleArea(self, rectangles: List[List[int]]) -> int:
        OPEN, CLOSE = 1, -1
        events = []

        X = set()
        for x1, y1, x2, y2 in rectangles:
            if (x1 < x2) and (y1 < y2):
                events.append((y1, OPEN, x1, x2))
                events.append((y2, CLOSE, x1, x2))
                X.add(x1)
                X.add(x2)
        events.sort()

        X = sorted(X)
        x_index = {x: i for i, x in enumerate(X)}
        active = Node(0, len(X) - 1, X)
        ans = 0
        cur_x_sum = 0
        cur_y = events[0][0]

        for y, typ, x1, x2 in events:
            ans += cur_x_sum * (y - cur_y)
            cur_x_sum = active.update(x_index[x1], x_index[x2], typ)
            cur_y = y

        return ans % (10**9 + 7)
```
