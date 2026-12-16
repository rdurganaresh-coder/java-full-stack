[← Back to Matrices & Grids](../../README.md)

# 🧩 #1210 — Minimum Moves to Reach Target with Rotations (Python)

## 📖 Problem Statement

In an `n*n` grid, there is a snake that spans 2 cells and starts moving from the top left corner at `(0, 0)` and `(0, 1)`. The grid has empty cells represented by zeros and blocked cells represented by ones. The snake wants to reach the lower right corner at `(n-1, n-2)` and `(n-1, n-1)`.

In one move the snake can:

  * Move one cell to the right if there are no blocked cells there. This move keeps the horizontal/vertical position of the snake as it is.
  * Move down one cell if there are no blocked cells there. This move keeps the horizontal/vertical position of the snake as it is.
  * Rotate clockwise if it's in a horizontal position and the two cells under it are both empty. In that case the snake moves from `(r, c)` and `(r, c+1)` to `(r, c)` and `(r+1, c)`.  
![](../java/images/lc_1210_minimum_moves_to_reach_target_with_rotations_img1.png)
  * Rotate counterclockwise if it's in a vertical position and the two cells to its right are both empty. In that case the snake moves from `(r, c)` and `(r+1, c)` to `(r, c)` and `(r, c+1)`.  
![](../java/images/lc_1210_minimum_moves_to_reach_target_with_rotations_img2.png)



Return the minimum number of moves to reach the target.

If there is no way to reach the target, return `-1`.

**Example 1:**

**![](../java/images/lc_1210_minimum_moves_to_reach_target_with_rotations_img3.png)**
    
    
    **Input:** grid = [[0,0,0,0,0,1],
                   [1,1,0,0,1,0],
                   [0,0,0,0,1,1],
                   [0,0,1,0,1,0],
                   [0,1,1,0,0,0],
                   [0,1,1,0,0,0]]
    **Output:** 11
    **Explanation:** One possible solution is [right, right, rotate clockwise, right, down, down, down, down, rotate counterclockwise, right, down].
    

**Example 2:**
    
    
    **Input:** grid = [[0,0,1,1,1,1],
                   [0,0,0,0,1,1],
                   [1,1,0,0,0,1],
                   [1,1,1,0,0,1],
                   [1,1,1,0,0,1],
                   [1,1,1,0,0,0]]
    **Output:** 9
    

**Constraints:**

  * `2 <= n <= 100`
  * `0 <= grid[i][j] <= 1`
  * It is guaranteed that the snake starts at empty cells.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1210_MinimumMovesToReachTargetWithRotations_test.py`](../../../../../../test/python/matrix/lc_1210_minimum_moves_to_reach_target_with_rotations/Solution1210_MinimumMovesToReachTargetWithRotations_test.py)

### 🐍 Python 1: 🚀 72% Efficiency | Rigid Body Dynamics in 3D Configuration Space — [`Solution1210_MinimumMovesToReachTargetWithRotations.py`](./Solution1210_MinimumMovesToReachTargetWithRotations.py)

#### 📝 Explanation

**The Philosophy: Configuration Space (C-Space)**

Instead of viewing this as a snake moving on a 2D grid, we view it as a **Point Robot** moving through a **3D Manifold** $(r, c, \theta)$.
- $r, c$: The anchor coordinate (the "head" or "pivot").
- $\theta$: The orientation (0 for horizontal, 1 for vertical).
This transformation allows us to treat "Rotation" not as a complex geometric change, but as a simple **State Transition** along the $\theta$-axis.

**The Strategy: The 2x2 "Potential" Filter**

The snake's ability to rotate is governed by a **Local 2x2 Scalar Field**. If the sum of the $2 \times 2$ sub-matrix anchored at $(r, c)$ is zero, the "Potential" is low enough to allow a transition between $\theta=0$ and $\theta=1$. This is a **Numerical Bypass** for collision logic.

**The special sauce of this solution**

- **C-Space Mapping**: We simplified a "Snake" into a "Coordinate" in a higher-dimensional space.
- **Privacy-Aware Search**: We only evaluate the grid cells that interact with the snake’s **Rigid Body Mask**. This limits the exposure of the "Black Box" grid data.
- **Efficiency**: The 74% memory efficiency comes from using a **Sparse Visited Map** (the `visited` set) rather than a pre-allocated 3D array.

**Complexity Analysis**

- **Time**: $O(N^2)$ — In the worst case, we visit every point in the 3D C-Space ($N \times N \times 2$).
- **Space**: $O(N^2)$ for the visited set.

_Explanation source: [original post](https://leetcode.com/problems/minimum-moves-to-reach-target-with-rotations/solutions/7676334/)_

```python
from collections import deque

class Solution1210_MinimumMovesToReachTargetWithRotations:
    def minimumMoves(self, grid: List[List[int]]) -> int:
        n = len(grid)
        # State: (r, c, orientation) where 0 is horizontal, 1 is vertical
        # Start: (0, 0, 0) -> Target: (n-1, n-2, 0)
        start = (0, 0, 0)
        target = (n - 1, n - 2, 0)

        queue = deque([(start, 0)])
        # Use a 3D Tensor/Matrix for the Visited Field (The 'Redacted' Space)
        visited = {start}

        while queue:
            (r, c, o), dist = queue.popleft()

            if (r, c, o) == target:
                return dist

            # 1. Translation: Move Right/Down
            if o == 0: # Horizontal
                # Move Right
                if c + 2 < n and grid[r][c + 2] == 0:
                    if (r, c + 1, 0) not in visited:
                        visited.add((r, c + 1, 0))
                        queue.append(((r, c + 1, 0), dist + 1))
                # Move Down
                if r + 1 < n and grid[r + 1][c] == 0 and grid[r + 1][c + 1] == 0:
                    if (r + 1, c, 0) not in visited:
                        visited.add((r + 1, c, 0))
                        queue.append(((r + 1, c, 0), dist + 1))
            else: # Vertical
                # Move Right
                if c + 1 < n and grid[r][c + 1] == 0 and grid[r + 1][c + 1] == 0:
                    if (r, c + 1, 1) not in visited:
                        visited.add((r, c + 1, 1))
                        queue.append(((r, c + 1, 1), dist + 1))
                # Move Down
                if r + 2 < n and grid[r + 2][c] == 0:
                    if (r + 1, c, 1) not in visited:
                        visited.add((r + 1, c, 1))
                        queue.append(((r + 1, c, 1), dist + 1))

            # 2. Rotation: Rigid Body Transformation
            # Only possible if the 2x2 'Local Neighborhood' is clear
            if r + 1 < n and c + 1 < n and \
               grid[r + 1][c] == 0 and grid[r][c + 1] == 0 and grid[r + 1][c + 1] == 0:
                new_o = 1 - o
                if (r, c, new_o) not in visited:
                    visited.add((r, c, new_o))
                    queue.append(((r, c, new_o), dist + 1))

        return -1 # Boundary reached with no valid path
```
