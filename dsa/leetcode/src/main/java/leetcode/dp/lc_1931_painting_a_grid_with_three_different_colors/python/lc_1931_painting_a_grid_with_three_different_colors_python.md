[← Back to Dynamic Programming](../../README.md)

# 🧩 #1931 — Painting a Grid With Three Different Colors (Python)

## 📖 Problem Statement

You are given two integers `m` and `n`. Consider an `m x n` grid where each cell is initially white. You can paint each cell **red** , **green** , or **blue**. All cells **must** be painted.

Return _the number of ways to color the grid with**no two adjacent cells having the same color**_. Since the answer can be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

![](../java/images/lc_1931_painting_a_grid_with_three_different_colors_img1.png)
    
    
    **Input:** m = 1, n = 1
    **Output:** 3
    **Explanation:** The three possible colorings are shown in the image above.
    

**Example 2:**

![](../java/images/lc_1931_painting_a_grid_with_three_different_colors_img2.png)
    
    
    **Input:** m = 1, n = 2
    **Output:** 6
    **Explanation:** The six possible colorings are shown in the image above.
    

**Example 3:**
    
    
    **Input:** m = 5, n = 5
    **Output:** 580986
    

**Constraints:**

  * `1 <= m <= 5`
  * `1 <= n <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1931_PaintingAGridWithThreeDifferentColors_Approach1_test.py`](../../../../../../test/python/dp/lc_1931_painting_a_grid_with_three_different_colors/Solution1931_PaintingAGridWithThreeDifferentColors_Approach1_test.py) · [`Solution1931_PaintingAGridWithThreeDifferentColors_Approach2_test.py`](../../../../../../test/python/dp/lc_1931_painting_a_grid_with_three_different_colors/Solution1931_PaintingAGridWithThreeDifferentColors_Approach2_test.py) · [`Solution1931_PaintingAGridWithThreeDifferentColors_Approach3_test.py`](../../../../../../test/python/dp/lc_1931_painting_a_grid_with_three_different_colors/Solution1931_PaintingAGridWithThreeDifferentColors_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1931_PaintingAGridWithThreeDifferentColors_Approach1.py`](./Solution1931_PaintingAGridWithThreeDifferentColors_Approach1.py)

```python
class Solution1931_PaintingAGridWithThreeDifferentColors_Approach1:
    def colorTheGrid(self, m: int, n: int) -> int:
        mod = 10**9 + 7
        # Hash mapping stores all valid coloration schemes for a single row that meet the requirements
        # The key represents mask, and the value represents the ternary string of mask (stored as a list)
        valid = dict()

        # Enumerate masks that meet the requirements within the range [0, 3^m)
        for mask in range(3**m):
            color = list()
            mm = mask
            for i in range(m):
                color.append(mm % 3)
                mm //= 3
            if any(color[i] == color[i + 1] for i in range(m - 1)):
                continue
            valid[mask] = color

        # Preprocess all (mask1, mask2) binary tuples, satisfying mask1 and mask2 When adjacent rows, the colors of the two cells in the same column are different
        adjacent = defaultdict(list)
        for mask1, color1 in valid.items():
            for mask2, color2 in valid.items():
                if not any(x == y for x, y in zip(color1, color2)):
                    adjacent[mask1].append(mask2)

        f = [int(mask in valid) for mask in range(3**m)]
        for i in range(1, n):
            g = [0] * (3**m)
            for mask2 in valid.keys():
                for mask1 in adjacent[mask2]:
                    g[mask2] += f[mask1]
                    if g[mask2] >= mod:
                        g[mask2] -= mod
            f = g

        return sum(f) % mod
```

### 🐍 Python 2: ✅ Three Simple Lines of Code — [`Solution1931_PaintingAGridWithThreeDifferentColors_Approach2.py`](./Solution1931_PaintingAGridWithThreeDifferentColors_Approach2.py)

#### 📝 Explanation

(Disclaimer: this is not an example to follow in a real project - it is written for fun and training mostly)

**Code #1.1 - Shortcoded Golf**

**Code #1.2 - Unwrapped**

_Explanation source: [original post](https://leetcode.com/problems/painting-a-grid-with-three-different-colors/solutions/6756036/)_

```python
class Solution1931_PaintingAGridWithThreeDifferentColors_Approach2:
    def colorTheGrid(self, m: int, n: int) -> int:
        g = cache(lambda prev:(gg:=lambda i,cur:i==m and [cur] or sum((gg(i+1,cur+cand) 
            for cand in 'rgb' if prev[i]!=cand and (i==0 or cur[-1]!=cand)),[]))(0,''))

        return (f:=cache(lambda j,prev:j==n or sum(f(j+1,cur) for cur in g(prev))%(10**9+7)))(0,'_'*m)
```

### 🐍 Python 3: Python 3 || Linear Transformations  || T/S: 93% / 96% — [`Solution1931_PaintingAGridWithThreeDifferentColors_Approach3.py`](./Solution1931_PaintingAGridWithThreeDifferentColors_Approach3.py)

#### 📝 Explanation

[https://leetcode.com/problems/painting-a-grid-with-three-different-colors/submissions/1636855194/](https://leetcode.com/problems/painting-a-grid-with-three-different-colors/submissions/1636855194/)

I could be wrong, but I think that time complexity is *O*(*N*) and space complexity is *O*(1), in which *N* ~ `n`.

_Explanation source: [original post](https://leetcode.com/problems/painting-a-grid-with-three-different-colors/solutions/5643593/)_

```python
class Solution1931_PaintingAGridWithThreeDifferentColors_Approach3:
    def colorTheGrid(self, m: int, n: int, mod = 1_000_000_007) -> int:

        if m == 1:
            return 3*pow(2, n-1, mod) %mod

        if m == 2:
            return 2*pow(3, n, mod) %mod

        if m == 3:
            x0, x1 = 0, 3

            for _ in range(n):
                x0, x1 = ((3*x0 + 2*x1) %mod, 
                          (2*x0 + 2*x1) %mod)

            return (x0+x1) %mod   

        if m == 4:
            x0, x1, x2 = 0, 2, 2

            for _ in range(n):
                x0, x1, x2 = ((3*x0 + 2*x1 +   x2) %mod,
                              (4*x0 + 4*x1 + 2*x2) %mod,
                              (  x0 +   x1 + 2*x2) %mod)

            return (x0+ x1 + x2) %mod

        if m == 5:
            (x0, x1, x2, x3, x4, x5, x6, x7) = (0, 0, 0, 0, 3, 0, 3, 0)

            for _ in range(n):

                (x0, x1, x2, x3, x4, x5, x6, x7) = (

                    (3*x0 + 2*x1 + 2*x2 +   x3 +          x5 + 2*x6 + 2*x7) %mod,
                    (2*x0 + 2*x1 + 2*x2 +   x3 +   x4 +   x5 +   x6 +   x7) %mod,
                    (2*x0 + 2*x1 + 2*x2 +   x3 +          x5 + 2*x6 + 2*x7) %mod,
                    (1*x0 + 1*x1 + 1*x2 + 2*x3 +   x4 +   x5 +   x6 +   x7) %mod,
                    (     + 1*x1 +      +   x3 + 2*x4 +   x5 +          x7) %mod,
                    (1*x0 + 1*x1 + 1*x2 +   x3 +   x4 + 2*x5 +   x6 +   x7) %mod,
                    (2*x0 + 1*x1 + 2*x2 +   x3 +          x5 + 2*x6 +   x7) %mod,
                    (2*x0 + 1*x1 + 2*x2 +   x3 +   x4 +   x5 +   x6 + 2*x7) %mod )

            return (x0 + x1 + x2 + x3 + x4 + x5 + x6 + x7) %mod
```
