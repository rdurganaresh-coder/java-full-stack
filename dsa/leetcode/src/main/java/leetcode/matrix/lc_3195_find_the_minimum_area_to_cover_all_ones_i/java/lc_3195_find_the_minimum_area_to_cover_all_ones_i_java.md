<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #3195 — Find the Minimum Area to Cover All Ones I

### *Matrices & Grids · Array, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3195** | 🟡 Medium | Array, Matrix | [`Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach1.java`](./Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach1.java) · [`Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach2.java`](./Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach2.java) · [`Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach3.java`](./Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-minimum-area-to-cover-all-ones-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D **binary** array `grid`. Find a rectangle with horizontal and vertical sides with the**smallest** area, such that all the 1's in `grid` lie inside this rectangle.

Return the **minimum** possible area of the rectangle.

**Example 1:**

**Input:** grid = [[0,1,0],[1,0,1]]

**Output:** 6

**Explanation:**

![](./images/lc_3195_find_the_minimum_area_to_cover_all_ones_i_img1.png)

The smallest rectangle has a height of 2 and a width of 3, so it has an area of `2 * 3 = 6`.

**Example 2:**

**Input:** grid = [[1,0],[0,0]]

**Output:** 1

**Explanation:**

![](./images/lc_3195_find_the_minimum_area_to_cover_all_ones_i_img2.png)

The smallest rectangle has both height and width 1, so its area is `1 * 1 = 1`.

**Constraints:**

  * `1 <= grid.length, grid[i].length <= 1000`
  * `grid[i][j]` is either 0 or 1.
  * The input is generated such that there is at least one 1 in `grid`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach1.java`](./Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach1.java)

```java
import java.util.*;

public class Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach1 {

    public int minimumArea(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int min_i = n;
        int max_i = 0;
        int min_j = m;
        int max_j = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1) {
                    min_i = Math.min(min_i, i);
                    max_i = Math.max(max_i, i);
                    min_j = Math.min(min_j, j);
                    max_j = Math.max(max_j, j);
                }
            }
        }
        return (max_i - min_i + 1) * (max_j - min_j + 1);
    }
}
```

### 💡 Approach 2: Minimum Area to Cover All Ones | 100% Beat | Efficient |Java | C++ | C | C# | Python3 | JS | TS | Go — [`Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach2.java`](./Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The goal is to find the smallest rectangle that covers all the 1’s in the grid.

When we think about it, such a rectangle is completely determined by:
- The topmost row that contains a 1.
- The bottommost row that contains a 1.
- The leftmost column that contains a 1.
- The rightmost column that contains a 1.

Once we know these boundaries, the rectangle is fixed, and its area is simply:
- height × width = (maxRow - minRow + 1) × (maxCol - minCol + 1)
**Approach**

<!-- Describe your approach to solving the problem. -->
- Initialize boundaries
  - Set minRow to the maximum possible row index (start with grid.length).
  - Set maxRow to -1.
  - Set minCol to the maximum possible column index (start with grid[0].length).
  - Set maxCol to -1.

- Traverse the grid
  - For every cell (i, j) in the grid:
    - If grid[i][j] == 1:
      - Update minRow = min(minRow, i)
      - Update maxRow = max(maxRow, i)
      - Update minCol = min(minCol, j)
      - Update maxCol = max(maxCol, j)

- Compute dimensions
  - Height = (maxRow - minRow + 1)
  - Width = (maxCol - minCol + 1)

- Return area
  - Area = height × width
**Complexity**

- Time complexity: O (rows*column)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O (1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-minimum-area-to-cover-all-ones-i/solutions/7108030/)_

```java
import java.util.*;

public class Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach2 {
    public int minimumArea(int[][] grid) {
        int minRow = grid.length, maxRow = -1;
        int minCol = grid[0].length, maxCol = -1;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) {
                    minRow = Math.min(minRow, i);
                    maxRow = Math.max(maxRow, i);
                    minCol = Math.min(minCol, j);
                    maxCol = Math.max(maxCol, j);
                }
            }
        }

        return (maxRow - minRow + 1) * (maxCol - minCol + 1);
    }
}
```

### 💡 Approach 3: simple — [`Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach3.java`](./Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach3.java)

```java
import java.util.*;

public class Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach3 {
    public int minimumArea(int[][] grid) {
        int n=grid.length;
        int m= grid[0].length;

        int sr=n-1,er=0,sc=m-1,ec=0;

        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                if(grid[i][j]==1) {
                    sr=Math.min(sr,i);
                    er=Math.max(er,i);

                    sc=Math.min(sc,j);
                    ec=Math.max(ec,j);
                }
            }
        }

        int height=er-sr+1;
        int breadth=ec-sc+1;

        return height*breadth;

    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_3195_find_the_minimum_area_to_cover_all_ones_i/java/Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach1Test.java)
- [`Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_3195_find_the_minimum_area_to_cover_all_ones_i/java/Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach2Test.java)
- [`Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_3195_find_the_minimum_area_to_cover_all_ones_i/java/Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
