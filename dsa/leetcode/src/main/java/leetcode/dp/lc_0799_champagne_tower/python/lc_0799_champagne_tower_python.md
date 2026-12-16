[← Back to Dynamic Programming](../../README.md)

# 🧩 #799 — Champagne Tower (Python)

## 📖 Problem Statement

We stack glasses in a pyramid, where the **first** row has `1` glass, the **second** row has `2` glasses, and so on until the 100^th row. Each glass holds one cup of champagne.

Then, some champagne is poured into the first glass at the top. When the topmost glass is full, any excess liquid poured will fall equally to the glass immediately to the left and right of it. When those glasses become full, any excess champagne will fall equally to the left and right of those glasses, and so on. (A glass at the bottom row has its excess champagne fall on the floor.)

For example, after one cup of champagne is poured, the top most glass is full. After two cups of champagne are poured, the two glasses on the second row are half full. After three cups of champagne are poured, those two cups become full - there are 3 full glasses total now. After four cups of champagne are poured, the third row has the middle glass half full, and the two outside glasses are a quarter full, as pictured below.

![](../java/images/lc_0799_champagne_tower_img1.png)

Now after pouring some non-negative integer cups of champagne, return how full the `j^th` glass in the `i^th` row is (both `i` and `j` are 0-indexed.)

**Example 1:**
    
    
    **Input:** poured = 1, query_row = 1, query_glass = 1
    **Output:** 0.00000
    **Explanation:** We poured 1 cup of champange to the top glass of the tower (which is indexed as (0, 0)). There will be no excess liquid so all the glasses under the top glass will remain empty.
    

**Example 2:**
    
    
    **Input:** poured = 2, query_row = 1, query_glass = 1
    **Output:** 0.50000
    **Explanation:** We poured 2 cups of champange to the top glass of the tower (which is indexed as (0, 0)). There is one cup of excess liquid. The glass indexed as (1, 0) and the glass indexed as (1, 1) will share the excess liquid equally, and each will get half cup of champange.
    

**Example 3:**
    
    
    **Input:** poured = 100000009, query_row = 33, query_glass = 17
    **Output:** 1.00000
    

**Constraints:**

  * `0 <= poured <= 10^9`
  * `0 <= query_glass <= query_row < 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0799_ChampagneTower_Approach1_test.py`](../../../../../../test/python/dp/lc_0799_champagne_tower/Solution0799_ChampagneTower_Approach1_test.py) · [`Solution0799_ChampagneTower_Approach2_test.py`](../../../../../../test/python/dp/lc_0799_champagne_tower/Solution0799_ChampagneTower_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0799_ChampagneTower_Approach1.py`](./Solution0799_ChampagneTower_Approach1.py)

```python
class Solution0799_ChampagneTower_Approach1(object):
    def champagneTower(self, poured, query_row, query_glass):
        A = [[0] * k for k in xrange(1, 102)]
        A[0][0] = poured
        for r in xrange(query_row + 1):
            for c in xrange(r+1):
                q = (A[r][c] - 1.0) / 2.0
                if q > 0:
                    A[r+1][c] += q
                    A[r+1][c+1] += q

        return min(1, A[query_row][query_glass])
```

### 🐍 Python 2: Row-by-Row DP | Simulation | Beats 100% in both — [`Solution0799_ChampagneTower_Approach2.py`](./Solution0799_ChampagneTower_Approach2.py)

#### 📝 Explanation

**Intuition**

The problem asks us to calculate how much liquid ends up in a specific glass in a pyramid. This mimics a physical simulation.
Imagine the champagne flowing:
1. **Overflow Logic**: A glass can hold exactly 1 cup. If we pour more than 1 cup into it, the glass stays full (1 cup), and the **excess** liquid spills over.
2. **Distribution**: The problem states the excess falls "equally to the left and right" of the glasses below. This means if a glass at row $r$, index $c$ has an excess of $X$, then $0.5X$ flows to glass $(r+1, c)$ and $0.5X$ flows to glass $(r+1, c+1)$.
3. **Recursive/Iterative Flow**: We don't need to trace every drop individually. Instead, we can process the tower **row by row**. We know exactly how much liquid poured into the top glass. We calculate its overflow, distribute it to the second row, and then move our attention to the second row to repeat the process for the third row, and so on.

This structure is identical to **Pascal's Triangle**, but instead of adding numbers to get the value below, we are splitting the "overflow" of numbers.

---

**Approach**

We use a **2D array** (or a list of lists) to represent the tower. `A[r][c]` will store the total amount of champagne that flows into the glass at row `r` and index `c`.
1. **Initialization**: Create a 2D table `A[102][102]` filled with zeros. Initialize the top glass `A[0][0]` with the total `poured` amount.
2. **Simulation Loop**: Iterate through the rows from $0$ up to `query_row`.
3. Process Glass: For each glass `c` in the current row `r`:
    * If `A[r][c]` > 1 (it has overflow):
        * Calculate the excess: `excess = (A[r][c] - 1) / 2.0`.
        * Add this excess to the bottom-left neighbor: `A[r+1][c] += excess`.
        * Add this excess to the bottom-right neighbor: `A[r+1][c+1] += excess`.
        * (Optional conceptually, but for the answer: The liquid remaining in the current glass is effectively `1`).
4. **Result**: After processing all rows up to `query_row`, the answer for the specific glass is the value in `A[query_row][query_glass]`. Note that this value might be greater than 1 (if we didn't cap it during the loop), so we return `min(1, value)`.

**Complexity**

- Time Complexity: $O(R^2)$, where R is `query_row`.
    - We process each glass in the pyramid up to the target row once. Since $R \le 99$, this is at most $\approx 5000$ operations, which is extremely fast.
- Space Complexity: $O(R^2)$ for the 2D array.
    - This can be optimized to $O(R)$ using a 1D rolling array, but the 2D approach is clearer and fits within memory limits easily.

---

---

_Explanation source: [original post](https://leetcode.com/problems/champagne-tower/solutions/7577340/)_

```python
class Solution0799_ChampagneTower_Approach2:
    def champagneTower(self, poured: int, query_row: int, query_glass: int) -> float:
        tower = [[0] * 102 for _ in range(102)]
        tower[0][0] = poured

        for r in range(query_row + 1):
            for c in range(r + 1):
                if tower[r][c] > 1:
                    excess = (tower[r][c] - 1.0) / 2.0
                    tower[r][c] = 1
                    tower[r+1][c] += excess
                    tower[r+1][c+1] += excess

        return tower[query_row][query_glass]
```
