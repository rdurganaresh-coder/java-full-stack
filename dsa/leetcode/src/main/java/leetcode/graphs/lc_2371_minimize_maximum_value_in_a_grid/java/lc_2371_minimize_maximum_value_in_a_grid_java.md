<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #2371 — Minimize Maximum Value in a Grid

### *Graphs & Shortest Path · Array, Union-Find, Graph Theory, Topological Sort, Sorting, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2371** | 🔴 Hard | Array, Union-Find, Graph Theory, Topological Sort, Sorting, Matrix | [`Solution2371_MinimizeMaximumValueInAGrid_Approach1.java`](./Solution2371_MinimizeMaximumValueInAGrid_Approach1.java) · [`Solution2371_MinimizeMaximumValueInAGrid_Approach2.java`](./Solution2371_MinimizeMaximumValueInAGrid_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimize-maximum-value-in-a-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/minimize-maximum-value-in-a-grid/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2371_MinimizeMaximumValueInAGrid_Approach1.java`](./Solution2371_MinimizeMaximumValueInAGrid_Approach1.java)

```java
import java.util.*;

public class Solution2371_MinimizeMaximumValueInAGrid_Approach1 {

    public int[][] minScore(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        // Create a list to store the values of the matrix and their indices.
        List<int[]> nums = new ArrayList<>();

        // Create arrays to store the minimum values for every row and column.
        int[] rowMax = new int[rows];
        int[] colMax = new int[cols];
        Arrays.fill(rowMax, 1);
        Arrays.fill(colMax, 1);

        // Populate the nums list with grid values and their positions.
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                nums.add(new int[] { grid[i][j], i, j });
            }
        }

        // Sort nums by the grid values in ascending order.
        nums.sort((a, b) -> Integer.compare(a[0], b[0]));

        // Assign ranks to each cell based on the sorting.
        for (int[] num : nums) {
            int value = num[0];
            int x = num[1];
            int y = num[2];

            // Determine the new value as the max of the current row and column.
            int newValue = Math.max(rowMax[x], colMax[y]);
            grid[x][y] = newValue;

            // Update rowMax and colMax for the next values.
            rowMax[x] = newValue + 1;
            colMax[y] = newValue + 1;
        }

        return grid;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2371_MinimizeMaximumValueInAGrid_Approach2.java`](./Solution2371_MinimizeMaximumValueInAGrid_Approach2.java)

```java
import java.util.*;

public class Solution2371_MinimizeMaximumValueInAGrid_Approach2 {

    public int[][] minScore(int[][] grid) {
        // Get size of the grid
        int rowSize = grid.length, colSize = grid[0].length;

        // Initialize PriorityQueue to store elements with their values and coordinates
        PriorityQueue<int[]> min_heap = new PriorityQueue<>(
            (a, b) -> a[0] - b[0]
        );

        // Initialize arrays to keep track of maximum values assigned
        int[] rows = new int[rowSize];
        int[] cols = new int[colSize];
        for (int i = 0; i < rowSize; i++) rows[i] = 1;
        for (int j = 0; j < colSize; j++) cols[j] = 1;

        // Populate the heap with all elements of the grid
        for (int i = 0; i < rowSize; i++) {
            for (int j = 0; j < colSize; j++) {
                min_heap.offer(new int[] { grid[i][j], i, j });
            }
        }

        // Process elements in ascending order of their values
        while (!min_heap.isEmpty()) {
            int[] element = min_heap.poll();
            int value = element[0];
            int row = element[1];
            int col = element[2];

            // Determine the smallest assignable value based on rows and cols constraints
            int val = Math.max(rows[row], cols[col]);
            grid[row][col] = val;

            // Update rows and cols arrays with the next possible value for each row and column
            rows[row] = val + 1;
            cols[col] = val + 1;
        }

        return grid;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2371_MinimizeMaximumValueInAGrid_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_2371_minimize_maximum_value_in_a_grid/java/Solution2371_MinimizeMaximumValueInAGrid_Approach1Test.java)
- [`Solution2371_MinimizeMaximumValueInAGrid_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_2371_minimize_maximum_value_in_a_grid/java/Solution2371_MinimizeMaximumValueInAGrid_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
