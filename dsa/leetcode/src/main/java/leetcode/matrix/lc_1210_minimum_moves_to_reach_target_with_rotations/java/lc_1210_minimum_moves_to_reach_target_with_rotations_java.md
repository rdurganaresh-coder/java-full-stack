<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1210 — Minimum Moves to Reach Target with Rotations

### *Matrices & Grids · Array, Breadth-First Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1210** | 🔴 Hard | Array, Breadth-First Search, Matrix | [`Solution1210_MinimumMovesToReachTargetWithRotations.java`](./Solution1210_MinimumMovesToReachTargetWithRotations.java) | [Open Problem](https://leetcode.com/problems/minimum-moves-to-reach-target-with-rotations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

In an `n*n` grid, there is a snake that spans 2 cells and starts moving from the top left corner at `(0, 0)` and `(0, 1)`. The grid has empty cells represented by zeros and blocked cells represented by ones. The snake wants to reach the lower right corner at `(n-1, n-2)` and `(n-1, n-1)`.

In one move the snake can:

  * Move one cell to the right if there are no blocked cells there. This move keeps the horizontal/vertical position of the snake as it is.
  * Move down one cell if there are no blocked cells there. This move keeps the horizontal/vertical position of the snake as it is.
  * Rotate clockwise if it's in a horizontal position and the two cells under it are both empty. In that case the snake moves from `(r, c)` and `(r, c+1)` to `(r, c)` and `(r+1, c)`.  
![](./images/lc_1210_minimum_moves_to_reach_target_with_rotations_img1.png)
  * Rotate counterclockwise if it's in a vertical position and the two cells to its right are both empty. In that case the snake moves from `(r, c)` and `(r+1, c)` to `(r, c)` and `(r, c+1)`.  
![](./images/lc_1210_minimum_moves_to_reach_target_with_rotations_img2.png)



Return the minimum number of moves to reach the target.

If there is no way to reach the target, return `-1`.

**Example 1:**

**![](./images/lc_1210_minimum_moves_to_reach_target_with_rotations_img3.png)**
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: Java - DFS instead of BFS - Beats 100% — [`Solution1210_MinimumMovesToReachTargetWithRotations.java`](./Solution1210_MinimumMovesToReachTargetWithRotations.java)

#### 📝 Explanation

*Almost all the solutions I have seen for this problem use BFS. However, DFS also works and runs faster in practice.*

**Intuition**

The snake only ever moves right or down, so it can never return to an earlier cell. That makes this a DP over positions. The only catch is rotation, which keeps the snake on the same cell but flips its orientation. Since a horizontal snake can rotate to vertical and back, naively memoizing through rotations creates a cycle and can cache wrong values.

**Approach**

A state is $$(dir, i, j)$$, where $$(i, j)$$ is the tail (top-left cell) and $$dir$$ is horizontal or vertical.

Split the moves into two kinds:
- **Slides** (move right or move down) always lead to a state with a larger $$i + j$$, so recursing on them can never loop.
- **Rotations** stay on the same cell and just swap orientation.

So for each state, `slide(dir, i, j)` computes the best answer whose first move is a slide. The full answer for a state is then

$$solve(dir, i, j) = \min\big(slide(dir, i, j),\ 1 + slide(1 - dir, i, j)\big)$$

where the second term is only allowed if the $$2 \times 2$$ block at $$(i, j)$$ is empty. Rotating twice in a row is never useful, so there is no need to recurse through a rotation.

Note that the conditions for rotating, for moving a horizontal snake down, and for moving a vertical snake right are all the same: the $$2 \times 2$$ block must be clear.

**Complexity**

- Time complexity: $$O(n^2)$$, since there are $$2n^2$$ states and each does constant work.

- Space complexity: $$O(n^2)$$ for the memo table and the recursion stack.

_Explanation source: [original post](https://leetcode.com/problems/minimum-moves-to-reach-target-with-rotations/solutions/8584738/)_

```java
import java.util.*;

public class Solution1210_MinimumMovesToReachTargetWithRotations {
    private static final int INF = Integer.MAX_VALUE / 2;
    private static final int HORIZONTAL = 0, VERTICAL = 1;

    private int n;
    private int[][] grid;
    private int[][][] memo;

    public int minimumMoves(int[][] grid) {
        this.n = grid.length;
        this.grid = grid;
        this.memo = new int[n][n][2];
        for (int[][] row : memo) {
            for (int[] cell : row) Arrays.fill(cell, -1);
        }

        int res = solve(HORIZONTAL, 0, 0);
        return res >= INF ? -1 : res;
    }

    private int solve(int dir, int i, int j) {
        if (memo[i][j][dir] != -1) return memo[i][j][dir];

        int res = slide(dir, i, j);
        // Rotate, then slide in the other orientation. Calling slide (not solve)
        // here is what avoids the infinite rotate-back-and-forth cycle.
        if (canRotate(i, j)) res = Math.min(res, 1 + slide(1 - dir, i, j));

        return memo[i][j][dir] = res;
    }

    // Best result when the first move is a slide (right or down)
    private int slide(int dir, int i, int j) {
        if (dir == HORIZONTAL && i == n - 1 && j == n - 2) return 0;

        int res = INF;
        if (dir == HORIZONTAL) {
            if (j + 2 < n && grid[i][j + 2] == 0) res = Math.min(res, 1 + solve(HORIZONTAL, i, j + 1));
            if (canRotate(i, j)) res = Math.min(res, 1 + solve(HORIZONTAL, i + 1, j));
        } else {
            if (i + 2 < n && grid[i + 2][j] == 0) res = Math.min(res, 1 + solve(VERTICAL, i + 1, j));
            if (canRotate(i, j)) res = Math.min(res, 1 + solve(VERTICAL, i, j + 1));
        }
        return res;
    }

    // The 2x2 block with top-left (i, j) is clear
    private boolean canRotate(int i, int j) {
        return i + 1 < n && j + 1 < n
            && grid[i + 1][j] == 0 && grid[i][j + 1] == 0 && grid[i + 1][j + 1] == 0;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1210_MinimumMovesToReachTargetWithRotationsTest.java`](../../../../../../test/java/leetcode/matrix/lc_1210_minimum_moves_to_reach_target_with_rotations/java/Solution1210_MinimumMovesToReachTargetWithRotationsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
