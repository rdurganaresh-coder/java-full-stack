<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #778 — Swim in Rising Water

### *Heaps & Priority Queues · Array, Binary Search, Depth-First Search, Breadth-First Search, Union-Find, Minimax, Heap (Priority Queue), Matrix, Dijkstra's Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#778** | 🔴 Hard | Array, Binary Search, Depth-First Search, Breadth-First Search, Union-Find, Minimax, Heap (Priority Queue), Matrix, Dijkstra's Algorithm | [`Solution0778_SwimInRisingWater_Approach1.java`](./Solution0778_SwimInRisingWater_Approach1.java) · [`Solution0778_SwimInRisingWater_Approach2.java`](./Solution0778_SwimInRisingWater_Approach2.java) · [`Solution0778_SwimInRisingWater_Approach3.java`](./Solution0778_SwimInRisingWater_Approach3.java) | [Open Problem](https://leetcode.com/problems/swim-in-rising-water/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `n x n` integer matrix `grid` where each value `grid[i][j]` represents the elevation at that point `(i, j)`.

It starts raining, and water gradually rises over time. At time `t`, the water level is `t`, meaning **any** cell with elevation less than equal to `t` is submerged or reachable.

You can swim from a square to another 4-directionally adjacent square if and only if the elevation of both squares individually are at most `t`. You can swim infinite distances in zero time. Of course, you must stay within the boundaries of the grid during your swim.

Return _the minimum time until you can reach the bottom right square_`(n - 1, n - 1)`_if you start at the top left square_`(0, 0)`.

**Example 1:**

![](./images/lc_0778_swim_in_rising_water_img1.jpg)
    
    
    **Input:** grid = [[0,2],[1,3]]
    **Output:** 3
    Explanation:
    At time 0, you are in grid location (0, 0).
    You cannot go anywhere else because 4-directionally adjacent neighbors have a higher elevation than t = 0.
    You cannot reach point (1, 1) until time 3.
    When the depth of water is 3, we can swim anywhere inside the grid.
    

**Example 2:**

![](./images/lc_0778_swim_in_rising_water_img2.jpg)
    
    
    **Input:** grid = [[0,1,2,3,4],[24,23,22,21,5],[12,13,14,15,16],[11,17,18,19,20],[10,9,8,7,6]]
    **Output:** 16
    **Explanation:** The final route is shown.
    We need to wait until time 16 so that (0, 0) and (4, 4) are connected.
    

**Constraints:**

  * `n == grid.length`
  * `n == grid[i].length`
  * `1 <= n <= 50`
  * `0 <= grid[i][j] < n^2`
  * Each value `grid[i][j]` is **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: DFS+ Binary Search || Easy Explantion || Beats 100% || JAVA,C++,PYTHON — [`Solution0778_SwimInRisingWater_Approach1.java`](./Solution0778_SwimInRisingWater_Approach1.java)

#### 📝 Explanation

**🌊 Swim in Rising Water — DFS + Binary Search Approach**

**🧠 Intuition**

You are given a grid where each cell represents the **elevation** at that point.
At time `t`, water has risen to level `t`.
You can only swim to a cell if its height ≤ `t`.
You need to reach from `(0, 0)` to `(n-1, n-1)` in the **minimum time** possible.

**Key Idea**

We can **binary search** the minimum `t` (time) such that you can reach the end:
- For a given `t`, check if there exists a path from start to end **where all cells ≤ t**.
- If reachable → try smaller `t`.
- Else → increase `t`.

To check reachability, use **DFS** or **BFS**.

---

**⚙️ Approach**

1. Binary search on `t` in range `[0, n*n - 1]`.
2. For each `mid`, run DFS from `(0,0)` to see if `(n-1,n-1)` is reachable.
3. If reachable, update answer and try smaller `t`.
4. Return the smallest such `t`.

---

**⏱️ Complexity**

- **Time:** `O(n² log n)` → DFS (O(n²)) for each log search.
- **Space:** `O(n²)` → visited matrix + recursion stack.

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/swim-in-rising-water/solutions/7252699/)_

```java
import java.util.*;

public class Solution0778_SwimInRisingWater_Approach1 {
    int dirs[][] = {{0,-1},{0,1},{-1,0},{1,0}};
    
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        int ans = Integer.MAX_VALUE;
        int low = 0, high = n * n - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            boolean vis[][] = new boolean[n][n];
            if (grid[0][0] <= mid && dfs(0, 0, mid, grid, vis)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    boolean dfs(int x, int y, int t, int[][] grid, boolean[][] vis) {
        int n = grid.length;
        vis[x][y] = true;
        if (x == n - 1 && y == n - 1) return true;

        for (int[] d : dirs) {
            int nx = x + d[0], ny = y + d[1];
            if (nx >= 0 && nx < n && ny >= 0 && ny < n &&
                !vis[nx][ny] && grid[nx][ny] <= t) {
                if (dfs(nx, ny, t, grid, vis)) return true;
            }
        }
        return false;
    }
}
```

### 💡 Approach 2: 🏊‍♂️ Drowning in Dijkstra?! Swim Out with LeetCode 778! — [`Solution0778_SwimInRisingWater_Approach2.java`](./Solution0778_SwimInRisingWater_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Imagine the grid as a map of elevations where water keeps rising.
You can only move between cells when the water level is at least the height of both cells.
So, the key question becomes — what’s the earliest time (minimum water level) when a path exists from the top-left corner to the bottom-right corner?

To solve this, we want a path that minimizes the highest elevation we must cross.
That’s exactly what a Dijkstra-like (min-heap) search does — it always expands the path with the smallest "maximum height so far."

**Approach**

<!-- Describe your approach to solving the problem. -->
Use a min-heap (priority queue) to always pick the next cell with the lowest elevation.

Start from (0,0) and mark it as visited.

At each step:

Pop the cell with the smallest height.

Update the result as the maximum elevation encountered so far (since that’s the water level needed).

If you reach (n-1, n-1), return this value — it’s the minimum time required.

Otherwise, push all valid unvisited neighbors into the heap.

This approach ensures that when you reach the destination, you’ve taken the path that required the least possible water rise.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
Each of the n² cells is added to the priority queue once.

Each insertion and removal from the queue takes O(log n²) = O(2 log n).

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
For the visited matrix and priority queue storage.

**Appeal**

_Explanation source: [original post](https://leetcode.com/problems/swim-in-rising-water/solutions/7252330/)_

```java
import java.util.*;

public class Solution0778_SwimInRisingWater_Approach2 {
    public int swimInWater(int[][] grid) {
        int n= grid.length;
        int[][] dirs= {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        boolean[][] vis= new boolean[n][n];
        PriorityQueue<int[]> pq= new PriorityQueue<>((a, b)-> a[0]-b[0]);
        pq.add(new int[]{grid[0][0], 0 , 0});
        vis[0][0]= true;
        int res=0;
        while(!pq.isEmpty()){
            int[] cur= pq.poll();
            int t= cur[0], r= cur[1], c= cur[2];
            res= Math.max(res, t);
            if(r==n-1 && c==n-1) return res;
            for(int[] d: dirs){
                int nr= r+d[0], nc= c+d[1];
                if(nr>=0 && nr<n && nc>=0 && nc<n && !vis[nr][nc]){
                    vis[nr][nc]= true;
                    pq.add(new int[]{grid[nr][nc], nr, nc});
                }
            }
        }
        return res;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0778_SwimInRisingWater_Approach3.java`](./Solution0778_SwimInRisingWater_Approach3.java)

```java
import java.util.*;

// Solution: Greedy Approach with Min Heap
// Time Complexity: O((n^2)*log(n))
public class Solution0778_SwimInRisingWater_Approach3 {

    private int[][] dirs = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };

    public int swimInWater(int[][] grid) {
        int len = grid.length;

        if (len == 1) {
            return 0;
        }

        var seen = new boolean[len][len];
        seen[0][0] = true;

        var minHeap = new PriorityQueue<Integer[]>((a, b) -> a[0] - b[0]);
        minHeap.add(new Integer[] { grid[0][0], 0, 0 });

        int result = 0;

        while (!minHeap.isEmpty()) {
            var curr = minHeap.poll();

            result = Math.max(result, curr[0]);

            if (curr[1] == len - 1 && curr[2] == len - 1) {
                break;
            }

            for (int i = 0; i < 4; i++) {
                int x = curr[1] + dirs[i][0];
                int y = curr[2] + dirs[i][1];

                if (x < 0 || x >= len || y < 0 || y >= len || seen[x][y]) {
                    continue;
                }

                minHeap.add(new Integer[] { grid[x][y], x, y });
                seen[x][y] = true;
            }
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0778_SwimInRisingWater_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_0778_swim_in_rising_water/java/Solution0778_SwimInRisingWater_Approach1Test.java)
- [`Solution0778_SwimInRisingWater_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_0778_swim_in_rising_water/java/Solution0778_SwimInRisingWater_Approach2Test.java)
- [`Solution0778_SwimInRisingWater_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_0778_swim_in_rising_water/java/Solution0778_SwimInRisingWater_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
