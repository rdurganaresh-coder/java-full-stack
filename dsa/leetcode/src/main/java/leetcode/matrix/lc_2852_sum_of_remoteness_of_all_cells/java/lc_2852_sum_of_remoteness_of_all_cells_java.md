<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2852 — Sum of Remoteness of All Cells

### *Matrices & Grids · Array, Hash Table, Depth-First Search, Breadth-First Search, Union-Find, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2852** | 🟡 Medium | Array, Hash Table, Depth-First Search, Breadth-First Search, Union-Find, Matrix | [`Solution2852_SumOfRemotenessOfAllCells_Approach1.java`](./Solution2852_SumOfRemotenessOfAllCells_Approach1.java) · [`Solution2852_SumOfRemotenessOfAllCells_Approach2.java`](./Solution2852_SumOfRemotenessOfAllCells_Approach2.java) · [`Solution2852_SumOfRemotenessOfAllCells_Approach3.java`](./Solution2852_SumOfRemotenessOfAllCells_Approach3.java) | [Open Problem](https://leetcode.com/problems/sum-of-remoteness-of-all-cells/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/sum-of-remoteness-of-all-cells/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2852_SumOfRemotenessOfAllCells_Approach1.java`](./Solution2852_SumOfRemotenessOfAllCells_Approach1.java)

```java
import java.util.*;

public class Solution2852_SumOfRemotenessOfAllCells_Approach1 {

    // Direction arrays for moving up, down, left, right
    private final int[][] dir = { { 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 } };

    public long sumRemoteness(int[][] grid) {
        int n = grid.length;
        // Calculate total sum of all non-blocked cells
        long totalSum = 0;
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                if (grid[row][col] != -1) {
                    totalSum += grid[row][col];
                }
            }
        }

        // Calculate remoteness for each non-blocked cell
        long result = 0;
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                if (grid[row][col] > 0) {
                    // arr[0] = sum of reachable cells
                    // arr[1] = count of reachable cells
                    long[] arr = new long[2];
                    dfs(grid, row, col, arr);

                    // For each reachable cell, add unreachable sum to result
                    // unreachable sum = totalSum - sum of reachable cells
                    result += (totalSum - arr[0]) * arr[1];
                }
            }
        }
        return result;
    }

    // DFS to find sum and count of all cells reachable from (row, col)
    private void dfs(int[][] grid, int row, int col, long[] arr) {
        arr[0] += grid[row][col]; // Add current cell value to sum
        arr[1]++; // Increment reachable cells count
        grid[row][col] = -1; // Mark as visited

        // Explore all 4 directions
        for (int[] d : dir) {
            int newRow = row + d[0];
            int newCol = col + d[1];
            if (isValid(grid, newRow, newCol)) {
                dfs(grid, newRow, newCol, arr);
            }
        }
    }

    // Checks if cell (row, col) is within grid bounds and not blocked/visited
    private boolean isValid(int[][] grid, int row, int col) {
        int n = grid.length;
        return row >= 0 && col >= 0 && row < n && col < n && grid[row][col] > 0;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2852_SumOfRemotenessOfAllCells_Approach2.java`](./Solution2852_SumOfRemotenessOfAllCells_Approach2.java)

```java
import java.util.*;

public class Solution2852_SumOfRemotenessOfAllCells_Approach2 {

    // Direction arrays for moving up, down, left, right
    private final int[][] dir = { { 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 } };

    public long sumRemoteness(int[][] grid) {
        int n = grid.length;
        // Calculate total sum of all non-blocked cells
        long totalSum = 0;
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                if (grid[row][col] != -1) {
                    totalSum += grid[row][col];
                }
            }
        }

        // Calculate remoteness for each non-blocked cell
        long result = 0;
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                if (grid[row][col] > 0) {
                    result += bfs(grid, row, col, totalSum);
                }
            }
        }
        return result;
    }

    // BFS to find sum and count of all cells reachable from (row, col)
    private long bfs(int[][] grid, int row, int col, long totalSum) {
        long compSum = grid[row][col]; // Sum of values in current component
        long compSize = 1; // Number of cells in component
        grid[row][col] = -1; // Mark as visited

        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[] { row, col });

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            // Explore all 4 directions
            for (int[] d : dir) {
                int newRow = d[0] + curr[0];
                int newCol = d[1] + curr[1];
                if (isValid(grid, newRow, newCol)) {
                    queue.add(new int[] { newRow, newCol });
                    compSum += grid[newRow][newCol];
                    compSize++;
                    grid[newRow][newCol] = -1; // Mark as visited
                }
            }
        }
        // Return remoteness value for this component
        return (totalSum - compSum) * compSize;
    }

    // Checks if cell (row, col) is within grid bounds and not blocked/visited
    private boolean isValid(int[][] grid, int row, int col) {
        int n = grid.length;
        return row >= 0 && col >= 0 && row < n && col < n && grid[row][col] > 0;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2852_SumOfRemotenessOfAllCells_Approach3.java`](./Solution2852_SumOfRemotenessOfAllCells_Approach3.java)

```java
import java.util.*;

public class Solution2852_SumOfRemotenessOfAllCells_Approach3 {

    // Direction arrays for moving up, down, left, right
    private final int[][] dir = { { 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 } };

    public long sumRemoteness(int[][] grid) {
        int n = grid.length;
        // Initialize Union-Find data structure with size n*n
        UnionFind uf = new UnionFind(n);

        // First pass: Connect all adjacent non-blocked cells into components
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                // Skip blocked cells
                if (grid[row][col] == -1) continue;

                // For each valid cell, check all 4 adjacent cells
                for (int[] d : dir) {
                    int newRow = d[0] + row;
                    int newCol = d[1] + col;
                    // If adjacent cell is valid, connect it to current cell
                    if (isValid(grid, newRow, newCol)) {
                        // Convert 2D coordinates to 1D index and union them
                        uf.union(
                            getIndex(n, row, col),
                            getIndex(n, newRow, newCol)
                        );
                    }
                }
            }
        }

        // Second pass: Calculate sum of values in each connected component
        long totalSum = 0;
        // Maps component root to its sum
        Map<Integer, Long> compSum = new HashMap<>();
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                if (grid[row][col] == -1) continue;

                // Find the root of current cell's component
                int parent = uf.find(getIndex(n, row, col));
                // Add current cell's value to its component sum
                compSum.put(
                    parent,
                    compSum.getOrDefault(parent, 0L) + grid[row][col]
                );
                // Add to total sum of all values
                totalSum += grid[row][col];
            }
        }

        // Third pass: Calculate remoteness sum
        // For each cell, remoteness = (totalSum - sum of its component)
        long result = 0;
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                if (grid[row][col] == -1) continue;

                // Get sum of current cell's component
                long currCompSum = compSum.get(uf.find(getIndex(n, row, col)));

                result += totalSum - currCompSum;
            }
        }
        return result;
    }

    // UnionFind class to track connected components
    private class UnionFind {

        int[] parent; // parent[i] = -1 means i is a root
        int[] rank;

        UnionFind(int n) {
            parent = new int[n * n];
            rank = new int[n * n];
            // Initialize all cells as individual components
            Arrays.fill(parent, -1);
            Arrays.fill(rank, 1);
        }

        // Find with path compression for better amortized performance
        int find(int index) {
            if (parent[index] == -1) return index;
            return parent[index] = find(parent[index]);
        }

        // Union by linking roots by rank
        void union(int idx1, int idx2) {
            int root1 = find(idx1);
            int root2 = find(idx2);

            if (root1 == root2) return; // Already in same component

            // Make the root with the higher rank the parent of the other root
            if (rank[root1] < rank[root2]) {
                parent[root1] = root2;
            } else if (rank[root1] > rank[root2]) {
                parent[root2] = root1;
            } else {
                parent[root2] = root1;
                rank[root1]++;
            }
        }
    }

    // Converts 2D coordinates to 1D index
    private int getIndex(int n, int row, int col) {
        return row * n + col;
    }

    // Checks if cell (row, col) is within grid bounds and not blocked
    private boolean isValid(int[][] grid, int row, int col) {
        int n = grid.length;
        return (
            row >= 0 && col >= 0 && row < n && col < n && grid[row][col] != -1
        );
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2852_SumOfRemotenessOfAllCells_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_2852_sum_of_remoteness_of_all_cells/java/Solution2852_SumOfRemotenessOfAllCells_Approach1Test.java)
- [`Solution2852_SumOfRemotenessOfAllCells_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_2852_sum_of_remoteness_of_all_cells/java/Solution2852_SumOfRemotenessOfAllCells_Approach2Test.java)
- [`Solution2852_SumOfRemotenessOfAllCells_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_2852_sum_of_remoteness_of_all_cells/java/Solution2852_SumOfRemotenessOfAllCells_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
