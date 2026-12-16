[← Back to Trees & Tries](../../README.md)

# 🧩 #699 — Falling Squares (Python)

## 📖 Problem Statement

There are several squares being dropped onto the X-axis of a 2D plane.

You are given a 2D integer array `positions` where `positions[i] = [left_i, sideLength_i]` represents the `i^th` square with a side length of `sideLength_i` that is dropped with its left edge aligned with X-coordinate `left_i`.

Each square is dropped one at a time from a height above any landed squares. It then falls downward (negative Y direction) until it either lands **on the top side of another square** or **on the X-axis**. A square brushing the left/right side of another square does not count as landing on it. Once it lands, it freezes in place and cannot be moved.

After each square is dropped, you must record the **height of the current tallest stack of squares**.

Return _an integer array_`ans` _where_`ans[i]`_represents the height described above after dropping the_`i^th` _square_.

**Example 1:**

![](../java/images/lc_0699_falling_squares_img1.jpg)
    
    
    **Input:** positions = [[1,2],[2,3],[6,1]]
    **Output:** [2,5,5]
    **Explanation:**
    After the first drop, the tallest stack is square 1 with a height of 2.
    After the second drop, the tallest stack is squares 1 and 2 with a height of 5.
    After the third drop, the tallest stack is still squares 1 and 2 with a height of 5.
    Thus, we return an answer of [2, 5, 5].
    

**Example 2:**
    
    
    **Input:** positions = [[100,100],[200,100]]
    **Output:** [100,100]
    **Explanation:**
    After the first drop, the tallest stack is square 1 with a height of 100.
    After the second drop, the tallest stack is either square 1 or square 2, both with heights of 100.
    Thus, we return an answer of [100, 100].
    Note that square 2 only brushes the right side of square 1, which does not count as landing on it.
    

**Constraints:**

  * `1 <= positions.length <= 1000`
  * `1 <= left_i <= 10^8`
  * `1 <= sideLength_i <= 10^6`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0699_FallingSquares_Approach1_test.py`](../../../../../../test/python/trees/lc_0699_falling_squares/Solution0699_FallingSquares_Approach1_test.py) · [`Solution0699_FallingSquares_Approach2_test.py`](../../../../../../test/python/trees/lc_0699_falling_squares/Solution0699_FallingSquares_Approach2_test.py) · [`Solution0699_FallingSquares_Approach3_test.py`](../../../../../../test/python/trees/lc_0699_falling_squares/Solution0699_FallingSquares_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0699_FallingSquares_Approach1.py`](./Solution0699_FallingSquares_Approach1.py)

```python
class Solution0699_FallingSquares_Approach1(object):
    def fallingSquares(self, positions):
        qans = [0] * len(positions)
        for i, (left, size) in enumerate(positions):
            right = left + size
            qans[i] += size
            for j in xrange(i+1, len(positions)):
                left2, size2 = positions[j]
                right2 = left2 + size2
                if left2 < right and left < right2: #intersect
                    qans[j] = max(qans[j], qans[i])

        ans = []
        for x in qans:
            ans.append(max(ans[-1], x) if ans else x)
        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0699_FallingSquares_Approach2.py`](./Solution0699_FallingSquares_Approach2.py)

```python
class Solution0699_FallingSquares_Approach2(object):
    def fallingSquares(self, positions):
        #Coordinate Compression
        #index = ...

        heights = [0] * len(index)
        def query(L, R):
            return max(heights[i] for i in xrange(L, R+1))

        def update(L, R, h):
            for i in xrange(L, R+1):
                heights[i] = max(heights[i], h)

        best = 0
        ans = []
        for left, size in positions:
            L = index[left]
            R = index[left + size - 1]
            h = query(L, R) + size
            update(L, R, h)
            best = max(best, h)
            ans.append(best)

        return ans
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0699_FallingSquares_Approach3.py`](./Solution0699_FallingSquares_Approach3.py)

```python
class Solution0699_FallingSquares_Approach3(object):
    def fallingSquares(self, positions):
        #Coordinate compression
        #index = ...

        W = len(index)
        B = int(W**.5)
        heights = [0] * W
        blocks = [0] * (B+2)
        blocks_read = [0] * (B+2)

        def query(left, right):
            ans = 0
            while left % B and left <= right:
                ans = max(ans, heights[left], blocks[left / B])
                left += 1
            while right % B != B-1 and left <= right:
                ans = max(ans, heights[right], blocks[right / B])
                right -= 1
            while left <= right:
                ans = max(ans, blocks[left / B], blocks_read[left / B])
                left += B
            return ans

        def update(left, right, h):
            while left % B and left <= right:
                heights[left] = max(heights[left], h)
                blocks_read[left / B] = max(blocks_read[left / B], h)
                left += 1
            while right % B != B-1 and left <= right:
                heights[right] = max(heights[right], h)
                blocks_read[right / B] = max(blocks_read[right / B], h)
                right -= 1
            while left <= right:
                blocks[left / B] = max(blocks[left / B], h)
                left += B

        best = 0
        ans = []
        for left, size in positions:
            L = index[left]
            R = index[left + size - 1]
            h = query(L, R) + size
            update(L, R, h)
            best = max(best, h)
            ans.append(best)

        return ans
```
