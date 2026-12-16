<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #994 — Rotting Oranges

### *Matrices & Grids · Array, Breadth-First Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#994** | 🟡 Medium | Array, Breadth-First Search, Matrix | [`Solution0994_RottingOranges_Approach1.java`](./Solution0994_RottingOranges_Approach1.java) · [`Solution0994_RottingOranges_Approach2.java`](./Solution0994_RottingOranges_Approach2.java) | [Open Problem](https://leetcode.com/problems/rotting-oranges/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` `grid` where each cell can have one of three values:

  * `0` representing an empty cell,
  * `1` representing a fresh orange, or
  * `2` representing a rotten orange.



Every minute, any fresh orange that is **4-directionally adjacent** to a rotten orange becomes rotten.

Return _the minimum number of minutes that must elapse until no cell has a fresh orange_. If _this is impossible, return_ `-1`.

**Example 1:**

![](./images/lc_0994_rotting_oranges_img1.png)
    
    
    **Input:** grid = [[2,1,1],[1,1,0],[0,1,1]]
    **Output:** 4
    

**Example 2:**
    
    
    **Input:** grid = [[2,1,1],[0,1,1],[1,0,1]]
    **Output:** -1
    **Explanation:** The orange in the bottom left corner (row 2, column 0) is never rotten, because rotting only happens 4-directionally.
    

**Example 3:**
    
    
    **Input:** grid = [[0,2]]
    **Output:** 0
    **Explanation:** Since there are already no fresh oranges at minute 0, the answer is just 0.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 10`
  * `grid[i][j]` is `0`, `1`, or `2`.

---

## ☕ Java Solutions

### 💡 Approach 1: From Fresh to Rotten🍊: A BFS Epidemic Simulation 🦠 — [`Solution0994_RottingOranges_Approach1.java`](./Solution0994_RottingOranges_Approach1.java)

#### 📝 Explanation

**Intuition**

We are asked to determine the minimum time required for all fresh oranges to become rotten.

* A rotten orange at time `t` can rot its adjacent fresh oranges in 4 directions (`up, down, left, right`) at time `t+1`.
* This is a **multi-source BFS problem** because multiple rotten oranges spread simultaneously.

---

**Approach**

1. **Initialization**:

   * Traverse the grid and add all initially rotten oranges to a queue (with time = 0).
   * Count the number of fresh oranges.

2. **BFS Simulation**:

   * Perform BFS level by level (like a wave), where each rotten orange spreads to its neighbors.
   * For each fresh orange rotted, decrease the fresh count.
   * Keep track of the maximum time taken during BFS.

3. **Final Check**:

   * If all fresh oranges are rotten (`freshCount == 0`), return `maxTime`.
   * Otherwise, return `-1` (some fresh oranges are isolated).

---

**Complexity**

* **Time Complexity**:
  $O(n \times m)$ → Each cell is processed once in BFS.

* **Space Complexity**:
  $O(n \times m)$ → Queue can hold at most all grid cells.

---

_Explanation source: [original post](https://leetcode.com/problems/rotting-oranges/solutions/7093812/)_

```java
import java.util.*;

public class Solution0994_RottingOranges_Approach1 {
    class Pair{
        int row,col,time;

        Pair(int r, int c, int t){
            row = r;
            col = c;
            time = t;
        }
    }

    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        Queue<Pair> q = new LinkedList<>();

        //1.add all rotten oranges to queue , also keep a track of fresh oranges
        int freshCnt = 0;

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j] == 2){
                    q.add(new Pair(i,j,0));
                }
                if(grid[i][j] == 1){
                    freshCnt++;
                }
            }
        }

        //2. the adj 4 directions , where we can move
        int dRow[] = {-1,1,0,0};
        int dCol[] = {0,0,-1,1};

        //3.4-directional bfs on the ele of queue , also keeping RottenCnt and Maxtime

        int rc =0,maxTime =0;

        while(!q.isEmpty()){
            Pair curr = q.poll();
            int row = curr.row;
            int col = curr.col;
            int time = curr.time;
            //we need to update the maxTime
            maxTime = Math.max(maxTime,time);

            //traverse in all 4 directions
            for(int k=0;k<4;k++){
                int newR = row+dRow[k];
                int newC = col+dCol[k];

                //check if are we within the bounds
                if(newR >=0 && newR < n && newC >= 0 && newC < m && grid[newR]
                [newC] == 1){
                    //if 1 we can rot it so add to queue
                    //rot the orange
                    grid[newR][newC] = 2;
                    q.add(new Pair(newR,newC,time+1));
                    rc++; //increment the rottenCnt
                }
            }
        }

        // 4.return the ans 
        return rc == freshCnt ? maxTime:-1;
        //we can say if rc == freshcnt all oranges have been rottenn out , else some are remaining.

    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0994_RottingOranges_Approach2.java`](./Solution0994_RottingOranges_Approach2.java)

```java
import java.util.*;

public class Solution0994_RottingOranges_Approach2 {

    public int orangesRotting(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        Queue<int[]> queue = new LinkedList<>();
        int fresh = 0;

        for (int i = 0; i < m; i += 1) {
            for (int j = 0; j < n; j += 1) {
                if (grid[i][j] == 2) queue.offer(new int[] { i, j }); else if (
                    grid[i][j] == 1
                ) fresh += 1;
            }
        }

        int count = 0;
        int[][] dirs = { { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 } };
        while (!queue.isEmpty() && fresh != 0) {
            count += 1;
            int sz = queue.size();
            for (int i = 0; i < sz; i += 1) {
                int[] rotten = queue.poll();
                int r = rotten[0], c = rotten[1];
                for (int[] dir : dirs) {
                    int x = r + dir[0], y = c + dir[1];
                    if (0 <= x && x < m && 0 <= y && y < n && grid[x][y] == 1) {
                        grid[x][y] = 2;
                        queue.offer(new int[] { x, y });
                        fresh -= 1;
                    }
                }
            }
        }
        return fresh == 0 ? count : -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0994_RottingOranges_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0994_rotting_oranges/java/Solution0994_RottingOranges_Approach1Test.java)
- [`Solution0994_RottingOranges_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0994_rotting_oranges/java/Solution0994_RottingOranges_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
