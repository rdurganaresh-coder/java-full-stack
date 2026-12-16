<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1030 — Matrix Cells in Distance Order

### *Matrices & Grids · Array, Math, Geometry, Sorting, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1030** | 🟢 Easy | Array, Math, Geometry, Sorting, Matrix | [`Solution1030_MatrixCellsInDistanceOrder_Approach1.java`](./Solution1030_MatrixCellsInDistanceOrder_Approach1.java) · [`Solution1030_MatrixCellsInDistanceOrder_Approach2.java`](./Solution1030_MatrixCellsInDistanceOrder_Approach2.java) | [Open Problem](https://leetcode.com/problems/matrix-cells-in-distance-order/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given four integers `row`, `cols`, `rCenter`, and `cCenter`. There is a `rows x cols` matrix and you are on the cell with the coordinates `(rCenter, cCenter)`.

Return _the coordinates of all cells in the matrix, sorted by their**distance** from _`(rCenter, cCenter)`_from the smallest distance to the largest distance_. You may return the answer in **any order** that satisfies this condition.

The **distance** between two cells `(r_1, c_1)` and `(r_2, c_2)` is `|r_1 - r_2| + |c_1 - c_2|`.

**Example 1:**
    
    
    **Input:** rows = 1, cols = 2, rCenter = 0, cCenter = 0
    **Output:** [[0,0],[0,1]]
    **Explanation:** The distances from (0, 0) to other cells are: [0,1]
    

**Example 2:**
    
    
    **Input:** rows = 2, cols = 2, rCenter = 0, cCenter = 1
    **Output:** [[0,1],[0,0],[1,1],[1,0]]
    **Explanation:** The distances from (0, 1) to other cells are: [0,1,1,2]
    The answer [[0,1],[1,1],[0,0],[1,0]] would also be accepted as correct.
    

**Example 3:**
    
    
    **Input:** rows = 2, cols = 3, rCenter = 1, cCenter = 2
    **Output:** [[1,2],[0,2],[1,1],[0,1],[1,0],[0,0]]
    **Explanation:** The distances from (1, 2) to other cells are: [0,1,1,2,2,3]
    There are other answers that would also be accepted as correct, such as [[1,2],[1,1],[0,2],[1,0],[0,1],[0,0]].
    

**Constraints:**

  * `1 <= rows, cols <= 100`
  * `0 <= rCenter < rows`
  * `0 <= cCenter < cols`

---

## ☕ Java Solutions

### 💡 Approach 1: Java | 2ms 100% O(max_dist^2) | Equal distance diamond patterns | No sorting | Explanation — [`Solution1030_MatrixCellsInDistanceOrder_Approach1.java`](./Solution1030_MatrixCellsInDistanceOrder_Approach1.java)

#### 📝 Explanation

This code will usually run in 3ms, but about &frac13; of my submits will run in 2ms.

*Update 2025:*  If you want to see my updated solution with this approach, plus 3 other approaches, with more formalized explations and analyses, with all approaches having sample code in Java, C++, and Python, then see my [updated post here](https://leetcode.com/problems/matrix-cells-in-distance-order/solutions/6432773/c-java-python3-4-approaches-sort-counting-sort-bfs-contour/).  But the code in this post is faster.

Cells at equal distance from the start point r0,c0 will form concentric nested diamond-shaped paths of cells in the matrix, as seen in the diagram below.  This code follows the four sides of these diamond-shaped paths, adding valid cells' row and column to the result.  Then move to the next outward diamond-shape path which will have a distance value of one more than the previous inner diamond-shape path.

In the diagram below, the digits within the grid represent the distance of each cell from the r0,c0 start cell.  The colored diamond-shapes are paths through cells of equal distance.  Some of the larger diamond-shaped paths are not shown in the diagram because the full pattern became too hard on my eyes.

The order for processing the sides of the diamond-shapes, and the direction of processing the side, is listed below as a series of paths between vertices of a diamond-shape:
1. top to left
2. left to bottom
3. bottom to right
4. right to top

Each side of the diamond-shaped path has its own section within the code below.

_Explanation source: [original post](https://leetcode.com/problems/matrix-cells-in-distance-order/solutions/1094639/)_

```java
import java.util.*;

public class Solution1030_MatrixCellsInDistanceOrder_Approach1 {
    public int[][] allCellsDistOrder(int R, int C, int r0, int c0) {
        int[][] result = new int[R * C][];
        result[0] = new int[] {r0, c0};            // Add start point r0,c0 which has distance 0.
        int resultIdx = 1;
        int lim = Math.max( r0, R-r0-1 ) + Math.max( c0, C-c0-1 );
		                                           // lim is highest distance value.
        for (int dist = 1; dist <= lim; dist++) {  // Process 'lim' diamond-shapes having distance 'dist'.
            int r = r0 - dist;
            int c = c0;
            // Diamond side: Top Left
            for (int count = dist; count > 0; count--) {    
                if (r >= 0 && c >= 0)  result[resultIdx++] = new int[] {r, c};
                r++;
                c--;
            }
            
            // Diamond side: Left Bottom
            for (int count = dist; count > 0; count--) {
                if (r < R && c >= 0)  result[resultIdx++] = new int[] {r, c};
                r++;
                c++;
            }
            
            // Diamond side: Bottom Right
            for (int count = dist; count > 0; count--) {
                if (r < R && c < C)  result[resultIdx++] = new int[] {r, c};
                r--;
                c++;
            }
            
            // Diamond side: Right Top
            for (int count = dist; count > 0; count--) {
                if (r >= 0 && c < C)  result[resultIdx++] = new int[] {r, c};
                r--;
                c--;
            }
        }
        return result;
    }
}
```

### 💡 Approach 2: Easy to understand solution | Java — [`Solution1030_MatrixCellsInDistanceOrder_Approach2.java`](./Solution1030_MatrixCellsInDistanceOrder_Approach2.java)

#### 📝 Explanation

**Complexity**

- Time complexity: O((m * n) log (m * n))

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(m*n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/matrix-cells-in-distance-order/solutions/7501216/)_

```java
import java.util.*;

class Pair {
    private int row;
    private int col;
    private int distance;

    public Pair(int row, int col, int distance) {
        this.row = row;
        this.col = col;
        this.distance = distance;
    }

    public int getRow() {
        return this.row;
    }

    public int getCol() {
        return this.col;
    }

    public int getDist() {
        return this.distance;
    }

    public void setDistance(int d) {
        this.distance = d;
    }
}

public class Solution1030_MatrixCellsInDistanceOrder_Approach2 {
    public int[][] allCellsDistOrder(int rows, int cols, int rCenter, int cCenter) {
        List<Pair> cordinates = new ArrayList<>();
        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                cordinates.add(new Pair(i, j, 0));
            }
        }
        
        for(Pair pair : cordinates) {
            int row = pair.getRow();
            int col = pair.getCol();
            int dist = pair.getDist();

            dist = Math.abs(rCenter - row) + Math.abs(cCenter - col);
            pair.setDistance(dist);
        }

        Collections.sort(cordinates, new Comparator<Pair>() {
            @Override 
            public int compare(Pair p1, Pair p2) {
                return p1.getDist() - p2.getDist();
            }
        });

        int[][] result = new int[rows * cols][2];
        int index = 0;

        for(Pair pair : cordinates) {
            int row = pair.getRow();
            int col = pair.getCol();

            result[index][0] = row;
            result[index][1] = col;

            index++;
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1030_MatrixCellsInDistanceOrder_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_1030_matrix_cells_in_distance_order/java/Solution1030_MatrixCellsInDistanceOrder_Approach1Test.java)
- [`Solution1030_MatrixCellsInDistanceOrder_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_1030_matrix_cells_in_distance_order/java/Solution1030_MatrixCellsInDistanceOrder_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
