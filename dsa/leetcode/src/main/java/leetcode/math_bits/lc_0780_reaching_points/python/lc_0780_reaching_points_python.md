[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #780 — Reaching Points (Python)

## 📖 Problem Statement

Given four integers `sx`, `sy`, `tx`, and `ty`, return `true` _if it is possible to convert the point_`(sx, sy)`_to the point_`(tx, ty)` _through some operations_ _, or_`false` _otherwise_.

The allowed operation on some point `(x, y)` is to convert it to either `(x, x + y)` or `(x + y, y)`.

**Example 1:**
    
    
    **Input:** sx = 1, sy = 1, tx = 3, ty = 5
    **Output:** true
    **Explanation:**
    One series of moves that transforms the starting point to the target is:
    (1, 1) -> (1, 2)
    (1, 2) -> (3, 2)
    (3, 2) -> (3, 5)
    

**Example 2:**
    
    
    **Input:** sx = 1, sy = 1, tx = 2, ty = 2
    **Output:** false
    

**Example 3:**
    
    
    **Input:** sx = 1, sy = 1, tx = 1, ty = 1
    **Output:** true
    

**Constraints:**

  * `1 <= sx, sy, tx, ty <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0780_ReachingPoints_test.py`](../../../../../../test/python/math_bits/lc_0780_reaching_points/Solution0780_ReachingPoints_test.py)

### 🐍 Python 1: [Python] Easy to understand recursion solution — [`Solution0780_ReachingPoints.py`](./Solution0780_ReachingPoints.py)

```python
class Solution0780_ReachingPoints:
    def reachingPoints(self, sx: int, sy: int, tx: int, ty: int) -> bool:
        # Base case: we've reached the target coordinates
        if sx == tx and sy == ty:
            return True

        # Early termination conditions:
        # 1. If tx == ty, we can't make progress (both coordinates equal)
        # 2. If we've overshot the target (sx > tx or sy > ty), impossible to reach
        elif tx == ty or sx > tx or sy > ty:
            return False

        # Work backwards from (tx, ty) to (sx, sy)
        # We determine which coordinate was larger in the previous step
        elif tx > ty:
            # tx was created by: previous_tx + k * ty = tx
            # So: previous_tx = tx - k * ty
            # We want the largest k such that previous_tx >= sx
            # This gives us: tx - k * ty >= sx, so k <= (tx - sx) / ty
            # We use max(1, ...) to ensure we make at least one step of progress
            subtract = max(1, (tx - sx) // ty)
            return self.reachingPoints(sx, sy, tx - subtract * ty, ty)
        else:
            # ty > tx case (symmetric to above)
            # ty was created by: previous_ty + k * tx = ty
            # So: previous_ty = ty - k * tx
            # We want the largest k such that previous_ty >= sy
            subtract = max(1, (ty - sy) // tx)
            return self.reachingPoints(sx, sy, tx, ty - subtract * tx)
```
