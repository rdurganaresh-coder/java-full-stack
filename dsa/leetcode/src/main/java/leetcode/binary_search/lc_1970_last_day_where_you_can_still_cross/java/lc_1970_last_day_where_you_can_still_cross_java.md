<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1970 — Last Day Where You Can Still Cross

### *Binary Search · Array, Binary Search, Depth-First Search, Breadth-First Search, Union-Find, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1970** | 🔴 Hard | Array, Binary Search, Depth-First Search, Breadth-First Search, Union-Find, Matrix | [`Solution1970_LastDayWhereYouCanStillCross_Approach1.java`](./Solution1970_LastDayWhereYouCanStillCross_Approach1.java) · [`Solution1970_LastDayWhereYouCanStillCross_Approach2.java`](./Solution1970_LastDayWhereYouCanStillCross_Approach2.java) · [`Solution1970_LastDayWhereYouCanStillCross_Approach3.java`](./Solution1970_LastDayWhereYouCanStillCross_Approach3.java) | [Open Problem](https://leetcode.com/problems/last-day-where-you-can-still-cross/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a **1-based** binary matrix where `0` represents land and `1` represents water. You are given integers `row` and `col` representing the number of rows and columns in the matrix, respectively.

Initially on day `0`, the **entire** matrix is **land**. However, each day a new cell becomes flooded with **water**. You are given a **1-based** 2D array `cells`, where `cells[i] = [r_i, c_i]` represents that on the `i^th` day, the cell on the `r_i^th` row and `c_i^th` column (**1-based** coordinates) will be covered with **water** (i.e., changed to `1`).

You want to find the **last** day that it is possible to walk from the **top** to the **bottom** by only walking on land cells. You can start from **any** cell in the top row and end at **any** cell in the bottom row. You can only travel in the**four** cardinal directions (left, right, up, and down).

Return _the**last** day where it is possible to walk from the **top** to the **bottom** by only walking on land cells_.

**Example 1:**

![](./images/lc_1970_last_day_where_you_can_still_cross_img1.png)
    
    
    **Input:** row = 2, col = 2, cells = [[1,1],[2,1],[1,2],[2,2]]
    **Output:** 2
    **Explanation:** The above image depicts how the matrix changes each day starting from day 0.
    The last day where it is possible to cross from top to bottom is on day 2.
    

**Example 2:**

![](./images/lc_1970_last_day_where_you_can_still_cross_img2.png)
    
    
    **Input:** row = 2, col = 2, cells = [[1,1],[1,2],[2,1],[2,2]]
    **Output:** 1
    **Explanation:** The above image depicts how the matrix changes each day starting from day 0.
    The last day where it is possible to cross from top to bottom is on day 1.
    

**Example 3:**

![](./images/lc_1970_last_day_where_you_can_still_cross_img3.png)
    
    
    **Input:** row = 3, col = 3, cells = [[1,2],[2,1],[3,3],[2,2],[1,1],[1,3],[2,3],[3,2],[3,1]]
    **Output:** 3
    **Explanation:** The above image depicts how the matrix changes each day starting from day 0.
    The last day where it is possible to cross from top to bottom is on day 3.
    

**Constraints:**

  * `2 <= row, col <= 2 * 10^4`
  * `4 <= row * col <= 2 * 10^4`
  * `cells.length == row * col`
  * `1 <= r_i <= row`
  * `1 <= c_i <= col`
  * All the values of `cells` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Binary Search + BFS  | Goodbye 2025 👋 — [`Solution1970_LastDayWhereYouCanStillCross_Approach1.java`](./Solution1970_LastDayWhereYouCanStillCross_Approach1.java)

#### 📝 Explanation

**Intuition**

Let's break down the problem step by step:

- **What we need**: Find the LAST day we can walk from top row to bottom row
- **Key observation 1**: If we can cross on day X, we can definitely cross on all days < X (monotonic property)
- **Key observation 2**: If we cannot cross on day X, we cannot cross on any day > X
- **This screams**: Binary Search on the answer!
- **Why not simulate day by day?** Would be too slow!
- **Better approach**: Binary search the day + verify with BFS
- **The trick**: Don't ask "what happens each day?" Ask "can we cross on day X?"

**Visual intuition:**

**Approach**

Breaking down the solution into clear steps:

**Step 1: Binary Search Setup**
- Search space: days from 1 to total_cells
- Goal: Find the maximum day where crossing is still possible
- Use standard binary search template with "maximize valid answer" pattern

**Step 2: For Each Candidate Day (mid)**
- Build the grid state after `mid` days
- Mark cells[0] to cells[mid-1] as water (1)
- Rest are land (0)

**Step 3: BFS Path Finding**
- Start: All land cells (value 0) in the TOP row
- Goal: Reach ANY cell in the BOTTOM row
- Explore: 4 directions (up, down, left, right)
- Track: Visited array to avoid revisiting cells

**Step 4: Binary Search Logic**
- If `canCross(mid)` returns TRUE → try later days → `left = mid + 1`, save `answer = mid`
- If `canCross(mid)` returns FALSE → try earlier days → `right = mid - 1`
- Continue until `left > right`

**Step 5: Return Answer**
- The last valid day we found is our answer

**Complexity**

- Time complexity: $$O(row \times col \times \log(row \times col))$$

- Space complexity: $$O(row \times col)$$

**Algorithms Used**

**Primary Technique:** Binary Search + BFS (Breadth-First Search)

**Breakdown:**
- **Binary Search**: To find the optimal day (the answer)
- **BFS**: To check if a path exists from top row to bottom row for a given day

**Alternative Approaches & Optimizations**

**Other algorithms that can solve this problem:**
1. Binary Search + DFS (Depth-First Search) - Use DFS instead of BFS for path checking
2. Union-Find (Disjoint Set Union) - Process cells in reverse order
3. Bidirectional BFS - Search from both top and bottom simultaneously
4. A* Search Algorithm - If actual path is needed
5. Dynamic Programming with memoization

_Explanation source: [original post](https://leetcode.com/problems/last-day-where-you-can-still-cross/solutions/7452102/)_

```java
import java.util.*;

public class Solution1970_LastDayWhereYouCanStillCross_Approach1 {
    private int[][] directions = {{1,0},{-1,0},{0,1},{0,-1}};
    private int rows, cols;
    
    public int latestDayToCross(int row, int col, int[][] cells) {
        this.rows = row;
        this.cols = col;
        
        int left = 1, right = cells.length, answer = 0;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            if (canCross(mid, cells)) {
                answer = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return answer;
    }
    
    private boolean canCross(int day, int[][] cells) {
        int[][] grid = new int[rows][cols];
        
        for (int i = 0; i < day; i++) {
            grid[cells[i][0] - 1][cells[i][1] - 1] = 1;
        }
        
        Queue<int[]> queue = new LinkedList<>();
        boolean[][] visited = new boolean[rows][cols];
        
        for (int c = 0; c < cols; c++) {
            if (grid[0][c] == 0) {
                queue.offer(new int[]{0, c});
                visited[0][c] = true;
            }
        }
        
        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int r = curr[0], c = curr[1];
            
            if (r == rows - 1) return true;
            
            for (int[] dir : directions) {
                int nr = r + dir[0];
                int nc = c + dir[1];
                
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols &&
                    !visited[nr][nc] && grid[nr][nc] == 0) {
                    visited[nr][nc] = true;
                    queue.offer(new int[]{nr, nc});
                }
            }
        }
        
        return false;
    }
}
```

### 💡 Approach 2: ⚡ BEATS 96% ⚡DSU - UNION FIND ✅ EXPLAINED ✅ — [`Solution1970_LastDayWhereYouCanStillCross_Approach2.java`](./Solution1970_LastDayWhereYouCanStillCross_Approach2.java)

#### 📝 Explanation

Originally solved in **Java**. Used AI tools to generate other codes.
**What happens in a nutshell? *Simple Explanation**

1. Start with all cells as water.
1. Process days in reverse order (last day → first day).
1. Each day, turn one water cell into land.
1. Treat each land cell as a node.
1. Connect (union) this cell with any adjacent land cells (up/down/left/right).
1. If the cell is in the top row, connect it to a virtual top node.
1. If the cell is in the bottom row, connect it to a virtual bottom node.
1. After unions, check if top and bottom are connected.
1. The first day this happens is the latest day you can cross.

_Explanation source: [original post](https://leetcode.com/problems/last-day-where-you-can-still-cross/solutions/7452238/)_

```java
import java.util.*;

public class Solution1970_LastDayWhereYouCanStillCross_Approach2 {
    private int[] parent, rank;
    private int rows, cols;
    private int top, bottom;

    public int latestDayToCross(int row, int col, int[][] cells) {
        rows = row;
        cols = col;

        int n = row * col;
        parent = new int[n + 2];
        rank = new int[n + 2];

        top = n;
        bottom = n + 1;

        for (int i = 0; i < n + 2; i++) parent[i] = i;

        boolean[][] land = new boolean[row][col];

        int[][] dir = {{1,0},{-1,0},{0,1},{0,-1}};

        for (int d = cells.length - 1; d >= 0; d--) {
            int r = cells[d][0] - 1;
            int c = cells[d][1] - 1;

            land[r][c] = true;
            int id = r * cols + c;

            for (int[] di : dir) {
                int nr = r + di[0], nc = c + di[1];
                if (nr >= 0 && nc >= 0 && nr < rows && nc < cols && land[nr][nc]) {
                    union(id, nr * cols + nc);
                }
            }

            if (r == 0) union(id, top);
            if (r == rows - 1) union(id, bottom);

            if (find(top) == find(bottom)) return d;
        }

        return 0;
    }

    private int find(int x) {
        if (parent[x] != x) parent[x] = find(parent[x]);
        return parent[x];
    }

    private void union(int a, int b) {
        a = find(a);
        b = find(b);
        if (a == b) return;
        if (rank[a] < rank[b]) parent[a] = b;
        else if (rank[a] > rank[b]) parent[b] = a;
        else {
            parent[b] = a;
            rank[a]++;
        }
    }
}
```

### 💡 Approach 3: || ALL LANGUAGE SOLUTION || C++ / Java / Python / Rust / Go / JS / TS / C / C# / kotlin / Swift || — [`Solution1970_LastDayWhereYouCanStillCross_Approach3.java`](./Solution1970_LastDayWhereYouCanStillCross_Approach3.java)

#### 📝 Explanation

**As this year ends, be proud of how far you’ve come.**

**May the new year reward your hard work and dedication. Happy 31st December Friends.....**

**If this solution helped you, please consider upvoting.**

**Have a nice day.**

_Explanation source: [original post](https://leetcode.com/problems/last-day-where-you-can-still-cross/solutions/7452044/)_

```java
import java.util.*;

public class Solution1970_LastDayWhereYouCanStillCross_Approach3 {
    public int latestDayToCross(int row, int col, int[][] cells) {
        int n = row * col;
        int top = n, bottom = n + 1;

        int[] parent = new int[n + 2];
        int[] rank = new int[n + 2];
        boolean[][] grid = new boolean[row][col];

        for (int i = 0; i < n + 2; i++) parent[i] = i;

        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, 1, -1};

        for (int d = n - 1; d >= 0; d--) {
            int r = cells[d][0] - 1;
            int c = cells[d][1] - 1;
            grid[r][c] = true;
            int id = r * col + c;

            if (r == 0) union(id, top, parent, rank);
            if (r == row - 1) union(id, bottom, parent, rank);

            for (int k = 0; k < 4; k++) {
                int nr = r + dr[k];
                int nc = c + dc[k];
                if (nr >= 0 && nr < row && nc >= 0 && nc < col && grid[nr][nc]) {
                    union(id, nr * col + nc, parent, rank);
                }
            }

            if (find(top, parent) == find(bottom, parent)) return d;
        }
        return 0;
    }

    private int find(int x, int[] parent) {
        if (parent[x] != x) parent[x] = find(parent[x], parent);
        return parent[x];
    }

    private void union(int a, int b, int[] parent, int[] rank) {
        a = find(a, parent);
        b = find(b, parent);
        if (a == b) return;
        if (rank[a] < rank[b]) {
            parent[a] = b;
        } else {
            parent[b] = a;
            if (rank[a] == rank[b]) rank[a]++;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1970_LastDayWhereYouCanStillCross_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1970_last_day_where_you_can_still_cross/java/Solution1970_LastDayWhereYouCanStillCross_Approach1Test.java)
- [`Solution1970_LastDayWhereYouCanStillCross_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1970_last_day_where_you_can_still_cross/java/Solution1970_LastDayWhereYouCanStillCross_Approach2Test.java)
- [`Solution1970_LastDayWhereYouCanStillCross_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1970_last_day_where_you_can_still_cross/java/Solution1970_LastDayWhereYouCanStillCross_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
