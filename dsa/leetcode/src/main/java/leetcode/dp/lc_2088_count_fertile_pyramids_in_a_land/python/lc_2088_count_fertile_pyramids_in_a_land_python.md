[← Back to Dynamic Programming](../../README.md)

# 🧩 #2088 — Count Fertile Pyramids in a Land (Python)

## 📖 Problem Statement

A farmer has a **rectangular grid** of land with `m` rows and `n` columns that can be divided into unit cells. Each cell is either **fertile** (represented by a `1`) or **barren** (represented by a `0`). All cells outside the grid are considered barren.

A **pyramidal plot** of land can be defined as a set of cells with the following criteria:

  1. The number of cells in the set has to be **greater than**`1` and all cells must be **fertile**.
  2. The **apex** of a pyramid is the **topmost** cell of the pyramid. The **height** of a pyramid is the number of rows it covers. Let `(r, c)` be the apex of the pyramid, and its height be `h`. Then, the plot comprises of cells `(i, j)` where `r <= i <= r + h - 1` **and** `c - (i - r) <= j <= c + (i - r)`.



An **inverse pyramidal plot** of land can be defined as a set of cells with similar criteria:

  1. The number of cells in the set has to be **greater than**`1` and all cells must be **fertile**.
  2. The **apex** of an inverse pyramid is the **bottommost** cell of the inverse pyramid. The **height** of an inverse pyramid is the number of rows it covers. Let `(r, c)` be the apex of the pyramid, and its height be `h`. Then, the plot comprises of cells `(i, j)` where `r - h + 1 <= i <= r` **and** `c - (r - i) <= j <= c + (r - i)`.



Some examples of valid and invalid pyramidal (and inverse pyramidal) plots are shown below. Black cells indicate fertile cells.

![](../java/images/lc_2088_count_fertile_pyramids_in_a_land_img1.png)

Given a **0-indexed** `m x n` binary matrix `grid` representing the farmland, return _the**total number** of pyramidal and inverse pyramidal plots that can be found in_ `grid`.

**Example 1:**

![](../java/images/lc_2088_count_fertile_pyramids_in_a_land_img2.jpg)
    
    
    **Input:** grid = [[0,1,1,0],[1,1,1,1]]
    **Output:** 2
    **Explanation:** The 2 possible pyramidal plots are shown in blue and red respectively.
    There are no inverse pyramidal plots in this grid. 
    Hence total number of pyramidal and inverse pyramidal plots is 2 + 0 = 2.
    

**Example 2:**

![](../java/images/lc_2088_count_fertile_pyramids_in_a_land_img3.jpg)
    
    
    **Input:** grid = [[1,1,1],[1,1,1]]
    **Output:** 2
    **Explanation:** The pyramidal plot is shown in blue, and the inverse pyramidal plot is shown in red. 
    Hence the total number of plots is 1 + 1 = 2.
    

**Example 3:**

![](../java/images/lc_2088_count_fertile_pyramids_in_a_land_img4.jpg)
    
    
    **Input:** grid = [[1,1,1,1,0],[1,1,1,1,1],[1,1,1,1,1],[0,1,0,0,1]]
    **Output:** 13
    **Explanation:** There are 7 pyramidal plots, 3 of which are shown in the 2nd and 3rd figures.
    There are 6 inverse pyramidal plots, 2 of which are shown in the last figure.
    The total number of plots is 7 + 6 = 13.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 1000`
  * `1 <= m * n <= 10^5`
  * `grid[i][j]` is either `0` or `1`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2088_CountFertilePyramidsInALand_Approach1_test.py`](../../../../../../test/python/dp/lc_2088_count_fertile_pyramids_in_a_land/Solution2088_CountFertilePyramidsInALand_Approach1_test.py) · [`Solution2088_CountFertilePyramidsInALand_Approach2_test.py`](../../../../../../test/python/dp/lc_2088_count_fertile_pyramids_in_a_land/Solution2088_CountFertilePyramidsInALand_Approach2_test.py) · [`Solution2088_CountFertilePyramidsInALand_Approach3_test.py`](../../../../../../test/python/dp/lc_2088_count_fertile_pyramids_in_a_land/Solution2088_CountFertilePyramidsInALand_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2088_CountFertilePyramidsInALand_Approach1.py`](./Solution2088_CountFertilePyramidsInALand_Approach1.py)

```python
class Solution2088_CountFertilePyramidsInALand_Approach1:
    def countPyramids(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        f = [[0] * n for _ in range(m)]
        ans = 0

        # Upright pyramids
        for i in range(m - 1, -1, -1):
            for j in range(n):
                if grid[i][j] == 0:
                    f[i][j] = -1
                elif i == m - 1 or j == 0 or j == n - 1:
                    f[i][j] = 0
                else:
                    f[i][j] = (
                        min(f[i + 1][j - 1], f[i + 1][j], f[i + 1][j + 1]) + 1
                    )
                    ans += f[i][j]

        # Inverse pyramids
        for i in range(m):
            for j in range(n):
                if grid[i][j] == 0:
                    f[i][j] = -1
                elif i == 0 or j == 0 or j == n - 1:
                    f[i][j] = 0
                else:
                    f[i][j] = (
                        min(f[i - 1][j - 1], f[i - 1][j], f[i - 1][j + 1]) + 1
                    )
                    ans += f[i][j]

        return ans
```

### 🐍 Python 2: Finite Difference Stencils & CFL Light Cones: Counting Fertile Pyramids via Wave Equation Horizons — [`Solution2088_CountFertilePyramidsInALand_Approach2.py`](./Solution2088_CountFertilePyramidsInALand_Approach2.py)

#### 📝 Explanation

**Intuition: From the 1D Wave Equation to Fertile Cones**

At first glance, **2088. Count Fertile Pyramids in a Land** looks like a 2D geometry puzzle. From a numerical analysis perspective, however, a fertile pyramid is the exact **discrete domain of dependence** (or **Courant–Friedrichs–Lewy light cone**) of an explicit finite-difference stencil solving the **1D wave equation**:

$$
\begin{aligned}
u_{tt} = c^2 u_{xx}
\end{aligned}
$$

Even though the PDE is **1D in space ($x$)**, it evolves across **1D in time** ($t$). Discretizing both coordinates onto a uniform mesh ($x_c = c\,\Delta x$, $t_r = r\,\Delta t$) produces a **2D space-time matrix** `grid[r][c]`:

- **Columns ($c$)**: 1D spatial coordinate $x$.
- **Rows ($r$):** Discrete time step $t$ (advancing downward for forward pyramids, and upward for inverse pyramids).
- **Fertile cells (`1`)**: Active computational medium where the wave equation is valid.
- **Barren cells (`0`)**: Dirichlet boundary obstacles where external reflections enter the domain.

Approximating both second derivatives with second-order central differences yields the explicit leapfrog time-stepping scheme at Courant number $C = \frac{c\,\Delta t}{\Delta x} = 1$:

$$
\begin{aligned}
u^{r+1}_c = 2u^r_c - u^{r-1}_c + C^2\left(u^r_{c-1} - 2u^r_c + u^r_{c+1}\right)
\end{aligned}
$$

Because this 3-point spatial stencil $\{c-1,\, c,\, c+1\}$ reaches 1 cell left and 1 cell right per row, a cell $(r, c)$ can evolve cleanly for $h$ steps without boundary contamination if and only if $(r-1, c-1)$, $(r-1, c)$, and $(r-1, c+1)$ each support a valid cone of height at least $h - 1$:

$$
\begin{aligned}
h_{\text{down}}[r, c] &= \text{grid}[r, c] \cdot \Big(1 + \min\big(h_{\text{down}}[r-1, c-1], \\
&\quad\; h_{\text{down}}[r-1, c],\; h_{\text{down}}[r-1, c+1]\big)\Big)
\end{aligned}
$$

Any cell achieving a cone height $h \ge 2$ serves as the apex of $h - 1$ nested fertile pyramids (heights $2, 3, \dots, h$). Running the same 3-point stencil sweep in reverse (`grid[::-1]`) captures all inverse pyramids.

**1D Space-Time Simulation: Watching the Wave Inside the Pyramid**

Running the leapfrog equation directly on `grid[r][c]` visualizes this causal cone in action, like you can see in the beginning of this post:

- **Top panel — 1D spatial profile $u(x, t)$**: A localized Gaussian pulse splits into left- and right-traveling waves at speed $C = 1$ grid cell per row. The green vertical markers track the exact causal reach $[c_{\text{apex}} - \Delta r,\; c_{\text{apex}} + \Delta r]$.
- **Bottom panel — 2D space-time grid (`grid[r][c]`)**: As the wave evolves downward row by row, its space-time footprint fills the exact dashed green fertile pyramid ($h = 37$) ending at the yellow apex. Because no signal can travel faster than 1 column per row under a 3-point stencil, the solution inside the pyramid remains completely isolated from the dark barren (0) obstacles until after the wave passes the apex.

**Dimensional Extension: From 1D Space-Time to 2D Spatial Membranes**

Lifting space from 1D ($x$) to a **2D spatial membrane $(x, y)$** turns the PDE into the 2D wave equation:

$$
\begin{aligned}
u_{tt} = c^2 (u_{xx} + u_{yy})
\end{aligned}
$$

Here, the 2D binary grid represents a spatial domain (`1` = active medium, `0` = rigid obstacle) evolving forward in a third dimension ($t$). Applying the exact same `min`-stencil DP recurrence across the 2D grid computes the safe time horizon $T_{\max}(r, c)$ before boundary reflections from `0`-cells reach $(r, c)$—and reveals how stencil geometry governs the shape of the domain of dependence:
1. **5-Point Laplacian Stencil (von Neumann neighborhood: N, S, E, W)**:

$$
\begin{aligned}
\nabla^2_5 u_{i,j} \approx \frac{u_{i+1,j} + u_{i-1,j} + u_{i,j+1} + u_{i,j-1} - 4u_{i,j}}{\Delta x^2}
\end{aligned}
$$

   Because information only couples along orthogonal axes per step, the safe horizon forms an $L_1$ diamond ($C_{\max} = 1/\sqrt{2}$).

2. **9-Point Isotropic Laplacian Stencil (Mehrstellen / Moore neighborhood)**:
$$
\begin{aligned}
\nabla^2_9 u_{i,j} &\approx \frac{1}{6\,\Delta x^2}\Big[4(u_{i+1,j} + u_{i-1,j} + u_{i,j+1} + u_{i,j-1}) \\
&\quad + (u_{i+1,j+1} + u_{i+1,j-1} + u_{i-1,j+1} + u_{i-1,j-1}) - 20u_{i,j}\Big]
\end{aligned}
$$

   Including diagonal neighbors widens the causal reach into an $L_\infty$ square ($C_{\max} = 1$), yielding a larger safe horizon around diagonal obstacles while suppressing numerical dispersion anisotropy.

- **Green dashed contour ($t \le T_{\max}$)**: Tracks the DP-computed causal envelope ($L_1$ diamond on the left, $L_\infty$ square on the right). Zero wave energy exists outside this boundary before $t = T_{\max}$.
- **Red dashed contour ($t > T_{\max}$)**: Once the expanding contour touches the first barren (0) obstacle at $t = T_{\max}$, boundary reflections enter the fertile interior and interfere with the free-space wave.
- **Grid dispersion anisotropy**: Comparing the two panels side-by-side also shows why stencil choice matters numerically—the 5-point stencil propagates slightly faster along grid axes than diagonals (creating a subtle rounded-diamond wavefront), whereas the isotropic 9-point stencil preserves circular symmetry.

**Complexity**

- **Time complexity**: $\mathcal{O}(R \cdot C)$ — two single-pass row sweeps over the $R \times C$ grid using vectorized NumPy horizontal minimum reductions.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- **Space complexity**: $\mathcal{O}(C)$ — only two 1D row buffers (dp and next_dp) of width $C$ are allocated during each pass.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-fertile-pyramids-in-a-land/solutions/8646387/)_

```python
from typing import List
import numpy as np

class Solution2088_CountFertilePyramidsInALand_Approach2:
    def countPyramids(self, grid: list[list[int]]) -> int:
        arr = np.asarray(grid, dtype=np.int32)
        if arr.shape[0] < 2 or arr.shape[1] < 3:
            return 0

        def count_cones(mask: np.ndarray) -> int:
            rows, cols = mask.shape
            # dp[c] tracks the max height of a valid causal cone ending at column c
            dp = mask[0].copy()
            total = 0

            for r in range(1, rows):
                # 3-point spatial stencil: {c-1, c, c+1} from previous row
                left = dp[:-2]
                center = dp[1:-1]
                right = dp[2:]

                interior_min = np.minimum(np.minimum(left, center), right)

                next_dp = np.zeros(cols, dtype=np.int32)
                # Boundary columns (c=0 and c=cols-1) cannot expand symmetrically
                next_dp[0] = mask[r, 0]
                next_dp[-1] = mask[r, -1]
                # Interior columns advance the stencil horizon where mask[r, 1:-1] == 1
                next_dp[1:-1] = mask[r, 1:-1] * (1 + interior_min)

                dp = next_dp
                # A cone of height h >= 2 yields (h - 1) nested pyramids
                total += int(np.sum(np.maximum(dp - 1, 0)))

            return total

        forward_cones = count_cones(arr)
        inverse_cones = count_cones(arr[::-1])
        return forward_cones + inverse_cones
```

### 🐍 Python 3: ✅ A Pyramid Scheme That Works | DP | Bitmasks | Beats 100% — [`Solution2088_CountFertilePyramidsInALand_Approach3.py`](./Solution2088_CountFertilePyramidsInALand_Approach3.py)

#### 📝 Explanation

**Count Without Looking at Every Pyramid**

Let's count only the pyramids that point down first: the apex is the lowest cell and they get wider upwards.

**One number per cell**
For every cell ask: how tall is the tallest pyramid with its apex here? A barren cell gets 0, a lonely fertile cell gets 1.

If the tallest one has height 3, then height 2 fits too, because it sits inside. Height 1 is a single cell and is not a pyramid. So a cell with height  is the apex of  pyramids, and all we need is the height of every cell.

**How a pyramid is built**
Take a pyramid of height 3 and remove its apex :

What is left is three pyramids of height 2, standing on the three cells right above the apex. So the tallest pyramid at a cell is limited by the weakest of these three cells:

Here  starts as a copy of the row, so a fertile cell already holds 1. And  is exactly , the number of pyramids with the apex in this cell.

**Example**

The cells of the second row give 1 + 1 + 1 pyramids, the cells of the third row give 1 + 2 + 1. Together 7.

**Borders**
A cell in the first or the last column has nothing on one side above it, so it can't be an apex of anything taller than 1. The loop skips these two columns.

**The other direction**
Pyramids that point up are the same picture in a mirror. Flip the grid upside down and count again.

**Complexity**

$$O(mn)$$ Time and $$O(m + n)$$ Space

-----

**Bonus: Bitmasks | Beats 100%**

The same rule, but asked as yes or no, and for all the cells at once.

**The grid as one number**
Every cell is one bit. The rows are written one after another with a 0 between them:

Now a shift by 1 moves the whole picture one column, and a shift by  (the row and its separator) moves it one row.

**One height in a few operations**
Move the apexes one row down, so every cell sees what was above it. Then take this picture three times: shifted left, as it is, shifted right. A cell survives if all three and the land itself have a 1 there.

Six bits survive: six pyramids of height 2. In the next round they are the new :

One bit survives: the pyramid of height 3. After that nothing is left. 6 + 1 = 7, the same as before.

**Why the 0 between the rows**
Without it a shift by one column would push the last cell of a row into the first cell of the next row. With it, everything that leaves a row lands on the separator, where the land has a 0.

**Complexity**

$$O(h \cdot mn / 64)$$ Time and $$O(mn)$$ Space, where $$h$$ is the height of the tallest pyramid: every round is a few operations on a number of $$mn$$ bits.

_Explanation source: [original post](https://leetcode.com/problems/count-fertile-pyramids-in-a-land/solutions/8646263/)_

```python
class Solution2088_CountFertilePyramidsInALand_Approach3:
    def countPyramids(self, grid: list[list[int]]) -> int:
        def count(G: list[list[int]]) -> int:
            ans, prv = 0, [0] * len(G[0])
            for row in G:
                cur = row[:]
                for c in range(1, len(row) - 1):
                    if row[c]:
                        above = min(prv[c - 1], prv[c], prv[c + 1])
                        cur[c] += above
                        ans += above
                prv = cur

            return ans

        return count(grid) + count(grid[::-1])
```
