[← Back to Dynamic Programming](../../README.md)

# 🧩 #764 — Largest Plus Sign (Python)

## 📖 Problem Statement

You are given an integer `n`. You have an `n x n` binary grid `grid` with all values initially `1`'s except for some indices given in the array `mines`. The `i^th` element of the array `mines` is defined as `mines[i] = [x_i, y_i]` where `grid[x_i][y_i] == 0`.

Return _the order of the largest**axis-aligned** plus sign of _1 _'s contained in_`grid`. If there is none, return `0`.

An **axis-aligned plus sign** of `1`'s of order `k` has some center `grid[r][c] == 1` along with four arms of length `k - 1` going up, down, left, and right, and made of `1`'s. Note that there could be `0`'s or `1`'s beyond the arms of the plus sign, only the relevant area of the plus sign is checked for `1`'s.

**Example 1:**

![](../java/images/lc_0764_largest_plus_sign_img1.jpg)
    
    
    **Input:** n = 5, mines = [[4,2]]
    **Output:** 2
    **Explanation:** In the above grid, the largest plus sign can only be of order 2. One of them is shown.
    

**Example 2:**

![](../java/images/lc_0764_largest_plus_sign_img2.jpg)
    
    
    **Input:** n = 1, mines = [[0,0]]
    **Output:** 0
    **Explanation:** There is no plus sign, so return 0.
    

**Constraints:**

  * `1 <= n <= 500`
  * `1 <= mines.length <= 5000`
  * `0 <= x_i, y_i < n`
  * All the pairs `(x_i, y_i)` are **unique**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0764_LargestPlusSign_Approach1_test.py`](../../../../../../test/python/dp/lc_0764_largest_plus_sign/Solution0764_LargestPlusSign_Approach1_test.py) · [`Solution0764_LargestPlusSign_Approach2_test.py`](../../../../../../test/python/dp/lc_0764_largest_plus_sign/Solution0764_LargestPlusSign_Approach2_test.py) · [`Solution0764_LargestPlusSign_Approach3_test.py`](../../../../../../test/python/dp/lc_0764_largest_plus_sign/Solution0764_LargestPlusSign_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0764_LargestPlusSign_Approach1.py`](./Solution0764_LargestPlusSign_Approach1.py)

```python
class Solution0764_LargestPlusSign_Approach1(object):
    def orderOfLargestPlusSign(self, N, mines):
        banned = {tuple(mine) for mine in mines}
        ans = 0
        for r in xrange(N):
            for c in xrange(N):
                k = 0
                while (k <= r < N-k and k <= c < N-k and
                        (r-k, c) not in banned and
                        (r+k, c) not in banned and
                        (r, c-k) not in banned and
                        (r, c+k) not in banned):
                    k += 1
                ans = max(ans, k)
        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0764_LargestPlusSign_Approach2.py`](./Solution0764_LargestPlusSign_Approach2.py)

```python
class Solution0764_LargestPlusSign_Approach2(object):
    def orderOfLargestPlusSign(self, N, mines):
        banned = {tuple(mine) for mine in mines}
        dp = [[0] * N for _ in xrange(N)]
        ans = 0

        for r in xrange(N):
            count = 0
            for c in xrange(N):
                count = 0 if (r,c) in banned else count+1
                dp[r][c] = count

            count = 0
            for c in xrange(N-1, -1, -1):
                count = 0 if (r,c) in banned else count+1
                if count < dp[r][c]: dp[r][c] = count

        for c in xrange(N):
            count = 0
            for r in xrange(N):
                count = 0 if (r,c) in banned else count+1
                if count < dp[r][c]: dp[r][c] = count

            count = 0
            for r in xrange(N-1, -1, -1):
                count = 0 if (r, c) in banned else count+1
                if count < dp[r][c]: dp[r][c] = count
                if dp[r][c] > ans: ans = dp[r][c]

        return ans
```

### 🐍 Python 3: Optimal DP Solution Explained 🔥 → Beats 95% — [`Solution0764_LargestPlusSign_Approach3.py`](./Solution0764_LargestPlusSign_Approach3.py)

#### 📝 Explanation

**Intuition**

We want to find the **largest plus sign** that can be formed in an `n x n` grid, where:
- a plus sign consists of a center cell and four arms (up, down, left, right),
- all cells involved must be `1` (i.e., **not a mine**),
- the **order** of a plus sign is the minimum arm length among the four directions (including the center).

Key observations:
- A cell can be the center of a plus sign only if we know **how far we can extend in all four directions** before hitting a mine.
- The limiting factor for a plus sign centered at a cell is the **shortest arm** among the four directions.
- Instead of checking every possible plus explicitly, we can **precompute directional streaks of valid cells**.

This turns the problem into computing minimum directional distances for each cell.

---

**Approach**

**1. Mark blocked cells**

- Store all mine positions in a set for constant-time lookup.
- Initialize a DP grid where each cell will store the **minimum arm length** possible at that cell.

**2. Process rows (left → right and right → left)**

For each row:
- Sweep from left to right:
  - Count consecutive non-mine cells.
  - Store the count in `dp[r][c]`.
- Sweep from right to left:
  - Recompute consecutive counts.
  - Update `dp[r][c]` to the **minimum** of current value and this count.

After this step, `dp[r][c]` represents the maximum horizontal arm length at that cell.

**3. Process columns (top → bottom and bottom → top)**

For each column:
- Sweep from top to bottom:
  - Count consecutive non-mine cells.
  - Update `dp[r][c]` with the minimum.
- Sweep from bottom to top:
  - Recompute counts.
  - Update `dp[r][c]` again with the minimum.
  - Track the maximum value seen so far as the answer.

After this step, `dp[r][c]` represents the **largest possible plus sign order centered at that cell**.

---

**Complexity**

- **Time complexity:** $O(n^2)$
  - Four linear sweeps over the grid (rows and columns).

- **Space complexity:** $O(n^2)$
  - DP grid to store intermediate arm lengths.

---

_Explanation source: [original post](https://leetcode.com/problems/largest-plus-sign/solutions/7499882/)_

```python
class Solution0764_LargestPlusSign_Approach3:
    def orderOfLargestPlusSign(self, n: int, mines: List[List[int]]) -> int:
        banned = {tuple(mine) for mine in mines}
        dp = [[0] * n for _ in range(n)]
        ans = 0

        for r in range(n):
            count = 0
            for c in range(n):
                count = 0 if (r, c) in banned else count + 1
                dp[r][c] = count
            count = 0
            for c in range(n - 1, -1, -1):
                count = 0 if (r, c) in banned else count + 1
                if count < dp[r][c]:
                    dp[r][c] = count

        for c in range(n):
            count = 0
            for r in range(n):
                count = 0 if (r, c) in banned else count + 1
                if count < dp[r][c]:
                    dp[r][c] = count
            count = 0
            for r in range(n - 1, -1, -1):
                count = 0 if (r, c) in banned else count + 1
                if count < dp[r][c]:
                    dp[r][c] = count
                if dp[r][c] > ans:
                    ans = dp[r][c] 
        return ans
```
