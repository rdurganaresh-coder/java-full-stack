<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1765 — Map of Highest Peak

### *Matrices & Grids · Array, Breadth-First Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1765** | 🟡 Medium | Array, Breadth-First Search, Matrix | [`Solution1765_MapOfHighestPeak_Approach1.java`](./Solution1765_MapOfHighestPeak_Approach1.java) · [`Solution1765_MapOfHighestPeak_Approach2.java`](./Solution1765_MapOfHighestPeak_Approach2.java) · [`Solution1765_MapOfHighestPeak_Approach3.java`](./Solution1765_MapOfHighestPeak_Approach3.java) | [Open Problem](https://leetcode.com/problems/map-of-highest-peak/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer matrix `isWater` of size `m x n` that represents a map of **land** and **water** cells.

  * If `isWater[i][j] == 0`, cell `(i, j)` is a **land** cell.
  * If `isWater[i][j] == 1`, cell `(i, j)` is a **water** cell.



You must assign each cell a height in a way that follows these rules:

  * The height of each cell must be non-negative.
  * If the cell is a **water** cell, its height must be `0`.
  * Any two adjacent cells must have an absolute height difference of **at most** `1`. A cell is adjacent to another cell if the former is directly north, east, south, or west of the latter (i.e., their sides are touching).



Find an assignment of heights such that the maximum height in the matrix is **maximized**.

Return _an integer matrix_`height` _of size_`m x n` _where_`height[i][j]`_is cell_`(i, j)`_'s height. If there are multiple solutions, return**any** of them_.

**Example 1:**

**![](./images/lc_1765_map_of_highest_peak_img1.png)**
    
    
    **Input:** isWater = [[0,1],[0,0]]
    **Output:** [[1,0],[2,1]]
    **Explanation:** The image shows the assigned heights of each cell.
    The blue cell is the water cell, and the green cells are the land cells.
    

**Example 2:**

**![](./images/lc_1765_map_of_highest_peak_img2.png)**
    
    
    **Input:** isWater = [[0,0,1],[1,0,0],[0,0,0]]
    **Output:** [[1,1,0],[0,1,1],[1,2,2]]
    **Explanation:** A height of 2 is the maximum possible height of any assignment.
    Any height assignment that has a maximum height of 2 while still meeting the rules will also be accepted.
    

**Constraints:**

  * `m == isWater.length`
  * `n == isWater[i].length`
  * `1 <= m, n <= 1000`
  * `isWater[i][j]` is `0` or `1`.
  * There is at least **one** water cell.



**Note:** This question is the same as 542: [https://leetcode.com/problems/01-matrix/](https://leetcode.com/problems/01-matrix/description/)

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1765_MapOfHighestPeak_Approach1.java`](./Solution1765_MapOfHighestPeak_Approach1.java)

```java
import java.util.*;

public class Solution1765_MapOfHighestPeak_Approach1 {

    public int[][] highestPeak(int[][] isWater) {
        int[] dx = { 0, 0, 1, -1 }; // Horizontal movement: right, left, down, up
        int[] dy = { 1, -1, 0, 0 }; // Vertical movement corresponding to dx

        int rows = isWater.length;
        int columns = isWater[0].length;

        // Initialize the height matrix with -1 (unprocessed cells)
        int[][] cellHeights = new int[rows][columns];
        for (int[] row : cellHeights) {
            Arrays.fill(row, -1);
        }

        // Queue to perform breadth-first search
        Queue<int[]> cellQueue = new LinkedList<>();

        // Add all water cells to the queue and set their height to 0
        for (int x = 0; x < rows; x++) {
            for (int y = 0; y < columns; y++) {
                if (isWater[x][y] == 1) {
                    cellQueue.add(new int[] { x, y });
                    cellHeights[x][y] = 0;
                }
            }
        }

        int heightOfNextLayer = 1; // Initial height for land cells adjacent to water

        // Perform BFS
        while (!cellQueue.isEmpty()) {
            int layerSize = cellQueue.size();

            // Iterate through all cells in the current layer
            for (int i = 0; i < layerSize; i++) {
                int[] currentCell = cellQueue.poll();

                // Check all four possible directions for neighboring cells
                for (int d = 0; d < 4; d++) {
                    int neighborX = currentCell[0] + dx[d];
                    int neighborY = currentCell[1] + dy[d];

                    // Check if the neighbor is valid and unprocessed
                    if (
                        isValidCell(neighborX, neighborY, rows, columns) &&
                        cellHeights[neighborX][neighborY] == -1
                    ) {
                        cellHeights[neighborX][neighborY] = heightOfNextLayer;
                        cellQueue.add(new int[] { neighborX, neighborY });
                    }
                }
            }
            heightOfNextLayer++; // Increment height for the next layer
        }

        return cellHeights;
    }

    // Function to check if a cell is within the grid boundaries
    private boolean isValidCell(int x, int y, int rows, int columns) {
        return x >= 0 && y >= 0 && x < rows && y < columns;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1765_MapOfHighestPeak_Approach2.java`](./Solution1765_MapOfHighestPeak_Approach2.java)

```java
import java.util.*;

public class Solution1765_MapOfHighestPeak_Approach2 {

    public int[][] highestPeak(int[][] isWater) {
        int rows = isWater.length;
        int columns = isWater[0].length;
        final int INF = rows * columns; // Large value to represent uninitialized heights

        // Initialize the cellHeights matrix with INF (unprocessed cells)
        int[][] cellHeights = new int[rows][columns];
        for (int[] row : cellHeights) {
            Arrays.fill(row, INF);
        }

        // Set the height of water cells to 0
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < columns; col++) {
                if (isWater[row][col] == 1) {
                    cellHeights[row][col] = 0; // Water cells have height 0
                }
            }
        }

        // Forward pass: updating heights based on top and left neighbors
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < columns; col++) {
                int minNeighborDistance = INF; // Initialize minimum neighbor distance

                // Check the cell above
                int neighborRow = row - 1;
                int neighborCol = col;
                if (isValidCell(neighborRow, neighborCol, rows, columns)) {
                    minNeighborDistance = Math.min(
                        minNeighborDistance,
                        cellHeights[neighborRow][neighborCol]
                    );
                }

                // Check the cell to the left
                neighborRow = row;
                neighborCol = col - 1;
                if (isValidCell(neighborRow, neighborCol, rows, columns)) {
                    minNeighborDistance = Math.min(
                        minNeighborDistance,
                        cellHeights[neighborRow][neighborCol]
                    );
                }

                // Set the current cell's height as the minimum of its neighbors + 1
                cellHeights[row][col] = Math.min(
                    cellHeights[row][col],
                    minNeighborDistance + 1
                );
            }
        }

        // Backward pass: updating heights based on bottom and right neighbors
        for (int row = rows - 1; row >= 0; row--) {
            for (int col = columns - 1; col >= 0; col--) {
                int minNeighborDistance = INF; // Initialize minimum neighbor distance

                // Check the cell below
                int neighborRow = row + 1;
                int neighborCol = col;
                if (isValidCell(neighborRow, neighborCol, rows, columns)) {
                    minNeighborDistance = Math.min(
                        minNeighborDistance,
                        cellHeights[neighborRow][neighborCol]
                    );
                }

                // Check the cell to the right
                neighborRow = row;
                neighborCol = col + 1;
                if (isValidCell(neighborRow, neighborCol, rows, columns)) {
                    minNeighborDistance = Math.min(
                        minNeighborDistance,
                        cellHeights[neighborRow][neighborCol]
                    );
                }

                // Set the current cell's height as the minimum of its neighbors + 1
                cellHeights[row][col] = Math.min(
                    cellHeights[row][col],
                    minNeighborDistance + 1
                );
            }
        }

        return cellHeights; // Return the calculated cell heights
    }

    // Function to check if a cell is within grid bounds
    private boolean isValidCell(int row, int col, int rows, int columns) {
        return row >= 0 && col >= 0 && row < rows && col < columns;
    }
}
```

### 💡 Approach 3: Beats 98.29% | Without BFS | With BFS | Matrix | Solution for LeetCode#1765 — [`Solution1765_MapOfHighestPeak_Approach3.java`](./Solution1765_MapOfHighestPeak_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem asks to assign heights to cells in a grid, where water cells have height 0 and land cells have positive heights. The height of each land cell should be the minimum distance to the nearest water cell. This suggests using a breadth-first search (BFS) approach starting from all water cells simultaneously.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Initialize a matrix with the same dimensions as the input, setting water cells to 0 and land cells to -1 (unvisited).
2. Create a queue and add all water cell coordinates to it.
3. Perform BFS:
	- For each cell in the queue, check its four adjacent cells.
	- If an adjacent cell is within bounds and unvisited (height -1), set its height to the current cell's height + 1.
	- Add the newly visited cell to the queue.
4. Continue until the queue is empty, which means all cells have been assigned a height.

**Complexity**

- Time complexity: O(m * n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(m * n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Code Option-01**

**Code Option-02: No BFS**

_Explanation source: [original post](https://leetcode.com/problems/map-of-highest-peak/solutions/6312989/)_

```java
import java.util.*;

public class Solution1765_MapOfHighestPeak_Approach3 {
    public int[][] highestPeak(int[][] isWater) {
        int m=isWater.length;
        int n=isWater[0].length;

        // Initialize result matrix with same dimensions as input
        int[][] matrix=new int[m][n];

        // Queue to perform BFS
        Queue<int[]> que=new LinkedList<>();


        // Initialize matrix and queue
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(isWater[i][j]==1){
                    // Water cells have height 0 and are added to queue
                    que.add(new int[]{i,j});
                }
                else{
                    // Mark land cells as unvisited (-1)
                    matrix[i][j]=-1;
                }
            }
        }


        // Possible directions: right, left, down, up
        int[][] directions={ {0,1}, {0,-1}, {1,0}, {-1,0} };

        //BFS Traverse
        while(!que.isEmpty()){
            int[] arr=que.poll();
            int r=arr[0];
            int c=arr[1];

            // Check all adjacent cells
            for(int[] dir:directions){
                int nr=r+dir[0];
                int nc=c+dir[1];

                // If adjacent cell is within boundary and unvisited
                if(nr>=0 && nr<m && nc>=0 && nc<n && matrix[nr][nc]==-1){
                    // Set height to 1 more than current cell
                    matrix[nr][nc]=matrix[r][c]+1;  

                    // Add to queue for further exploration
                    que.add(new int[]{nr,nc});      
                } 
            }
        }

        return matrix;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1765_MapOfHighestPeak_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_1765_map_of_highest_peak/java/Solution1765_MapOfHighestPeak_Approach1Test.java)
- [`Solution1765_MapOfHighestPeak_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_1765_map_of_highest_peak/java/Solution1765_MapOfHighestPeak_Approach2Test.java)
- [`Solution1765_MapOfHighestPeak_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_1765_map_of_highest_peak/java/Solution1765_MapOfHighestPeak_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
