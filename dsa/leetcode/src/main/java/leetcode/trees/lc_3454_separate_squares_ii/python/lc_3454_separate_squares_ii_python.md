[← Back to Trees & Tries](../../README.md)

# 🧩 #3454 — Separate Squares II (Python)

## 📖 Problem Statement

You are given a 2D integer array `squares`. Each `squares[i] = [x_i, y_i, l_i]` represents the coordinates of the bottom-left point and the side length of a square parallel to the x-axis.

Find the **minimum** y-coordinate value of a horizontal line such that the total area covered by squares above the line _equals_ the total area covered by squares below the line.

Answers within `10^-5` of the actual answer will be accepted.

**Note** : Squares **may** overlap. Overlapping areas should be counted **only once** in this version.

**Example 1:**

**Input:** squares = [[0,0,1],[2,2,1]]

**Output:** 1.00000

**Explanation:**

![](../java/images/lc_3454_separate_squares_ii_img1.png)

Any horizontal line between `y = 1` and `y = 2` results in an equal split, with 1 square unit above and 1 square unit below. The minimum y-value is 1.

**Example 2:**

**Input:** squares = [[0,0,2],[1,1,1]]

**Output:** 1.00000

**Explanation:**

![](../java/images/lc_3454_separate_squares_ii_img2.png)

Since the blue square overlaps with the red square, it will not be counted again. Thus, the line `y = 1` splits the squares into two equal parts.

**Constraints:**

  * `1 <= squares.length <= 5 * 10^4`
  * `squares[i] = [x_i, y_i, l_i]`
  * `squares[i].length == 3`
  * `0 <= x_i, y_i <= 10^9`
  * `1 <= l_i <= 10^9`
  * The total area of all the squares will not exceed `10^15`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3454_SeparateSquaresIi_Approach1_test.py`](../../../../../../test/python/trees/lc_3454_separate_squares_ii/Solution3454_SeparateSquaresIi_Approach1_test.py) · [`Solution3454_SeparateSquaresIi_Approach2_test.py`](../../../../../../test/python/trees/lc_3454_separate_squares_ii/Solution3454_SeparateSquaresIi_Approach2_test.py) · [`Solution3454_SeparateSquaresIi_Approach3_test.py`](../../../../../../test/python/trees/lc_3454_separate_squares_ii/Solution3454_SeparateSquaresIi_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3454_SeparateSquaresIi_Approach1.py`](./Solution3454_SeparateSquaresIi_Approach1.py)

```python
from typing import List
import bisect


class SegmentTree:
    def __init__(self, xs: List[int]):
        self.xs = xs
        self.n = len(xs) - 1
        self.count = [0] * (4 * self.n)
        self.covered = [0] * (4 * self.n)

    def update(self, qleft, qright, qval, left, right, pos):
        if self.xs[right + 1] <= qleft or self.xs[left] >= qright:
            return
        if qleft <= self.xs[left] and self.xs[right + 1] <= qright:
            self.count[pos] += qval
        else:
            mid = (left + right) // 2
            self.update(qleft, qright, qval, left, mid, pos * 2 + 1)
            self.update(qleft, qright, qval, mid + 1, right, pos * 2 + 2)

        if self.count[pos] > 0:
            self.covered[pos] = self.xs[right + 1] - self.xs[left]
        else:
            if left == right:
                self.covered[pos] = 0
            else:
                self.covered[pos] = (
                    self.covered[pos * 2 + 1] + self.covered[pos * 2 + 2]
                )

    def query(self):
        return self.covered[0]


class Solution3454_SeparateSquaresIi_Approach1:
    def separateSquares(self, squares: List[List[int]]) -> float:
        events = []
        xs_set = set()
        for x, y, l in squares:
            events.append((y, 1, x, x + l))
            events.append((y + l, -1, x, x + l))
            xs_set.update([x, x + l])
        xs = sorted(xs_set)

        seg_tree = SegmentTree(xs)
        events.sort()

        psum = []
        widths = []
        total_area = 0.0
        prev_y = events[0][0]

        # scan: calculate total area and record intermediate states
        for y, delta, xl, xr in events:
            length = seg_tree.query()
            total_area += length * (y - prev_y)
            seg_tree.update(xl, xr, delta, 0, seg_tree.n - 1, 0)
            # record prefix sums and widths
            psum.append(total_area)
            widths.append(seg_tree.query())
            prev_y = y

        # calculate the target area (half rounded up)
        target = (total_area + 1) // 2
        # find the first position greater than or equal to target using binary search
        i = bisect.bisect_left(psum, target) - 1
        # get the corresponding area, width, and height
        area = psum[i]
        width = widths[i]
        height = events[i][0]

        return height + (total_area - area * 2) / (width * 2.0)
```

### 🐍 Python 2: Separate Squares II | 0ms — [`Solution3454_SeparateSquaresIi_Approach2.py`](./Solution3454_SeparateSquaresIi_Approach2.py)

```python
class Solution3454_SeparateSquaresIi_Approach2(object):
    def separateSquares(self, squares):
        xs = []
        events = []

        for x, y, l in squares:
            xs.append(x)
            xs.append(x + l)
            events.append((y, x, x + l, 1))
            events.append((y + l, x, x + l, -1))

        xs = sorted(set(xs))
        index = {x: i for i, x in enumerate(xs)}
        n = len(xs) - 1

        if n == 0:
            return float(squares[0][1])

        events.sort()

        tree = [0] * (4 * n)
        length = [0] * (4 * n)

        def update(node, left, right, ql, qr, delta):
            if ql <= left and right <= qr:
                tree[node] += delta
            else:
                mid = (left + right) // 2

                if ql < mid:
                    update(node * 2, left, mid, ql, qr, delta)

                if qr > mid:
                    update(node * 2 + 1, mid, right, ql, qr, delta)

            if tree[node] > 0:
                length[node] = xs[right] - xs[left]
            elif right - left == 1:
                length[node] = 0
            else:
                length[node] = length[node * 2] + length[node * 2 + 1]

        area = 0
        prev_y = events[0][0]
        i = 0
        total_area = 0

        while i < len(events):
            y = events[i][0]
            total_area += length[1] * (y - prev_y)

            while i < len(events) and events[i][0] == y:
                _, x1, x2, delta = events[i]
                update(1, 0, n, index[x1], index[x2], delta)
                i += 1

            prev_y = y

        half = total_area / 2.0
        area = 0
        prev_y = events[0][0]
        i = 0

        tree = [0] * (4 * n)
        length = [0] * (4 * n)

        while i < len(events):
            y = events[i][0]
            width = length[1]
            strip_area = width * (y - prev_y)

            if area + strip_area >= half and width > 0:
                return prev_y + (half - area) / width

            area += strip_area

            while i < len(events) and events[i][0] == y:
                _, x1, x2, delta = events[i]
                update(1, 0, n, index[x1], index[x2], delta)
                i += 1

            prev_y = y

        return float(prev_y)
```

### 🐍 Python 3: ✅ beats 100% | Sweep Line to Split Union Area of Squares | O(n logn) solution — [`Solution3454_SeparateSquaresIi_Approach3.py`](./Solution3454_SeparateSquaresIi_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
As we move upward along the y-axis, the horizontal coverage (union of x-intervals) changes only at square boundaries.
Between two consecutive y-events, the shape is constant, forming a horizontal strip.
By summing areas of these strips and then locating where half the total area is reached, we can directly compute the required y-coordinate.

**Approach**

<!-- Describe your approach to solving the problem. -->
We use a **sweep line algorithm along the y-axis** combined with **interval union on the x-axis**.

1. For each square `[x, y, l]`, create two events:
   - At `y`: add interval `[x, x + l]`
   - At `y + l`: remove interval `[x, x + l]`
2. Sort all events by `y`.
3. Sweep from bottom to top:
   - Maintain a list of active x-intervals.
   - Between consecutive y-events, compute the **union length** of active x-intervals.
   - The area contributed in this vertical strip is
     `height * union_width`.
   - Store each strip’s `(start_y, height, width)` and accumulate total area.
4. After total area is known, find the y-coordinate where **area below equals half of total**.
   - Traverse stored strips and stop when cumulative area crosses half.
   - Interpolate within that strip to get the exact y-value.

**Complexity**

- Time complexity:
    - Sorting events: `O(n log n)`
    - For each event, computing union of active intervals: `O(n log n)` in worst case
    - **Overall:** `O(n² log n)` in the worst case

<!-- Add your space complexity here, e.g. $$O(n)$$ -->
- Space complexity: `O(n)`

_Explanation source: [original post](https://leetcode.com/problems/separate-squares-ii/solutions/7492983/)_

```python
class Solution3454_SeparateSquaresIi_Approach3:
    def separateSquares(self, squares: List[List[int]]) -> float:
        events = []
        for x, y, l in squares:
            events.append((y, 1, x, x + l))
            events.append((y + l, -1, x, x + l))

        events.sort()
        xs = []
        prev_y = events[0][0]
        total = 0
        areas = []

        def union_len(intervals):
            intervals.sort()
            res = cur = 0
            end = -10**30
            for a, b in intervals:
                if a > end:
                    res += b - a
                    end = b
                elif b > end:
                    res += b - end
                    end = b
            return res

        for y, typ, x1, x2 in events:
            if y > prev_y and xs:
                h = y - prev_y
                w = union_len(xs)
                areas.append((prev_y, h, w))
                total += h * w
            if typ == 1:
                xs.append((x1, x2))
            else:
                xs.remove((x1, x2))
            prev_y = y

        half = total / 2
        acc = 0
        for y, h, w in areas:
            if acc + h * w >= half:
                return y + (half - acc) / w
            acc += h * w

        return 0.0
```
