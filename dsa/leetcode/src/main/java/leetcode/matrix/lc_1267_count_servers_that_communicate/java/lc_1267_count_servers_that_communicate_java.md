<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1267 — Count Servers that Communicate

### *Matrices & Grids · Array, Depth-First Search, Breadth-First Search, Union-Find, Matrix, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1267** | 🟡 Medium | Array, Depth-First Search, Breadth-First Search, Union-Find, Matrix, Counting | [`Solution1267_CountServersThatCommunicate_Approach1.java`](./Solution1267_CountServersThatCommunicate_Approach1.java) · [`Solution1267_CountServersThatCommunicate_Approach2.java`](./Solution1267_CountServersThatCommunicate_Approach2.java) · [`Solution1267_CountServersThatCommunicate_Approach3.java`](./Solution1267_CountServersThatCommunicate_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-servers-that-communicate/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a map of a server center, represented as a `m * n` integer matrix `grid`, where 1 means that on that cell there is a server and 0 means that it is no server. Two servers are said to communicate if they are on the same row or on the same column.  
  
Return the number of servers that communicate with any other server.

**Example 1:**

![](./images/lc_1267_count_servers_that_communicate_img1.jpg)
    
    
    **Input:** grid = [[1,0],[0,1]]
    **Output:** 0
    **Explanation:** No servers can communicate with others.

**Example 2:**

**![](./images/lc_1267_count_servers_that_communicate_img2.jpg)**
    
    
    **Input:** grid = [[1,0],[1,1]]
    **Output:** 3
    **Explanation:** All three servers can communicate with at least one other server.
    

**Example 3:**

![](./images/lc_1267_count_servers_that_communicate_img3.jpg)
    
    
    **Input:** grid = [[1,1,0,0],[0,0,1,0],[0,0,1,0],[0,0,0,1]]
    **Output:** 4
    **Explanation:** The two servers in the first row can communicate with each other. The two servers in the third column can communicate with each other. The server at right bottom corner can't communicate with any other server.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m <= 250`
  * `1 <= n <= 250`
  * `grid[i][j] == 0 or 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1267_CountServersThatCommunicate_Approach1.java`](./Solution1267_CountServersThatCommunicate_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Count once, then look up**

Looking along a server's row and column costs $$O(m + n)$$, so $$O(mn(m + n))$$ total. But every server on a row gets the same answer about that row, and the same holds for columns. So we count the servers on each row and each column first. After that, a server needs no scan, only its two counts. In example 3:

Both counts are sums of cells:

**One comparison decides**

A server is counted once on its row and once on its column. If it's alone on both, the two counts add up to exactly , so any sum above  means company:

Four servers count, which is the answer.

**Complexity**

- Time: $$O(mn)$$
- Space: $$O(m + n)$$ for the counts

_Explanation source: [original post](https://leetcode.com/problems/count-servers-that-communicate/solutions/8605073/)_

```java
import java.util.*;

public class Solution1267_CountServersThatCommunicate_Approach1 {

    public int countServers(int[][] grid) {
        int numRows = grid.length;
        int numCols = numRows > 0 ? grid[0].length : 0;
        int communicableServersCount = 0;

        // Traverse through the grid
        for (int row = 0; row < numRows; ++row) {
            for (int col = 0; col < numCols; ++col) {
                if (grid[row][col] == 1) {
                    boolean canCommunicate = false;

                    // Check for communication in the same row
                    for (int otherCol = 0; otherCol < numCols; ++otherCol) {
                        if (otherCol != col && grid[row][otherCol] == 1) {
                            canCommunicate = true;
                            break;
                        }
                    }

                    // If a server was found in the same row, increment
                    // communicableServersCount
                    if (canCommunicate) {
                        communicableServersCount++;
                    } else {
                        // Check for communication in the same column
                        for (int otherRow = 0; otherRow < numRows; ++otherRow) {
                            if (otherRow != row && grid[otherRow][col] == 1) {
                                canCommunicate = true;
                                break;
                            }
                        }

                        // If a server was found in the same column, increment
                        // communicableServersCount
                        if (canCommunicate) {
                            communicableServersCount++;
                        }
                    }
                }
            }
        }

        return communicableServersCount;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1267_CountServersThatCommunicate_Approach2.java`](./Solution1267_CountServersThatCommunicate_Approach2.java)

```java
import java.util.*;

public class Solution1267_CountServersThatCommunicate_Approach2 {

    public int countServers(int[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }

        int[] rowCounts = new int[grid[0].length];
        int[] colCounts = new int[grid.length];

        // Count servers in each row and each column
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                if (grid[row][col] == 1) {
                    rowCounts[col]++;
                    colCounts[row]++;
                }
            }
        }

        int communicableServersCount = 0;

        // Count servers that can communicate (in the same row or column)
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                if (grid[row][col] == 1) {
                    if (rowCounts[col] > 1 || colCounts[row] > 1) {
                        communicableServersCount++;
                    }
                }
            }
        }

        return communicableServersCount;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1267_CountServersThatCommunicate_Approach3.java`](./Solution1267_CountServersThatCommunicate_Approach3.java)

```java
import java.util.*;

public class Solution1267_CountServersThatCommunicate_Approach3 {

    public int countServers(int[][] grid) {
        int communicableServersCount = 0;
        int[] colCount = new int[grid[0].length];
        int[] lastServerInRow = new int[grid.length];
        for (int i = 0; i < lastServerInRow.length; i++) {
            lastServerInRow[i] = -1;
        }

        // First pass to count servers in each row and column
        for (int row = 0; row < grid.length; row++) {
            int serverCountInRow = 0;
            for (int col = 0; col < grid[0].length; col++) {
                if (grid[row][col] == 1) {
                    serverCountInRow++;
                    colCount[col]++;
                    lastServerInRow[row] = col;
                }
            }
            // If there is more than one server in the row, increase the count
            if (serverCountInRow != 1) {
                communicableServersCount += serverCountInRow;
                lastServerInRow[row] = -1;
            }
        }

        // Second pass to check if servers can communicate
        for (int row = 0; row < grid.length; row++) {
            if (
                lastServerInRow[row] != -1 &&
                colCount[lastServerInRow[row]] > 1
            ) {
                communicableServersCount++;
            }
        }

        return communicableServersCount;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1267_CountServersThatCommunicate_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_1267_count_servers_that_communicate/java/Solution1267_CountServersThatCommunicate_Approach1Test.java)
- [`Solution1267_CountServersThatCommunicate_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_1267_count_servers_that_communicate/java/Solution1267_CountServersThatCommunicate_Approach2Test.java)
- [`Solution1267_CountServersThatCommunicate_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_1267_count_servers_that_communicate/java/Solution1267_CountServersThatCommunicate_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
