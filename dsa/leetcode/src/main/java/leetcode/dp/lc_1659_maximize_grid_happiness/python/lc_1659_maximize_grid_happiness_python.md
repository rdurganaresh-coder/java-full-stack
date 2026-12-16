[← Back to Dynamic Programming](../../README.md)

# 🧩 #1659 — Maximize Grid Happiness (Python)

## 📖 Problem Statement

You are given four integers, `m`, `n`, `introvertsCount`, and `extrovertsCount`. You have an `m x n` grid, and there are two types of people: introverts and extroverts. There are `introvertsCount` introverts and `extrovertsCount` extroverts.

You should decide how many people you want to live in the grid and assign each of them one grid cell. Note that you **do not** have to have all the people living in the grid.

The **happiness** of each person is calculated as follows:

  * Introverts **start** with `120` happiness and **lose** `30` happiness for each neighbor (introvert or extrovert).
  * Extroverts **start** with `40` happiness and **gain** `20` happiness for each neighbor (introvert or extrovert).



Neighbors live in the directly adjacent cells north, east, south, and west of a person's cell.

The **grid happiness** is the **sum** of each person's happiness. Return _the**maximum possible grid happiness**._

**Example 1:**

![](../java/images/lc_1659_maximize_grid_happiness_img1.png)
    
    
    **Input:** m = 2, n = 3, introvertsCount = 1, extrovertsCount = 2
    **Output:** 240
    **Explanation:** Assume the grid is 1-indexed with coordinates (row, column).
    We can put the introvert in cell (1,1) and put the extroverts in cells (1,3) and (2,3).
    - Introvert at (1,1) happiness: 120 (starting happiness) - (0 * 30) (0 neighbors) = 120
    - Extrovert at (1,3) happiness: 40 (starting happiness) + (1 * 20) (1 neighbor) = 60
    - Extrovert at (2,3) happiness: 40 (starting happiness) + (1 * 20) (1 neighbor) = 60
    The grid happiness is 120 + 60 + 60 = 240.
    The above figure shows the grid in this example with each person's happiness. The introvert stays in the light green cell while the extroverts live on the light purple cells.
    

**Example 2:**
    
    
    **Input:** m = 3, n = 1, introvertsCount = 2, extrovertsCount = 1
    **Output:** 260
    **Explanation:** Place the two introverts in (1,1) and (3,1) and the extrovert at (2,1).
    - Introvert at (1,1) happiness: 120 (starting happiness) - (1 * 30) (1 neighbor) = 90
    - Extrovert at (2,1) happiness: 40 (starting happiness) + (2 * 20) (2 neighbors) = 80
    - Introvert at (3,1) happiness: 120 (starting happiness) - (1 * 30) (1 neighbor) = 90
    The grid happiness is 90 + 80 + 90 = 260.
    

**Example 3:**
    
    
    **Input:** m = 2, n = 2, introvertsCount = 4, extrovertsCount = 0
    **Output:** 240
    

**Constraints:**

  * `1 <= m, n <= 5`
  * `0 <= introvertsCount, extrovertsCount <= min(m * n, 6)`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1659_MaximizeGridHappiness_Approach1_test.py`](../../../../../../test/python/dp/lc_1659_maximize_grid_happiness/Solution1659_MaximizeGridHappiness_Approach1_test.py) · [`Solution1659_MaximizeGridHappiness_Approach2_test.py`](../../../../../../test/python/dp/lc_1659_maximize_grid_happiness/Solution1659_MaximizeGridHappiness_Approach2_test.py) · [`Solution1659_MaximizeGridHappiness_Approach3_test.py`](../../../../../../test/python/dp/lc_1659_maximize_grid_happiness/Solution1659_MaximizeGridHappiness_Approach3_test.py)

### 🐍 Python 1: Maximize Grid Happiness: High-Performance MAP Inference — [`Solution1659_MaximizeGridHappiness_Approach1.py`](./Solution1659_MaximizeGridHappiness_Approach1.py)

#### 📝 Explanation

**Intuition**

We treat the 2D grid as a **Markov Random Field** and solve it using a vectorized **Transfer-Matrix Method**. To optimize, we map our base-3 states into a discrete integer manifold.

**The Optimization: State Encoding**

Instead of using tuples, we represent each row configuration as an integer in base-3. This allows us to use a simple array for our memoization table, which is significantly faster than a dictionary-based `lru_cache`.

_Explanation source: [original post](https://leetcode.com/problems/maximize-grid-happiness/solutions/8132066/)_

```python
from functools import lru_cache

class Solution1659_MaximizeGridHappiness_Approach1:
    def getMaxGridHappiness(self, m: int, n: int, introvertsCount: int, extrovertsCount: int) -> int:
        # To optimize, ensure n is the smaller dimension
        if n > m: m, n = n, m

        # Precompute row-internal happiness and neighbor-external interactions
        # 0: Empty, 1: Introvert, 2: Extrovert

        @lru_cache(None)
        def get_row_stats(row_tuple):
            # Returns (internal_happiness, intro_used, extro_used)
            h = 0
            intro, extro = 0, 0
            for i in range(n):
                if row_tuple[i] == 1:
                    h += 120
                    intro += 1
                    if i > 0 and row_tuple[i-1] != 0: h -= 30
                    if i < n-1 and row_tuple[i+1] != 0: h -= 30
                elif row_tuple[i] == 2:
                    h += 40
                    extro += 1
                    if i > 0 and row_tuple[i-1] != 0: h += 20
                    if i < n-1 and row_tuple[i+1] != 0: h += 20
            return h, intro, extro

        @lru_cache(None)
        def get_inter_row_score(row_up, row_down):
            # Interaction score between two adjacent rows
            score = 0
            for i in range(n):
                u, d = row_up[i], row_down[i]
                if u == 0 or d == 0: continue
                # Adjustment for both cells based on their types
                if u == 1: score -= 30
                else: score += 20
                if d == 1: score -= 30
                else: score += 20
            return score

        # All possible row configurations as tuples (3^n)
        import itertools
        possible_rows = list(itertools.product([0, 1, 2], repeat=n))

        @lru_cache(None)
        def dp(row_idx, in_rem, ex_rem, prev_row):
            if row_idx == m:
                return 0

            res = 0
            for curr_row in possible_rows:
                h_internal, i_used, e_used = get_row_stats(curr_row)
                if i_used <= in_rem and e_used <= ex_rem:
                    inter_score = get_inter_row_score(prev_row, curr_row)
                    total_gain = h_internal + inter_score
                    res = max(res, total_gain + dp(row_idx + 1, in_rem - i_used, ex_rem - e_used, curr_row))
            return res

        return dp(0, introvertsCount, extrovertsCount, (0,) * n)
```

### 🐍 Python 2: Maximize Grid Happiness — DP & State Compression Optimization for Grid Placement. — [`Solution1659_MaximizeGridHappiness_Approach2.py`](./Solution1659_MaximizeGridHappiness_Approach2.py)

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

_Explanation source: [original post](https://leetcode.com/problems/maximize-grid-happiness/solutions/8111093/)_

```python
class Solution1659_MaximizeGridHappiness_Approach2:
    def getMaxGridHappiness(self, m: int, n: int, introvertsCount: int, extrovertsCount: int) -> int:

        @cache
        def fn(prev, i, j, intro, extro): 
            """Return max grid happiness at (i, j)."""
            if i == m: return 0 # no more position
            if j == n: return fn(prev, i+1, 0, intro, extro)
            if intro == extro == 0: return 0 

            prev0 = prev[:j] + (0,) + prev[j+1:]
            ans = fn(prev0, i, j+1, intro, extro)
            if intro: 
                val = 120 
                if i and prev[j]: # neighbor from above 
                    val -= 30 
                    if prev[j] == 1: val -= 30 
                    else: val += 20 
                if j and prev[j-1]: # neighbor from left 
                    val -= 30 
                    if prev[j-1] == 1: val -= 30 
                    else: val += 20 
                prev0 = prev[:j] + (1,) + prev[j+1:]
                ans = max(ans, val + fn(prev0, i, j+1, intro-1, extro))
            if extro: 
                val = 40 
                if i and prev[j]: 
                    val += 20 
                    if prev[j] == 1: val -= 30 
                    else: val += 20 
                if j and prev[j-1]: 
                    val += 20 
                    if prev[j-1] == 1: val -= 30 
                    else: val += 20 
                prev0 = prev[:j] + (2,) + prev[j+1:]
                ans = max(ans, val + fn(prev0, i, j+1, intro, extro-1))
            return ans 

        return fn((0,)*n, 0, 0, introvertsCount, extrovertsCount)
```

### 🐍 Python 3: O(n*m*3^(min(n,m))*6*6) — [`Solution1659_MaximizeGridHappiness_Approach3.py`](./Solution1659_MaximizeGridHappiness_Approach3.py)

```python
class Solution1659_MaximizeGridHappiness_Approach3:
    def getMaxGridHappiness(self, m: int, n: int, introvertsCount: int, extrovertsCount: int) -> int:

        # 0 = NONE
        # 1 = INTRA
        # 2 = EXTRA

        pow3 = [1]
        for x in range(20):
            pow3.append(pow3[-1] * 3)

        def readTrit(mask, i):
            mask //= pow3[i]
            return mask % 3

        # shift left and clear out top bits
        def shiftLeft(mask, shifts):
            return (mask * pow3[shifts]) % pow3[n]



        @cache
        def dp(r, c, last5TritMask, extraLeft, intraLeft):
            if r == m:
                return 0

            nextR = r
            nextC = c + 1
            if nextC == n:
                nextC = 0
                nextR += 1

            # if skip
            res = dp(nextR, nextC, shiftLeft(last5TritMask, 1), extraLeft, intraLeft)

            if extraLeft:
                ifExtra = 40 + dp(nextR, nextC, shiftLeft(last5TritMask, 1) + 2, extraLeft - 1, intraLeft)
                if c != 0:
                    onLeft = readTrit(last5TritMask, 0)
                    if onLeft == 2:
                        ifExtra += 40
                    elif onLeft == 1:
                        ifExtra -= 10
                if r != 0:
                    above = readTrit(last5TritMask, n - 1)
                    if above == 2:
                        ifExtra += 40
                    elif above == 1:
                        ifExtra -= 10

                res = max(res, ifExtra)

            if intraLeft:
                ifIntra = 120 + dp(nextR, nextC, shiftLeft(last5TritMask, 1) + 1, extraLeft, intraLeft - 1)
                if c != 0:
                    onLeft = readTrit(last5TritMask, 0)
                    if onLeft == 2:
                        ifIntra -= 10
                    elif onLeft == 1:
                        ifIntra -= 60
                if r != 0:
                    above = readTrit(last5TritMask, n - 1)
                    if above == 2:
                        ifIntra -= 10
                    elif above == 1:
                        ifIntra -= 60

                res = max(res, ifIntra)

            return res

        return dp(0, 0, 0, extrovertsCount, introvertsCount)
```
