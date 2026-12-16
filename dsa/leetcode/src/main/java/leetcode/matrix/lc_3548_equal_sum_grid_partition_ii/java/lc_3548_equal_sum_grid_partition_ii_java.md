<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #3548 — Equal Sum Grid Partition II

### *Matrices & Grids · Array, Hash Table, Matrix, Enumeration, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3548** | 🔴 Hard | Array, Hash Table, Matrix, Enumeration, Prefix Sum | [`Solution3548_EqualSumGridPartitionIi_Approach1.java`](./Solution3548_EqualSumGridPartitionIi_Approach1.java) · [`Solution3548_EqualSumGridPartitionIi_Approach2.java`](./Solution3548_EqualSumGridPartitionIi_Approach2.java) · [`Solution3548_EqualSumGridPartitionIi_Approach3.java`](./Solution3548_EqualSumGridPartitionIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/equal-sum-grid-partition-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` matrix `grid` of positive integers. Your task is to determine if it is possible to make **either one horizontal or one vertical cut** on the grid such that:

  * Each of the two resulting sections formed by the cut is **non-empty**.
  * The sum of elements in both sections is **equal** , or can be made equal by discounting **at most** one single cell in total (from either section).
  * If a cell is discounted, the rest of the section must **remain connected**.



Return `true` if such a partition exists; otherwise, return `false`.

**Note:** A section is **connected** if every cell in it can be reached from any other cell by moving up, down, left, or right through other cells in the section.

**Example 1:**

**Input:** grid = [[1,4],[2,3]]

**Output:** true

**Explanation:**

![](./images/lc_3548_equal_sum_grid_partition_ii_img1.jpg)

  * A horizontal cut after the first row gives sums `1 + 4 = 5` and `2 + 3 = 5`, which are equal. Thus, the answer is `true`.



**Example 2:**

**Input:** grid = [[1,2],[3,4]]

**Output:** true

**Explanation:**

![](./images/lc_3548_equal_sum_grid_partition_ii_img2.png)

  * A vertical cut after the first column gives sums `1 + 3 = 4` and `2 + 4 = 6`.
  * By discounting 2 from the right section (`6 - 2 = 4`), both sections have equal sums and remain connected. Thus, the answer is `true`.



**Example 3:**

**Input:** grid = [[1,2,4],[2,3,5]]

**Output:** false

**Explanation:**

**![](./images/lc_3548_equal_sum_grid_partition_ii_img3.png)**

  * A horizontal cut after the first row gives `1 + 2 + 4 = 7` and `2 + 3 + 5 = 10`.
  * By discounting 3 from the bottom section (`10 - 3 = 7`), both sections have equal sums, but they do not remain connected as it splits the bottom section into two parts (`[2]` and `[5]`). Thus, the answer is `false`.



**Example 4:**

**Input:** grid = [[4,1,8],[3,2,6]]

**Output:** false

**Explanation:**

No valid cut exists, so the answer is `false`.

**Constraints:**

  * `1 <= m == grid.length <= 10^5`
  * `1 <= n == grid[i].length <= 10^5`
  * `2 <= m * n <= 10^5`
  * `1 <= grid[i][j] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3548_EqualSumGridPartitionIi_Approach1.java`](./Solution3548_EqualSumGridPartitionIi_Approach1.java)

```java
import java.util.*;

public class Solution3548_EqualSumGridPartitionIi_Approach1 {

    public boolean canPartitionGrid(int[][] grid) {
        long total = 0;
        int m = grid.length;
        int n = grid[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                total += grid[i][j];
            }
        }
        for (int k = 0; k < 4; k++) {
            Set<Long> exist = new HashSet<>();
            exist.add(0L);
            long sum = 0;
            m = grid.length;
            n = grid[0].length;
            if (m < 2) {
                grid = rotation(grid);
                continue;
            }
            if (n == 1) {
                for (int i = 0; i < m - 1; i++) {
                    sum += grid[i][0];
                    long tag = sum * 2 - total;
                    if (tag == 0 || tag == grid[0][0] || tag == grid[i][0]) {
                        return true;
                    }
                }
                grid = rotation(grid);
                continue;
            }
            for (int i = 0; i < m - 1; i++) {
                for (int j = 0; j < n; j++) {
                    exist.add((long) grid[i][j]);
                    sum += grid[i][j];
                }
                long tag = sum * 2 - total;
                if (i == 0) {
                    if (
                        tag == 0 || tag == grid[0][0] || tag == grid[0][n - 1]
                    ) {
                        return true;
                    }
                    continue;
                }
                if (exist.contains(tag)) {
                    return true;
                }
            }
            grid = rotation(grid);
        }
        return false;
    }

    public int[][] rotation(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] tmp = new int[n][m];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                tmp[j][m - 1 - i] = grid[i][j];
            }
        }
        return tmp;
    }
}
```

### 💡 Approach 2: solved using prefix sum and sweep line | video solution available — [`Solution3548_EqualSumGridPartitionIi_Approach2.java`](./Solution3548_EqualSumGridPartitionIi_Approach2.java)

#### 📝 Explanation

**Intuition**

steps:
1. first compute total sum, and store all elements in bottom map and right map
2. then we try all the possible cuts
3. in horizontal row, when move to next cut, we shift the row from bottom to top map
Update:
top sum, bottom map and top map
4. then check if top sum == bottom sum
5. if yes return true
6. else diff = abs(top sum - bottom sum)
7. now check which map has more sum and then try to remove diff from that map
8. make sure connectivity do not get affected when you remove an element
9. cases when connectivity is affected
10. if we have 1d arrays on one side of cut or we have only 1 element

**Using maps**

**Using arrays instead of maps (faster)**

_Explanation source: [original post](https://leetcode.com/problems/equal-sum-grid-partition-ii/solutions/7692950/)_

```java
import java.util.*;

public class Solution3548_EqualSumGridPartitionIi_Approach2 {
    public boolean canPartitionGrid(int[][] grid) {
        int m = grid.length, n = grid[0].length;

        long total = 0;

        HashMap<Long, Integer> bottom = new HashMap<>();
        HashMap<Long, Integer> top = new HashMap<>();
        HashMap<Long, Integer> left = new HashMap<>();
        HashMap<Long, Integer> right = new HashMap<>();

        // Initialize bottom and right maps
        for (int[] row : grid) {
            for (int x : row) {
                total += x;
                bottom.put((long)x, bottom.getOrDefault((long)x, 0) + 1);
                right.put((long)x, right.getOrDefault((long)x, 0) + 1);
            }
        }

        long sumTop = 0;

        // Horizontal cuts
        for (int i = 0; i < m - 1; i++) {
            for (int j = 0; j < n; j++) {
                int val = grid[i][j];
                sumTop += val;

                top.put((long)val, top.getOrDefault((long)val, 0) + 1);
                bottom.put((long)val, bottom.get((long)val) - 1);
            }

            long sumBottom = total - sumTop;

            if (sumTop == sumBottom) return true;

            long diff = Math.abs(sumTop - sumBottom);

            if (sumTop > sumBottom) {
                if (check(top, grid, 0, i, 0, n - 1, diff)) return true;
            } else {
                if (check(bottom, grid, i + 1, m - 1, 0, n - 1, diff)) return true;
            }
        }

        long sumLeft = 0;

        // Vertical cuts
        for (int j = 0; j < n - 1; j++) {
            for (int i = 0; i < m; i++) {
                int val = grid[i][j];
                sumLeft += val;

                left.put((long)val, left.getOrDefault((long)val, 0) + 1);
                right.put((long)val, right.get((long)val) - 1);
            }

            long sumRight = total - sumLeft;

            if (sumLeft == sumRight) return true;

            long diff = Math.abs(sumLeft - sumRight);

            if (sumLeft > sumRight) {
                if (check(left, grid, 0, m - 1, 0, j, diff)) return true;
            } else {
                if (check(right, grid, 0, m - 1, j + 1, n - 1, diff)) return true;
            }
        }

        return false;
    }

    private boolean check(HashMap<Long, Integer> mp, int[][] grid,
                          int r1, int r2, int c1, int c2, long diff) {

        int rows = r2 - r1 + 1;
        int cols = c2 - c1 + 1;

        // single cell
        if (rows * cols == 1) return false;

        // 1D row
        if (rows == 1) {
            return grid[r1][c1] == diff || grid[r1][c2] == diff;
        }

        // 1D column
        if (cols == 1) {
            return grid[r1][c1] == diff || grid[r2][c1] == diff;
        }

        return mp.getOrDefault(diff, 0) > 0;
    }
}
```

### 💡 Approach 3: 98% beat || O(mn) || Store every elem min & max row/col indices || work on lower, upper segments v.v — [`Solution3548_EqualSumGridPartitionIi_Approach3.java`](./Solution3548_EqualSumGridPartitionIi_Approach3.java)

#### 📝 Explanation

**🔍 Equal Sum Grid Partition II — Detailed Explanation**

Let's walk through the solution step by step, assuming you’re explaining to a beginner or an interviewer. 😊

---

**1. 🧩 Problem Understanding**

* **Grid:** an `m x n` matrix of positive integers.
* **Goal:** Make **one** horizontal **or** vertical cut such that:

  1. Both parts are **non-empty**.
  2. Their sums are **equal**, or can be made equal by **discounting** (removing) **one** cell from **either** part.
  3. If you remove a cell, that section must stay **connected** (4-directionally).
* **Return:** `true` if such a cut exists, else `false`.

---

**2. 🧠 Intuition & Preprocessing**

To enable efficient checking of conditions, we precompute:

1. **rowSum & colSum** and **totalSum** in a single pass:

   * `rowSum[i]` = sum of row `i`.
   * `colSum[j]` = sum of column `j`.
   * `total` = sum of all elements.

2. **Track min/max positions for each value \*\*\*\*\*\*\*\*\*\*\*\*`v`**:

   * We use `Integer[]` arrays instead of HashMaps for performance, because `v ≤ 10^5`.
   * Arrays:

   * **Populate** them while reading the grid:

   * This helps determine whether a value `v = diff` exists and where it lies spatially.

---

**3. ✂️ Horizontal Cut Logic (Row-Wise)**

Loop over `i = 0` to `n-2` (cut between row `i` and `i+1`):

1. Maintain prefix sum: `top += rowSum[i]`, then `bottom = total - top`.
2. If `top == bottom` → ✅ return `true`.
3. Else calculate `diff = |top - bottom|`.
4. Try to remove a cell with value `diff` **from heavier side**:

   * If `top > bottom`: remove from top segment.
   * If `bottom > top`: remove from bottom segment.

**📋 Example**

Let's take a 2×3 matrix:

Total sum = 17

Try cut after row 0:

Check if value `3` exists and can be removed from bottom:

* Yes, `3` is at index (1,1) — **middle of row** → ❌ splitting occurs:

This is no longer connected. Hence, not valid.

**✅ How to Check if Cell Can Be Removed**

To maintain connectedness:

* If section has **multiple rows and columns**: any removal is okay.
* If **only 1 row** (like top is row 0), we can only remove cell at either **start or end** column:

  * i.e., removal allowed only if `minCol[diff] == 0 || maxCol[diff] == m - 1` (border check).
* Similarly, if only **1 column**, we check `minRow[diff] == 0 || maxRow[diff] == n - 1`.
* If you try to remove a cell from middle, it splits the connected region into two (❌ not valid).

---

**4. ✂️ Vertical Cut Logic (Column-Wise)**

Loop over `j = 0` to `m-2`:

1. `left += colSum[j]`, `right = total - left`
2. If equal → ✅ return `true`
3. Else `diff = |left - right|`
4. Remove value `diff` from heavier side if it maintains connectivity:

   * If left side has only 1 column, then check if value `diff` lies at top or bottom (not in middle!)

**📋 Tabular Example**

Grid:

Try vertical cut after column 0:

* Value `2` is at (0,1) — top of right segment → ✅ border → allowed.

---

> Same logic follows for vertical cut using columns and `minCol/maxCol` arrays.

---

**6. 🕒 Time & Space Complexity**

* **Time:** `O(m·n)` for grid scan + `O(m+n)` for all cuts → Total: `O(m·n)`
* **Space:**

  * `O(m + n)` for rowSum and colSum
  * `O(V)` where `V = 10^5` for min/max arrays

---

**7. 🚧 Edge Cases Recap**

* Single row or single column → only border cell removable
* No matching `diff` → return `false`
* Removing from middle causes disconnected section → ❌ invalid
* Both sections must be **non-e**tly&#x20;

---

**Upvote if you understood, before refering to code :>**

_Explanation source: [original post](https://leetcode.com/problems/equal-sum-grid-partition-ii/solutions/6732662/)_

```java
import java.util.*;

public class Solution3548_EqualSumGridPartitionIi_Approach3 {
    public boolean canPartitionGrid(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int MAXV = 100000;
        long totalRowSum = 0L, totalColSum = 0L;

        long[] prefixRowWise = new long[n];
        long[] prefixColWise = new long[m];

        int[] minRow = new int[MAXV + 1];
        int[] maxRow = new int[MAXV + 1];
        int[] minCol = new int[MAXV + 1];
        int[] maxCol = new int[MAXV + 1];

        Arrays.fill(minRow, -1);
        Arrays.fill(maxRow, -1);
        Arrays.fill(minCol, -1);
        Arrays.fill(maxCol, -1);

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                int v = grid[i][j];
                long val = v;

                prefixRowWise[i] += val;
                prefixColWise[j] += val;

                if (minRow[v] == -1) {
                    minRow[v] = maxRow[v] = i;
                    minCol[v] = maxCol[v] = j;
                } else {
                    minRow[v] = Math.min(minRow[v], i);
                    maxRow[v] = Math.max(maxRow[v], i);
                    minCol[v] = Math.min(minCol[v], j);
                    maxCol[v] = Math.max(maxCol[v], j);
                }
            }
        }

        for (long r : prefixRowWise) totalRowSum += r;
        totalColSum = totalRowSum;

        long currentRowUpperSum = 0;
        for (int i = 0; i < n - 1; i++) {
            currentRowUpperSum += prefixRowWise[i];
            long lowerSegmentSum = totalRowSum - currentRowUpperSum;

            if (currentRowUpperSum == lowerSegmentSum) return true;

            if (currentRowUpperSum > lowerSegmentSum) {
                long diff = currentRowUpperSum - lowerSegmentSum;

                if (diff <= MAXV && minRow[(int) diff] != -1) {
                    if (i == 0 || m == 1) {
                        if (diff == grid[0][0] || diff == grid[0][m - 1] || diff == grid[i][0])
                            return true;
                    } else if (minRow[(int) diff] <= i) {
                        return true;
                    }
                }
            } else {
                long diff = lowerSegmentSum - currentRowUpperSum;

                if (diff <= MAXV && maxRow[(int) diff] != -1) {
                    if (i == n - 2 || m == 1) {
                        if (diff == grid[i + 1][0] || diff == grid[i + 1][m - 1] || diff == grid[n - 1][0])
                            return true;
                    } else if (maxRow[(int) diff] > i) {
                        return true;
                    }
                }
            }
        }

        long currentColLeftSum = 0;
        for (int j = 0; j < m - 1; j++) {
            currentColLeftSum += prefixColWise[j];
            long rightSegmentSum = totalColSum - currentColLeftSum;

            if (currentColLeftSum == rightSegmentSum) return true;

            if (currentColLeftSum > rightSegmentSum) {
                long diff = currentColLeftSum - rightSegmentSum;

                if (diff <= MAXV && minCol[(int) diff] != -1) {
                    if (j == 0 || n == 1) {
                        if (diff == grid[0][0] || diff == grid[n - 1][0] || diff == grid[0][j])
                            return true;
                    } else if (minCol[(int) diff] <= j) {
                        return true;
                    }
                }
            } else {
                long diff = rightSegmentSum - currentColLeftSum;

                if (diff <= MAXV && maxCol[(int) diff] != -1) {
                    if (j == m - 2 || n == 1) {
                        if (diff == grid[0][j + 1] || diff == grid[n - 1][j + 1] || diff == grid[0][m - 1])
                            return true;
                    } else if (maxCol[(int) diff] > j) {
                        return true;
                    }
                }
            }
        }

        return false;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3548_EqualSumGridPartitionIi_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_3548_equal_sum_grid_partition_ii/java/Solution3548_EqualSumGridPartitionIi_Approach1Test.java)
- [`Solution3548_EqualSumGridPartitionIi_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_3548_equal_sum_grid_partition_ii/java/Solution3548_EqualSumGridPartitionIi_Approach2Test.java)
- [`Solution3548_EqualSumGridPartitionIi_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_3548_equal_sum_grid_partition_ii/java/Solution3548_EqualSumGridPartitionIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
