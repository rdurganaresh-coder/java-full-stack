<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #885 — Spiral Matrix III

### *Matrices & Grids · Array, Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#885** | 🟡 Medium | Array, Matrix, Simulation | [`Solution0885_SpiralMatrixIii.java`](./Solution0885_SpiralMatrixIii.java) | [Open Problem](https://leetcode.com/problems/spiral-matrix-iii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You start at the cell `(rStart, cStart)` of an `rows x cols` grid facing east. The northwest corner is at the first row and column in the grid, and the southeast corner is at the last row and column.

You will walk in a clockwise spiral shape to visit every position in this grid. Whenever you move outside the grid's boundary, we continue our walk outside the grid (but may return to the grid boundary later.). Eventually, we reach all `rows * cols` spaces of the grid.

Return _an array of coordinates representing the positions of the grid in the order you visited them_.

**Example 1:**

![](./images/lc_0885_spiral_matrix_iii_img1.png)
    
    
    **Input:** rows = 1, cols = 4, rStart = 0, cStart = 0
    **Output:** [[0,0],[0,1],[0,2],[0,3]]
    

**Example 2:**

![](./images/lc_0885_spiral_matrix_iii_img2.png)
    
    
    **Input:** rows = 5, cols = 6, rStart = 1, cStart = 4
    **Output:** [[1,4],[1,5],[2,5],[2,4],[2,3],[1,3],[0,3],[0,4],[0,5],[3,5],[3,4],[3,3],[3,2],[2,2],[1,2],[0,2],[4,5],[4,4],[4,3],[4,2],[4,1],[3,1],[2,1],[1,1],[0,1],[4,0],[3,0],[2,0],[1,0],[0,0]]
    

**Constraints:**

  * `1 <= rows, cols <= 100`
  * `0 <= rStart < rows`
  * `0 <= cStart < cols`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0885_SpiralMatrixIii.java`](./Solution0885_SpiralMatrixIii.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach 1**

**Intuition**

We\'re dealing with a 2D grid and a pattern of movement that spirals outward from a given starting point. The key insight here is recognizing the regularity in this spiral pattern.

When we visualize a spiral, we can see that it consists of a series of "arms" that extend in four directions: right, down, left, and up. Each complete rotation of the spiral increases the length of these arms. This observation forms the foundation of our approach.

Another crucial insight is that even though we\'re spiraling outwards, we\'re only interested in the cells that fall within our defined grid. This means we need a way to track our position and only record valid coordinates.

Lastly, we need to consider how to efficiently generate this spiral pattern. The regularity of the pattern suggests that we could use a systematic approach, possibly involving direction changes and step counts.

**Approach**

**1. Direction Management**

To manage the spiral\'s direction, we use a 2D array to represent the four possible movements:

These correspond to moving right, down, left, and up respectively. By cycling through these directions, we can create our spiral pattern.

We use a variable `d` to keep track of our current direction:

After each arm of the spiral, we update our direction:

This clever use of modulo arithmetic ensures that we cycle through our directions array continuously.

**2. Step Size Control**

A key characteristic of a spiral is that it extends further with each rotation. We manage this with a `steps` variable:

We increment `steps` after moving east (d = 0) or west (d = 2):

This ensures that our spiral arms grow longer as we progress.

**3. Grid Traversal**

To traverse the grid, we use our current position (rStart, cStart) and update it based on our current direction and step size:

This loop moves us along one arm of the spiral.

**4. Boundary Checking**

Not all positions in our spiral will be within the grid boundaries. We check each new position:

This ensures we only consider valid grid positions.

**5. Result Collection**

We collect our results in a 2D array:

Each valid position is added to this array:

We use a `count` variable to keep track of how many positions we\'ve added, and to determine when we\'ve filled our result array.

**Final Step**

The entire process is wrapped in a while loop that continues until we\'ve collected all the positions in our grid:

**Complexity Analysis**

**Time Complexity: O(max(R, C)^2)**

**The time complexity of this algorithm is O(max(R, C)^2)**, where R is the number of rows and C is the number of columns in the grid.

To understand this, let\'s break it down:

1. The spiral pattern we generate is essentially a square with side length max(R, C) * 2. This is because in the worst case, we need to spiral out far enough to reach the farthest corner of our grid.

2. The total number of cells in this larger square is (max(R, C) * 2)^2 = 4 * max(R, C)^2.

3. Our algorithm visits each of these cells exactly once, even though we only record the ones that fall within our actual grid.

4. Therefore, the number of iterations our algorithm performs is proportional to max(R, C)^2.

Even though we\'re only interested in R * C cells, our algorithm may need to visit up to 4 * max(R, C)^2 positions to ensure we\'ve covered all the cells in our grid. This is why the time complexity is quadratic in terms of the larger dimension of the grid.

**Space Complexity**

**The space complexity of this algorithm is O(R * C)**, where R is the number of rows and C is the number of columns in the grid.

This space requirement comes from our result array:

We\'re storing exactly R * C positions, each represented by a pair of integers.

This space complexity is optimal for this problem, as we need to return all the positions in the grid. We couldn\'t solve this problem with less space, as the output itself requires O(R * C) space.

Additional space used by our algorithm (for variables like `steps`, `d`, `rStart`, `cStart`, etc.) is constant and doesn\'t grow with the size of the input, so it doesn\'t affect our space complexity analysis.

**Approach 2**

**Intuition**

Building upon our understanding from the previous approach, we can further refine our strategy for solving the Spiral Matrix III problem. While the core concept of generating a spiral pattern remains the same, this alternative approach takes a different perspective on managing the spiral\'s progression.
The key insight here is to view the spiral not as a series of directional movements, but as a set of expanding boundaries. Imagine drawing a box around our starting point and then systematically expanding this box outward. As we expand, we traverse the perimeter of this box, but only within the confines of our actual grid.
This boundary-based thinking leads to a more structured approach, where we can clearly define the limits of our spiral at each step. It also allows us to pre-calculate the valid ranges for each directional movement, potentially reducing the number of boundary checks we need to perform.

**Approach**

Our approach to solving this problem involves simulating the spiral movement while efficiently tracking our position and the visited cells. Here\'s a detailed breakdown of the solution:

1. **Initialization:**
   We start by setting up our data structures and initial state:
   - Create a 2D array `path` to store the sequence of visited positions.
   - Initialize boundary variables (`leftBound`, `rightBound`, `topBound`, `bottomBound`) to keep track of the extent of our spiral.
   - Set a `currentIndex` to keep track of how many valid positions we\'ve recorded.

2. **Main Loop:**
   We enter a main loop that continues until we\'ve visited all cells in the grid. In each iteration, we perform four movements corresponding to the four directions of the spiral:

   a. Move East (Right):
      - We traverse from `leftBound + 1` to `rightBound`, staying within the grid\'s column bounds.
      - We add each valid position to our `path`.
      - After this movement, we expand our `bottomBound`.

   b. Move South (Down):
      - We traverse from `topBound + 1` to `bottomBound`, staying within the grid\'s row bounds.
      - We add each valid position to our `path`.
      - After this movement, we contract our `leftBound`.

   c. Move West (Left):
      - We traverse from `rightBound - 1` to `leftBound`, staying within the grid\'s column bounds.
      - We add each valid position to our `path`.
      - After this movement, we contract our `topBound`.

   d. Move North (Up):
      - We traverse from `bottomBound - 1` to `topBound`, staying within the grid\'s row bounds.
      - We add each valid position to our `path`.
      - After this movement, we expand our `rightBound`.

3. **Boundary Checks:**
   Before each directional movement, we check if the movement would be within or touch the grid:
   - For eastward movement: `topBound >= 0`
   - For southward movement: `rightBound < cols`
   - For westward movement: `bottomBound < rows`
   - For northward movement: `leftBound >= 0`
   These checks ensure we don\'t unnecessarily compute positions that are entirely outside the grid.

4. **Position Recording:**
   As we traverse in each direction, we only record positions that are within the grid boundaries. This is done efficiently in the directional traversal methods (`traverseEast`, `traverseSouth`, `traverseWest`, `traverseNorth`).

5. **Termination:**
   After each directional movement, we check if we\'ve recorded all the required positions (`currentIndex >= totalCells`). If so, we break out of the main loop.

6. **Return Result:**
   Once we\'ve visited all cells or completed our spiral, we return the `path` array containing all the recorded positions.

Key Aspects of the Approach:

1. Boundary Management:
   The use of `leftBound`, `rightBound`, `topBound`, and `bottomBound` variables is crucial. These variables effectively represent the "bounding box" of our spiral at any given moment. After each directional movement, we adjust these boundaries, which naturally expands our spiral.

2. Efficient Position Recording:
   By checking grid boundaries in our traversal methods, we ensure that we only record valid positions. This eliminates the need for additional checks when adding positions to our path.

3. Directional Traversal:
   The four traversal methods (`traverseEast`, `traverseSouth`, `traverseWest`, `traverseNorth`) encapsulate the logic for moving in each direction. This modular approach makes the code more readable and maintainable.

4. Early Termination:
   By checking if we\'ve recorded all required positions after each directional movement, we can terminate the process as soon as we\'ve visited all grid cells, avoiding unnecessary computations.

5. Flexibility:
   This approach works regardless of the starting position or grid size. It naturally handles cases where the starting position is not at the grid\'s corner or center.

**Implementation Details:**

1. The `initializeBounds` method sets up the initial state of our boundaries based on the starting position. We initialize `rightBound` to `cStart + 1` to prepare for the first eastward movement.

2. The `addToPath` method encapsulates the logic of adding a position to our path and incrementing the `currentIndex`. This abstraction simplifies the traversal methods and centralizes the position recording logic.

3. In each traversal method, we use a for-loop to move along the current edge of our spiral. The loop bounds are carefully chosen to respect both the spiral\'s current extent and the grid\'s boundaries.

4. The main `spiralMatrixIII` method orchestrates the entire process, calling the appropriate traversal methods and adjusting boundaries as needed.

**Complexity**

- **Time Complexity: O(max(rows, cols)^2)**

  The time complexity of this solution is quadratic in terms of the larger dimension of the grid. Here\'s why:

  1. In the worst case, we need to visit all cells in the grid, which is rows * cols.
  2. However, our spiral pattern extends beyond the grid boundaries.
  3. The number of steps in each direction increases by 1 after every two movements (right-down or left-up).
  4. The maximum number of steps in any direction is bounded by max(rows, cols).
  5. Therefore, the total number of positions we consider (including those outside the grid) is proportional to max(rows, cols)^2.

  It\'s important to note that while we consider positions outside the grid, we only record positions within the grid. This means that for a very large grid with a starting position near the center, we might approach O(rows * cols) operations. However, for the general case and especially when starting near a corner, the O(max(rows, cols)^2) bound holds.

- **Space Complexity: O(rows * cols)**

  The space complexity is linear in terms of the total number of cells in the grid:

  1. We create a 2D array `path` to store all the visited positions within the grid.
  2. The size of this array is exactly rows * cols, as we need to visit every cell in the grid exactly once.
  3. Besides the `path` array, we only use a constant amount of additional space for our boundary variables and loop counters.

Note that while our spiral pattern extends beyond the grid, we only store positions that fall within the grid boundaries. This keeps our space complexity directly proportional to the size of the input grid, regardless of how far our spiral extends beyond it.

_Explanation source: [original post](https://leetcode.com/problems/spiral-matrix-iii/solutions/5600454/)_

```java
import java.util.*;

public class Solution0885_SpiralMatrixIii {

    public int[][] spiralMatrixIII(int rows, int cols, int rStart, int cStart) {
        // Store all possible directions in an array.
        int[][] dir = new int[][] { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };
        int[][] traversed = new int[rows * cols][2];
        int idx = 0;

        // Initial step size is 1, value of d represents the current direction.
        for (int step = 1, direction = 0; idx < rows * cols;) {
            // direction = 0 -> East, direction = 1 -> South
            // direction = 2 -> West, direction = 3 -> North
            for (int i = 0; i < 2; ++i) {
                for (int j = 0; j < step; ++j) {
                    // Validate the current position
                    if (
                        rStart >= 0 &&
                        rStart < rows &&
                        cStart >= 0 &&
                        cStart < cols
                    ) {
                        traversed[idx][0] = rStart;
                        traversed[idx][1] = cStart;
                        ++idx;
                    }
                    // Make changes to the current position.
                    rStart += dir[direction][0];
                    cStart += dir[direction][1];
                }

                direction = (direction + 1) % 4;
            }
            ++step;
        }
        return traversed;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0885_SpiralMatrixIiiTest.java`](../../../../../../test/java/leetcode/matrix/lc_0885_spiral_matrix_iii/java/Solution0885_SpiralMatrixIiiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
