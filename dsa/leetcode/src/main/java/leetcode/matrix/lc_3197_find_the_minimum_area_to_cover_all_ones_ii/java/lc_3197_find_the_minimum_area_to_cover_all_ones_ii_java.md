<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #3197 — Find the Minimum Area to Cover All Ones II

### *Matrices & Grids · Array, Matrix, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3197** | 🔴 Hard | Array, Matrix, Enumeration | [`Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach1.java`](./Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach1.java) · [`Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach2.java`](./Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach2.java) · [`Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach3.java`](./Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-minimum-area-to-cover-all-ones-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D **binary** array `grid`. You need to find 3 **non-overlapping** rectangles having **non-zero** areas with horizontal and vertical sides such that all the 1's in `grid` lie inside these rectangles.

Return the **minimum** possible sum of the area of these rectangles.

**Note** that the rectangles are allowed to touch.

**Example 1:**

**Input:** grid = [[1,0,1],[1,1,1]]

**Output:** 5

**Explanation:**

![](./images/lc_3197_find_the_minimum_area_to_cover_all_ones_ii_img1.png)

  * The 1's at `(0, 0)` and `(1, 0)` are covered by a rectangle of area 2.
  * The 1's at `(0, 2)` and `(1, 2)` are covered by a rectangle of area 2.
  * The 1 at `(1, 1)` is covered by a rectangle of area 1.



**Example 2:**

**Input:** grid = [[1,0,1,0],[0,1,0,1]]

**Output:** 5

**Explanation:**

![](./images/lc_3197_find_the_minimum_area_to_cover_all_ones_ii_img2.png)

  * The 1's at `(0, 0)` and `(0, 2)` are covered by a rectangle of area 3.
  * The 1 at `(1, 1)` is covered by a rectangle of area 1.
  * The 1 at `(1, 3)` is covered by a rectangle of area 1.



**Constraints:**

  * `1 <= grid.length, grid[i].length <= 30`
  * `grid[i][j]` is either 0 or 1.
  * The input is generated such that there are at least three 1's in `grid`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach1.java`](./Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach1.java)

```java
import java.util.*;

public class Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach1 {

    private int minimumSum2(int[][] grid, int u, int d, int l, int r) {
        int min_i = grid.length;
        int max_i = 0;
        int min_j = grid[0].length;
        int max_j = 0;
        for (int i = u; i <= d; i++) {
            for (int j = l; j <= r; j++) {
                if (grid[i][j] == 1) {
                    min_i = Math.min(min_i, i);
                    min_j = Math.min(min_j, j);
                    max_i = Math.max(max_i, i);
                    max_j = Math.max(max_j, j);
                }
            }
        }
        return min_i <= max_i
            ? (max_i - min_i + 1) * (max_j - min_j + 1)
            : Integer.MAX_VALUE / 3;
    }

    private int[][] rotate(int[][] vec) {
        int n = vec.length;
        int m = vec[0].length;
        int[][] ret = new int[m][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                ret[m - j - 1][i] = vec[i][j];
            }
        }
        return ret;
    }

    private int solve(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int res = n * m;
        for (int i = 0; i + 1 < n; i++) {
            for (int j = 0; j + 1 < m; j++) {
                res = Math.min(
                    res,
                    minimumSum2(grid, 0, i, 0, m - 1) +
                    minimumSum2(grid, i + 1, n - 1, 0, j) +
                    minimumSum2(grid, i + 1, n - 1, j + 1, m - 1)
                );
                res = Math.min(
                    res,
                    minimumSum2(grid, 0, i, 0, j) +
                    minimumSum2(grid, 0, i, j + 1, m - 1) +
                    minimumSum2(grid, i + 1, n - 1, 0, m - 1)
                );
            }
        }
        for (int i = 0; i + 2 < n; i++) {
            for (int j = i + 1; j + 1 < n; j++) {
                res = Math.min(
                    res,
                    minimumSum2(grid, 0, i, 0, m - 1) +
                    minimumSum2(grid, i + 1, j, 0, m - 1) +
                    minimumSum2(grid, j + 1, n - 1, 0, m - 1)
                );
            }
        }
        return res;
    }

    public int minimumSum(int[][] grid) {
        int[][] rgrid = rotate(grid);
        return Math.min(solve(grid), solve(rgrid));
    }
}
```

### 💡 Approach 2: Minimum Area to Cover All Ones II | Most Efficient | Java | C++ | C | C# | Python3 | Go | JS | TS — [`Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach2.java`](./Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem is asking us to cover all the 1s in a binary grid using exactly 3 non-overlapping rectangles with the smallest total area.

At first glance, this looks like a partitioning problem. Each rectangle must cover some subset of 1s, and together, they should cover them all. Since rectangles must align with rows and columns, the shape of each rectangle is determined only by the minimum and maximum row/column indices of the 1s it contains.

Thus, the key insight is:
- The area of a rectangle covering a group of 1s depends only on the bounding box of those 1s.
- To minimize the sum of areas, we need to split the grid into three parts (by horizontal or vertical cuts, possibly after rotations) and compute the minimum area rectangles for each part.
- Trying all possible splits ensures we don’t miss the optimal arrangement.

So the solution boils down to:
- Enumerate ways of cutting the grid into 3 subgrids.
- For each subgrid, compute the smallest rectangle covering its 1s.
- Track the minimum total area across all partitions.

This brute-force approach works because the grid size is reasonably small, and with optimization (like rotating the grid to reuse logic), we can systematically explore all configurations.
**Approach**

<!-- Describe your approach to solving the problem. -->
- Helper Function – Minimum Bounding Rectangle
  -Define a function that, given a subgrid, finds the smallest rectangle that covers all the 1s in that subgrid.
  - This is done by tracking the minimum and maximum row/column indices of 1s.
  - The rectangle’s area is (right - left + 1) × (bottom - top + 1).
  -If a subgrid contains no 1s, its rectangle area is 0.
- Partition the Grid into Three Rectangles
Since the rectangles must be axis-aligned and non-overlapping, the grid can be split in two ways:
  - Horizontal cuts: Choose two row indices i and j (i < j) to cut the grid into three parts:
    - Top: rows [0 .. i-1]
    - Middle: rows [i .. j-1]
    - Bottom: rows [j .. n-1]
  - Vertical cuts: Similarly, choose two column indices to divide the grid into three vertical parts.
- Try All Configurations
  - For every valid split (both horizontal and vertical), compute the bounding rectangle areas of the three subgrids.
  - Sum them up to get the total area.
  - Keep track of the minimum sum found.
- Rotation Trick
  - Instead of handling all possible L-shaped partitions separately, we can rotate the grid four times (90° each) and only handle the straightforward partitions (horizontal and vertical).
  - This ensures all possible rectangle arrangements are covered.
- Return the Minimum Area
  - After checking all possible splits across all rotations, return the smallest total area found.
**Complexity**

- Time complexity:O (M^3*N^3)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O (M*N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-minimum-area-to-cover-all-ones-ii/solutions/7111751/)_

```java
import java.util.*;

public class Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach2 {
    public int minimumSum(int[][] A) {
        int res = Integer.MAX_VALUE;

        for (int rot = 0; rot < 4; rot++) {
            int n = A.length, m = A[0].length;
            for (int i = 1; i < n; i++) {
                int a1 = minimumArea(Arrays.copyOfRange(A, 0, i));
                for (int j = 1; j < m; j++) {
                    int[][] part2 = new int[n - i][j];
                    int[][] part3 = new int[n - i][m - j];
                    for (int r = 0; r < n - i; r++) {
                        part2[r] = Arrays.copyOfRange(A[i + r], 0, j);
                        part3[r] = Arrays.copyOfRange(A[i + r], j, m);
                    }
                    int a2 = minimumArea(part2);
                    int a3 = minimumArea(part3);
                    res = Math.min(res, a1 + a2 + a3);
                }
                for (int i2 = i + 1; i2 < n; i2++) {
                    int[][] part2 = Arrays.copyOfRange(A, i, i2);
                    int[][] part3 = Arrays.copyOfRange(A, i2, n);
                    int a2 = minimumArea(part2);
                    int a3 = minimumArea(part3);
                    res = Math.min(res, a1 + a2 + a3);
                }
            }
            A = rotate(A);
        }
        return res;
    }

    private int minimumArea(int[][] A) {
        if (A.length == 0 || A[0].length == 0) return 0;
        int n = A.length, m = A[0].length;
        int left = Integer.MAX_VALUE, top = Integer.MAX_VALUE;
        int right = -1, bottom = -1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (A[i][j] == 1) {
                    left = Math.min(left, j);
                    top = Math.min(top, i);
                    right = Math.max(right, j);
                    bottom = Math.max(bottom, i);
                }
            }
        }
        if (right == -1) return 0;
        return (right - left + 1) * (bottom - top + 1);
    }

    private int[][] rotate(int[][] A) {
        int n = A.length, m = A[0].length;
        int[][] rotated = new int[m][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                rotated[j][n - 1 - i] = A[i][j];
            }
        }
        return rotated;
    }
}
```

### 💡 Approach 3: Minimum Area Split of Binary Grid into 3 Rectangles 🟩🟥🟦 | JAVA | Easy — [`Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach3.java`](./Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
You have a grid with some 1s.
You must cover all 1s using 3 rectangles, and the sum of their areas should be as small as possible.

Think like this:

- Each rectangle must be the tightest box around some group of 1s.

- The problem is just how to split the 1s into 3 groups.

There are only a few natural ways to split:

1. Three horizontal cuts (top, middle, bottom).

2. Three vertical cuts (left, middle, right).

3. One horizontal + one vertical (L-shaped).

That’s it. The code is basically checking these possibilities.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. Precompute bounding boxes

- For any subgrid (like top-left corner), quickly find the smallest rectangle that covers all 1s inside it.

- This gives the area of “that part” of the split.

2. Try different splits

- If we cut horizontally → compute area of each band (top, middle, bottom).

- If we cut vertically → same idea (left, middle, right).

- If we cut both ways (L-shape) → combine top+bottom-left+bottom-right or left+top-right+bottom-right.

3. Take the minimum across all splits.

> If you take 1 rectangle for the whole → area = 3×3 = 9.
But splitting:
Top row → rectangle area = 1×1 = 1
Middle row → area = 1×1 = 1
Bottom row → area = 1×3 = 3
→ Total = 5 (much smaller). ✅
**Complexity**

- Time complexity: O(m * n) for each minimumArea. Rotations (4 times) and checks add overhead, but still efficient enough.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(m * n) for DP storage.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-minimum-area-to-cover-all-ones-ii/solutions/7111818/)_

```java
import java.util.*;

public class Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach3 {
    public int minimumSum(int[][] grid) {
        // Compute result for grid and for rotated grid, take the minimum
        return Math.min(f(grid), f(rotate(grid)));
    }

    private int f(int[][] a) {
        int m = a.length;
        int n = a[0].length;

        // lr[i][0] = leftmost 1 in row i
        // lr[i][1] = rightmost 1 in row i
        int[][] lr = new int[m][2];
        for (int i = 0; i < m; i++) {
            int l = -1, r = 0;
            for (int j = 0; j < n; j++) {
                if (a[i][j] > 0) {
                    if (l < 0) l = j;
                    r = j;
                }
            }
            lr[i][0] = l;
            lr[i][1] = r;
        }

        // lt[i+1][j+1] = minimum rectangle area covering all 1s
        // in submatrix from (0,0) to (i,j)
        int[][] lt = minimumArea(a);

        a = rotate(a);
        // lb[i][j+1] = minimum rectangle area covering all 1s
        // in submatrix with bottom-left corner at (m-1,0) and top-right corner at (i,j)
        int[][] lb = rotate(rotate(rotate(minimumArea(a))));

        a = rotate(a);
        // rb[i][j] = minimum rectangle area covering all 1s
        // in submatrix with bottom-right corner at (m-1,n-1) and top-left corner at (i,j)
        int[][] rb = rotate(rotate(minimumArea(a)));

        a = rotate(a);
        // rt[i+1][j] = minimum rectangle area covering all 1s
        // in submatrix with top-right corner at (0,n-1) and bottom-left corner at (i,j)
        int[][] rt = rotate(minimumArea(a));

        int ans = Integer.MAX_VALUE;

        // Case 1: split into 3 horizontal parts
        if (m >= 3) {
            for (int i = 1; i < m; i++) {
                int left = n, right = 0, top = m, bottom = 0;
                for (int j = i + 1; j < m; j++) {
                    int l = lr[j - 1][0];
                    if (l >= 0) {
                        left = Math.min(left, l);
                        right = Math.max(right, lr[j - 1][1]);
                        top = Math.min(top, j - 1);
                        bottom = j - 1;
                    }
                    // Divide into: top, middle, bottom
                    ans = Math.min(ans, lt[i][n] + (right - left + 1) * (bottom - top + 1) + lb[j][n]);
                }
            }
        }

        // Case 2: split into 3 rectangles (L-shapes / cross cuts)
        if (m >= 2 && n >= 2) {
            for (int i = 1; i < m; i++) {
                for (int j = 1; j < n; j++) {
                    // Split into: top + bottom-left + bottom-right
                    ans = Math.min(ans, lt[i][n] + lb[i][j] + rb[i][j]);
                    // Split into: left + top-right + bottom-right
                    ans = Math.min(ans, lt[i][j] + rt[i][j] + lb[i][n]);
                }
            }
        }
        return ans;
    }

    private int[][] minimumArea(int[][] a) {
        int m = a.length, n = a[0].length;
        // f[i+1][j+1] = minimum rectangle area covering all 1s
        // in submatrix from (0,0) to (i,j)
        int[][] f = new int[m + 1][n + 1];

        // border[j] = info for column j: {row index, left boundary, right boundary}
        int[][] border = new int[n][3];
        for (int j = 0; j < n; j++) border[j][0] = -1;

        for (int i = 0; i < m; i++) {
            int left = -1, right = 0;
            for (int j = 0; j < n; j++) {
                if (a[i][j] == 1) {
                    if (left < 0) left = j;
                    right = j;
                }

                int[] preB = border[j];
                if (left < 0) {
                    // current row has no 1s so far → copy from row above
                    f[i + 1][j + 1] = f[i][j + 1];
                } else if (preB[0] < 0) {
                    // first row containing 1s
                    f[i + 1][j + 1] = right - left + 1;
                    border[j][0] = i;
                    border[j][1] = left;
                    border[j][2] = right;
                } else {
                    // merge current row’s [left,right] with previous rows
                    int l = Math.min(preB[1], left);
                    int r = Math.max(preB[2], right);
                    f[i + 1][j + 1] = (r - l + 1) * (i - preB[0] + 1);
                    border[j][1] = l;
                    border[j][2] = r;
                }
            }
        }
        return f;
    }

    // Rotate matrix 90° clockwise
    private int[][] rotate(int[][] a) {
        int m = a.length, n = a[0].length;
        int[][] b = new int[n][m];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                b[j][m - 1 - i] = a[i][j];
            }
        }
        return b;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_3197_find_the_minimum_area_to_cover_all_ones_ii/java/Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach1Test.java)
- [`Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_3197_find_the_minimum_area_to_cover_all_ones_ii/java/Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach2Test.java)
- [`Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_3197_find_the_minimum_area_to_cover_all_ones_ii/java/Solution3197_FindTheMinimumAreaToCoverAllOnesIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
