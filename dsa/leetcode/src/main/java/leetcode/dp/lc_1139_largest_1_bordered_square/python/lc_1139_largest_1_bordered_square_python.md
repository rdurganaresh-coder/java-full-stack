[← Back to Dynamic Programming](../../README.md)

# 🧩 #1139 — Largest 1-Bordered Square (Python)

## 📖 Problem Statement

Given a 2D `grid` of `0`s and `1`s, return the number of elements in the largest **square** subgrid that has all `1`s on its **border** , or `0` if such a subgrid doesn't exist in the `grid`.

**Example 1:**
    
    

    **Input:** grid = [[1,1,1],[1,0,1],[1,1,1]]

    **Output:** 9

    

**Example 2:**
    
    

    **Input:** grid = [[1,1,0,0]]

    **Output:** 1

    

**Constraints:**

  * `1 <= grid.length <= 100`
  * `1 <= grid[0].length <= 100`
  * `grid[i][j]` is `0` or `1`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1139_Largest1BorderedSquare_Approach1_test.py`](../../../../../../test/python/dp/lc_1139_largest_1_bordered_square/Solution1139_Largest1BorderedSquare_Approach1_test.py) · [`Solution1139_Largest1BorderedSquare_Approach2_test.py`](../../../../../../test/python/dp/lc_1139_largest_1_bordered_square/Solution1139_Largest1BorderedSquare_Approach2_test.py)

### 🐍 Python 1: ✅ Five Simple Lines of Code — [`Solution1139_Largest1BorderedSquare_Approach1.py`](./Solution1139_Largest1BorderedSquare_Approach1.py)

#### 📝 Explanation

(Disclaimer: it is not an example to follow in a real project - it is written for fun and training)

_Explanation source: [original post](https://leetcode.com/problems/largest-1-bordered-square/solutions/8337988/)_

```python
class Solution1139_Largest1BorderedSquare_Approach1:
    def largest1BorderedSquare(self, g: List[List[int]]) -> int:
        f = lambda g:[[*accumulate(r,lambda q,v:v*-~q)] for r in g]
        h,v = f(g),[*zip(*f(zip(*g)))]
        return max((size for i,j in product(range(len(g)),range(len(g[0])))
            for size in range(1,min(h[i][j],v[i][j])+1)
                if h[i-size+1][j]>=size<=v[i][j-size+1]),default=0)**2
```

### 🐍 Python 2: Python3 | Dynamic Programming  Solution🔥🔥🔥 — [`Solution1139_Largest1BorderedSquare_Approach2.py`](./Solution1139_Largest1BorderedSquare_Approach2.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I solved this problem with a dynamic programming approach.

To figure out whether a square is valid, we need to check the right and down direction, then we look at all squares within the perimeter, and if they're 1 then we have a square that is valid.

We start by building two separate grids that notes how many ones are to the right and down of `(i, j)`.

Then we fill them out based on whether the current position `(i, j)` is 1 in the grid. If it is, we can update both `right[i][j]` and `down[i][j]`.

Afterwards, we just need to iterate again, and for the longest possible side which is measured based on the minimum of `right[i][j]` and `down[i][j]`, if all squares in the perimeter are ones, we update `res` accordingly and break.

We return res squared in the end.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(m * n * min(m, n))$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(m * n)$$

**PLEASE UPVOTE IF THIS WAS HELPFUL!!!**

_Explanation source: [original post](https://leetcode.com/problems/largest-1-bordered-square/solutions/7819749/)_

```python
class Solution1139_Largest1BorderedSquare_Approach2:
    def largest1BorderedSquare(self, grid: list[list[int]]) -> int:
        m, n = len(grid), len(grid[0])
        right = [[0] * n for _ in range(m)]
        down = [[0] * n for _ in range(m)]

        for i in range(m-1, -1, -1):
            for j in range(n-1, -1, -1):
                if grid[i][j]:
                    right[i][j] = 1 + (right[i][j+1] if j+1 < n else 0)
                    down[i][j] = 1 + (down[i+1][j] if i+1 < m else 0)

        res = 0
        for i in range(m):
            for j in range(n):
                for s in range(min(right[i][j], down[i][j]), res, -1):
                    if right[i+s-1][j] >= s and down[i][j+s-1] >= s:
                        res = max(res, s)
                        break
        return res * res
```
