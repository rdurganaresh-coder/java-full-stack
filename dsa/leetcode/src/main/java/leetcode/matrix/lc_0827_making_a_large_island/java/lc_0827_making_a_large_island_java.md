<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #827 — Making A Large Island

### *Matrices & Grids · Array, Depth-First Search, Breadth-First Search, Union-Find, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#827** | 🔴 Hard | Array, Depth-First Search, Breadth-First Search, Union-Find, Matrix | [`Solution0827_MakingALargeIsland_Approach1.java`](./Solution0827_MakingALargeIsland_Approach1.java) · [`Solution0827_MakingALargeIsland_Approach2.java`](./Solution0827_MakingALargeIsland_Approach2.java) · [`Solution0827_MakingALargeIsland_Approach3.java`](./Solution0827_MakingALargeIsland_Approach3.java) | [Open Problem](https://leetcode.com/problems/making-a-large-island/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `n x n` binary matrix `grid`. You are allowed to change **at most one** `0` to be `1`.

Return _the size of the largest**island** in_ `grid` _after applying this operation_.

An **island** is a 4-directionally connected group of `1`s.

**Example 1:**
    
    
    **Input:** grid = [[1,0],[0,1]]
    **Output:** 3
    **Explanation:** Change one 0 to 1 and connect two 1s, then we get an island with area = 3.
    

**Example 2:**
    
    
    **Input:** grid = [[1,1],[1,0]]
    **Output:** 4
    **Explanation:** Change the 0 to 1 and make the island bigger, only one island with area = 4.

**Example 3:**
    
    
    **Input:** grid = [[1,1],[1,1]]
    **Output:** 4
    **Explanation:** Can't change any 0 to 1, only one island with area = 4.
    

**Constraints:**

  * `n == grid.length`
  * `n == grid[i].length`
  * `1 <= n <= 500`
  * `grid[i][j]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0827_MakingALargeIsland_Approach1.java`](./Solution0827_MakingALargeIsland_Approach1.java)

```java
import java.util.*;

public class Solution0827_MakingALargeIsland_Approach1 {

    public int largestIsland(int[][] grid) {
        Map<Integer, Integer> islandSizes = new HashMap<>();
        int islandId = 2;

        // Step 1: Mark all islands and calculate their sizes
        for (int currentRow = 0; currentRow < grid.length; ++currentRow) {
            for (
                int currentColumn = 0;
                currentColumn < grid[0].length;
                ++currentColumn
            ) {
                if (grid[currentRow][currentColumn] == 1) {
                    islandSizes.put(
                        islandId,
                        exploreIsland(grid, islandId, currentRow, currentColumn)
                    );
                    ++islandId;
                }
            }
        }

        // If there are no islands, return 1
        if (islandSizes.isEmpty()) {
            return 1;
        }
        // If the entire grid is one island, return its size or size + 1
        if (islandSizes.size() == 1) {
            --islandId;
            return (islandSizes.get(islandId) == grid.length * grid[0].length)
                ? islandSizes.get(islandId)
                : islandSizes.get(islandId) + 1;
        }

        int maxIslandSize = 1;

        // Step 2: Try converting every 0 to 1 and calculate the resulting island size
        for (int currentRow = 0; currentRow < grid.length; ++currentRow) {
            for (
                int currentColumn = 0;
                currentColumn < grid[0].length;
                ++currentColumn
            ) {
                if (grid[currentRow][currentColumn] == 0) {
                    int currentIslandSize = 1;
                    Set<Integer> neighboringIslands = new HashSet<>();

                    // Check down
                    if (
                        currentRow + 1 < grid.length &&
                        grid[currentRow + 1][currentColumn] > 1
                    ) {
                        neighboringIslands.add(
                            grid[currentRow + 1][currentColumn]
                        );
                    }

                    // Check up
                    if (
                        currentRow - 1 >= 0 &&
                        grid[currentRow - 1][currentColumn] > 1
                    ) {
                        neighboringIslands.add(
                            grid[currentRow - 1][currentColumn]
                        );
                    }

                    // Check right
                    if (
                        currentColumn + 1 < grid[0].length &&
                        grid[currentRow][currentColumn + 1] > 1
                    ) {
                        neighboringIslands.add(
                            grid[currentRow][currentColumn + 1]
                        );
                    }

                    // Check left
                    if (
                        currentColumn - 1 >= 0 &&
                        grid[currentRow][currentColumn - 1] > 1
                    ) {
                        neighboringIslands.add(
                            grid[currentRow][currentColumn - 1]
                        );
                    }

                    // Sum the sizes of all unique neighboring islands
                    for (int id : neighboringIslands) {
                        currentIslandSize += islandSizes.get(id);
                    }

                    maxIslandSize = Math.max(maxIslandSize, currentIslandSize);
                }
            }
        }

        return maxIslandSize;
    }

    private int exploreIsland(
        int[][] grid,
        int islandId,
        int currentRow,
        int currentColumn
    ) {
        if (
            currentRow < 0 ||
            currentRow >= grid.length ||
            currentColumn < 0 ||
            currentColumn >= grid[0].length ||
            grid[currentRow][currentColumn] != 1
        ) return 0;

        grid[currentRow][currentColumn] = islandId;
        return (
            1 +
            exploreIsland(grid, islandId, currentRow + 1, currentColumn) +
            exploreIsland(grid, islandId, currentRow - 1, currentColumn) +
            exploreIsland(grid, islandId, currentRow, currentColumn + 1) +
            exploreIsland(grid, islandId, currentRow, currentColumn - 1)
        );
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0827_MakingALargeIsland_Approach2.java`](./Solution0827_MakingALargeIsland_Approach2.java)

```java
import java.util.*;

class DisjointSet {

    public int[] parent;
    public int[] islandSize;

    // Constructor to initialize DSU with `n` elements
    public DisjointSet(int n) {
        parent = new int[n];
        islandSize = new int[n];
        for (int node = 0; node < n; node++) {
            // Each node is its own parent initially with size 1
            parent[node] = node;
            islandSize[node] = 1;
        }
    }

    // Function to find the root of a node with path compression
    public int findRoot(int node) {
        if (parent[node] == node) return node;
        return parent[node] = findRoot(parent[node]); // Path compression
    }

    // Function to union two sets based on size
    public void unionNodes(int nodeA, int nodeB) {
        int rootA = findRoot(nodeA);
        int rootB = findRoot(nodeB);

        // Already in the same set
        if (rootA == rootB) return;

        // Union by size: Attach the smaller island to the larger one
        if (islandSize[rootA] < islandSize[rootB]) {
            // Attach rootA to rootB
            parent[rootA] = rootB;
            // Update size of rootB's island
            islandSize[rootB] += islandSize[rootA];
        } else {
            // Attach rootB to rootA
            parent[rootB] = rootA;
            // Update size of rootA's island
            islandSize[rootA] += islandSize[rootB];
        }
    }
}

public class Solution0827_MakingALargeIsland_Approach2 {

    public int largestIsland(int[][] grid) {
        int rows = grid.length;
        int columns = grid[0].length;

        // Initialize DSU for the entire grid
        DisjointSet ds = new DisjointSet(rows * columns);

        // Direction vectors for traversing up, down, left, and right
        int[] rowDirections = { 1, -1, 0, 0 };
        int[] columnDirections = { 0, 0, 1, -1 };

        // Step 1: Union adjacent `1`s in the grid
        for (int currentRow = 0; currentRow < rows; currentRow++) {
            for (
                int currentColumn = 0;
                currentColumn < columns;
                currentColumn++
            ) {
                if (grid[currentRow][currentColumn] == 1) {
                    // Flatten 2D index to 1D
                    int currentNode = (columns * currentRow) + currentColumn;

                    for (int direction = 0; direction < 4; direction++) {
                        int neighborRow = currentRow + rowDirections[direction];
                        int neighborColumn =
                            currentColumn + columnDirections[direction];

                        // Check bounds and ensure the neighbor is also `1`
                        if (
                            neighborRow >= 0 &&
                            neighborRow < rows &&
                            neighborColumn >= 0 &&
                            neighborColumn < columns &&
                            grid[neighborRow][neighborColumn] == 1
                        ) {
                            int neighborNode =
                                columns * neighborRow + neighborColumn;
                            ds.unionNodes(currentNode, neighborNode);
                        }
                    }
                }
            }
        }

        // Step 2: Calculate the maximum possible island size
        int maxIslandSize = 0;
        // Flag to check if there are any zeros in the grid
        boolean hasZero = false;
        // To store unique roots for a `0`'s neighbors
        Set<Integer> uniqueRoots = new HashSet<>();

        for (int currentRow = 0; currentRow < rows; currentRow++) {
            for (
                int currentColumn = 0;
                currentColumn < columns;
                currentColumn++
            ) {
                if (grid[currentRow][currentColumn] == 0) {
                    hasZero = true;
                    // Start with the flipped `0`
                    int currentIslandSize = 1;

                    for (int direction = 0; direction < 4; direction++) {
                        int neighborRow = currentRow + rowDirections[direction];
                        int neighborColumn =
                            currentColumn + columnDirections[direction];

                        // Check bounds and ensure the neighbor is `1`
                        if (
                            neighborRow >= 0 &&
                            neighborRow < rows &&
                            neighborColumn >= 0 &&
                            neighborColumn < columns &&
                            grid[neighborRow][neighborColumn] == 1
                        ) {
                            int neighborNode =
                                columns * neighborRow + neighborColumn;
                            int root = ds.findRoot(neighborNode);
                            uniqueRoots.add(root);
                        }
                    }

                    // Sum up the sizes of unique neighboring islands
                    for (int root : uniqueRoots) {
                        currentIslandSize += ds.islandSize[root];
                    }

                    // Clear the set for the next `0`
                    uniqueRoots.clear();

                    // Update the result with the largest island size found
                    maxIslandSize = Math.max(maxIslandSize, currentIslandSize);
                }
            }
        }

        // If there are no zeros, the largest island is the entire grid
        if (!hasZero) return rows * columns;

        return maxIslandSize;
    }
}
```

### 💡 Approach 3: Islands size Tracking with ID | Explained | C++ | JAVA | Python | 100% BEATS — [`Solution0827_MakingALargeIsland_Approach3.java`](./Solution0827_MakingALargeIsland_Approach3.java)

#### 📝 Explanation

**Intuition & Code Flow**
1. **Tag Islands** → DFS assigns IDs (2,3,4...) and tracks sizes in `key[]`
2. **Check Flips** → For each '0', sum unique neighbor island sizes using sign-flip trick

---

**🎨 **Example Walkthrough**

**Original Grid**

**Key Array**: `[3, 1, 2]` (ID 2🟢=3, ID3🔵=1, ID4🟠=3)

**Flip Center '0' (1,1)**
Neighbors: 🟢 (up), 🟢 (left), 🟠 (down)
**Sum**: 3(🟢) + 3(🟠) + 1(flip) = **7**

---

**🚨 **Edge Cases**

1. **All Water (0s)** → Max size = 1

2. **All Land (1s)** → Max size = n²

---

**🔄 **Sign-Flip Trick Explained**

- **Step 1**: Add neighbor island size → mark as negative (prevents re-counting)
- **Step 2**: Reset signs → restore original values for next flip checks

---

**🚀 **Code Structure**

**Time**: O(n²) → Two grid passes
**Space**: O(n²) → DFS stack (worst case)

_Explanation source: [original post](https://leetcode.com/problems/making-a-large-island/solutions/6350758/)_

```java
import java.util.*;

public class Solution0827_MakingALargeIsland_Approach3 {
    private static final int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int largestIsland(int[][] grid) {
        int n = grid.length;
        List<Integer> key = new ArrayList<>();
        int id = 2;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    int size = dfs(grid, i, j, id);
                    key.add(size);
                    id++;
                }
            }
        }

        if (key.isEmpty()) return 1;

        int max = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    Set<Integer> seen = new HashSet<>();
                    int sum = 1;
                    for (int[] dir : dirs) {
                        int ni = i + dir[0];
                        int nj = j + dir[1];
                        if (ni >= 0 && ni < n && nj >= 0 && nj < n && grid[ni][nj] >= 2) {
                            int islandId = grid[ni][nj];
                            if (!seen.contains(islandId)) {
                                sum += key.get(islandId - 2);
                                seen.add(islandId);
                            }
                        }
                    }
                    max = Math.max(max, sum);
                }
            }
        }

        return max == 0 ? n * n : max;
    }

    private int dfs(int[][] grid, int i, int j, int id) {
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length || grid[i][j] != 1) {
            return 0;
        }
        grid[i][j] = id;
        int count = 1;
        for (int[] dir : dirs) {
            count += dfs(grid, i + dir[0], j + dir[1], id);
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0827_MakingALargeIsland_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0827_making_a_large_island/java/Solution0827_MakingALargeIsland_Approach1Test.java)
- [`Solution0827_MakingALargeIsland_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0827_making_a_large_island/java/Solution0827_MakingALargeIsland_Approach2Test.java)
- [`Solution0827_MakingALargeIsland_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_0827_making_a_large_island/java/Solution0827_MakingALargeIsland_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
