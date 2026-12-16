<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #803 — Bricks Falling When Hit

### *Matrices & Grids · Array, Union-Find, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#803** | 🔴 Hard | Array, Union-Find, Matrix | [`Solution0803_BricksFallingWhenHit_Approach1.java`](./Solution0803_BricksFallingWhenHit_Approach1.java) · [`Solution0803_BricksFallingWhenHit_Approach2.java`](./Solution0803_BricksFallingWhenHit_Approach2.java) · [`Solution0803_BricksFallingWhenHit_Approach3.java`](./Solution0803_BricksFallingWhenHit_Approach3.java) | [Open Problem](https://leetcode.com/problems/bricks-falling-when-hit/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` binary `grid`, where each `1` represents a brick and `0` represents an empty space. A brick is **stable** if:

  * It is directly connected to the top of the grid, or
  * At least one other brick in its four adjacent cells is **stable**.



You are also given an array `hits`, which is a sequence of erasures we want to apply. Each time we want to erase the brick at the location `hits[i] = (row_i, col_i)`. The brick on that location (if it exists) will disappear. Some other bricks may no longer be stable because of that erasure and will **fall**. Once a brick falls, it is **immediately** erased from the `grid` (i.e., it does not land on other stable bricks).

Return _an array_`result` _, where each_`result[i]`_is the number of bricks that will**fall** after the _`i^th` _erasure is applied._

**Note** that an erasure may refer to a location with no brick, and if it does, no bricks drop.

**Example 1:**
    
    
    **Input:** grid = [[1,0,0,0],[1,1,1,0]], hits = [[1,0]]
    **Output:** [2]
    **Explanation:** Starting with the grid:
    [[1,0,0,0],
     [_1_ ,1,1,0]]
    We erase the underlined brick at (1,0), resulting in the grid:
    [[1,0,0,0],
     [0,_1_ ,_1_ ,0]]
    The two underlined bricks are no longer stable as they are no longer connected to the top nor adjacent to another stable brick, so they will fall. The resulting grid is:
    [[1,0,0,0],
     [0,0,0,0]]
    Hence the result is [2].
    

**Example 2:**
    
    
    **Input:** grid = [[1,0,0,0],[1,1,0,0]], hits = [[1,1],[1,0]]
    **Output:** [0,0]
    **Explanation:** Starting with the grid:
    [[1,0,0,0],
     [1,_1_ ,0,0]]
    We erase the underlined brick at (1,1), resulting in the grid:
    [[1,0,0,0],
     [1,0,0,0]]
    All remaining bricks are still stable, so no bricks fall. The grid remains the same:
    [[1,0,0,0],
     [_1_ ,0,0,0]]
    Next, we erase the underlined brick at (1,0), resulting in the grid:
    [[1,0,0,0],
     [0,0,0,0]]
    Once again, all remaining bricks are still stable, so no bricks fall.
    Hence the result is [0,0].
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 200`
  * `grid[i][j]` is `0` or `1`.
  * `1 <= hits.length <= 4 * 10^4`
  * `hits[i].length == 2`
  * `0 <= x_i <= m - 1`
  * `0 <= y_i <= n - 1`
  * All `(x_i, y_i)` are unique.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0803_BricksFallingWhenHit_Approach1.java`](./Solution0803_BricksFallingWhenHit_Approach1.java)

```java
import java.util.*;

public class Solution0803_BricksFallingWhenHit_Approach1 {
    public int[] hitBricks(int[][] grid, int[][] hits) {
        int R = grid.length, C = grid[0].length;
        int[] dr = {1, 0, -1, 0};
        int[] dc = {0, 1, 0, -1};

        int[][] A = new int[R][C];
        for (int r = 0; r < R; ++r)
            A[r] = grid[r].clone();
        for (int[] hit: hits)
            A[hit[0]][hit[1]] = 0;

        DSU dsu = new DSU(R*C + 1);
        for (int r = 0; r < R; ++r) {
            for (int c = 0; c < C; ++c) {
                if (A[r][c] == 1) {
                    int i = r * C + c;
                    if (r == 0)
                        dsu.union(i, R*C);
                    if (r > 0 && A[r-1][c] == 1)
                        dsu.union(i, (r-1) *C + c);
                    if (c > 0 && A[r][c-1] == 1)
                        dsu.union(i, r * C + c-1);
                }
            }
        }
        int t = hits.length;
        int[] ans = new int[t--];

        while (t >= 0) {
            int r = hits[t][0];
            int c = hits[t][1];
            int preRoof = dsu.top();
            if (grid[r][c] == 0) {
                t--;
            } else {
                int i = r * C + c;
                for (int k = 0; k < 4; ++k) {
                    int nr = r + dr[k];
                    int nc = c + dc[k];
                    if (0 <= nr && nr < R && 0 <= nc && nc < C && A[nr][nc] == 1)
                        dsu.union(i, nr * C + nc);
                }
                if (r == 0)
                    dsu.union(i, R*C);
                A[r][c] = 1;
                ans[t--] = Math.max(0, dsu.top() - preRoof - 1);
            }
        }

        return ans;
    }
}

class DSU {
    int[] parent;
    int[] rank;
    int[] sz;

    public DSU(int N) {
        parent = new int[N];
        for (int i = 0; i < N; ++i)
            parent[i] = i;
        rank = new int[N];
        sz = new int[N];
        Arrays.fill(sz, 1);
    }

    public int find(int x) {
        if (parent[x] != x) parent[x] = find(parent[x]);
        return parent[x];
    }

    public void union(int x, int y) {
        int xr = find(x), yr = find(y);
        if (xr == yr) return;

        if (rank[xr] < rank[yr]) {
            int tmp = yr;
            yr = xr;
            xr = tmp;
        }
        if (rank[xr] == rank[yr])
            rank[xr]++;

        parent[yr] = xr;
        sz[xr] += sz[yr];
    }

    public int size(int x) {
        return sz[find(x)];
    }

    public int top() {
        return size(sz.length - 1) - 1;
    }
}
```

### 💡 Approach 2: Bricks Falling After Hit. JAVA(EASY DSU) — [`Solution0803_BricksFallingWhenHit_Approach2.java`](./Solution0803_BricksFallingWhenHit_Approach2.java)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
You can understand the approach through comments..they are very detailed..thanks to @Hak_shit for such detailed commetns

**Complexity**

- Time complexity: O(m * n + k)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(m * n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/bricks-falling-when-hit/solutions/7626907/)_

```java
import java.util.*;

public class Solution0803_BricksFallingWhenHit_Approach2 {
    // DSU is always good at joining, not breaking.
    // So, we will firstly create a copy grid, where all hitted cells will be removed...we'll amrk them as 0
    // Now, in this copy grid, we will apply DSU to find the size of the big stable component. 
    // Note that we will connect all the stable components to a virtual TOP node
    // After that, we will start joining the hitted cells in the reversed order.
    // After each join, we will calculate the new size, and answer for that query will be (new - old - 1)
    // -1 since the hitted brick isn't counted

    int m, n;
    int[] parent;
    int[] size;
    static int[] dr = {1, -1, 0, 0};
    static int[] dc = {0, 0, 1, -1};
  
    public int[] hitBricks(int[][] grid, int[][] hits){
        m = grid.length;
        n = grid[0].length;

        int[][] copy = new int[m][n];

        // copy original grid
        for (int i = 0; i < m; i++){
            copy[i] = grid[i].clone();
        }

        // create a TOP virtual node which will connect all the stable components together
        int TOP = m * n;  // because (0 to (n * m - 1)) ids are already assigned to cells of the grid

        // 1 size extra for TOP node
        parent = new int[m * n + 1];
        size = new int[m * n + 1];

        for(int i = 0; i <= m * n; i++){
            parent[i] = i;
            size[i] = 1;
        }
        
        // marking all hits first
        for(int it[] : hits){
            copy[it[0]][it[1]] = 0;
        }

        // build dsu 
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(copy[i][j] == 0){    
                    continue;    // we only want to connect cells have value = 1
                }

                if(i == 0){
                    union(id(i, j), TOP); // connect with TOP node
                }

                if(i > 0 && copy[i - 1][j] == 1){
                    union(id(i, j), id(i - 1, j));  // connecting with top
                }

                if(j > 0 && copy[i][j - 1] == 1){
                    union(id(i, j), id(i, j - 1));  // connecting with left
                }
            }
        }

        int[] res = new int[hits.length];

        // start joining hit cells
        for(int k = hits.length - 1; k >= 0; k--){
            int r = hits[k][0];
            int c = hits[k][1];

            if(grid[r][c] == 0){
                res[k] = 0;
                continue;
            }

            int before = size[find(TOP)];
            copy[r][c] = 1;
            int curr = id(r, c);

            // connect curr to all its neighbors with val = 1, coz we want to connect curr to the TOP component
            if(r == 0){
                union(curr, TOP);
            }

            for(int i = 0; i < 4; i++){
                int nr = r + dr[i];
                int nc = c + dc[i];

                if(nr >= 0 && nr < m && nc >= 0 && nc < n && copy[nr][nc] == 1){
                    union(curr, id(nr, nc));
                }
            }

            int after = size[find(TOP)];
            res[k] = Math.max(0, (after - before - 1)); // to avoid -1
        }
        return res;
    }
    public int id(int i, int j){
        return i * n + j;
    }

    public int find(int x){
        if(parent[x] == x){
            return x;
        }
        return parent[x] = find(parent[x]);
    }

    public void union(int x, int y){
        int px = find(x);
        int py = find(y);

        if(px == py){
            return;
        }
        if(size[py] > size[px]){
            int temp = px;
            px = py;
            py = temp;
        }
        size[px] += size[py];
        parent[py] = px;
        return;
    }
}
```

### 💡 Approach 3: Java: DFS and Union-Find Solutions with Reverse Thinking — [`Solution0803_BricksFallingWhenHit_Approach3.java`](./Solution0803_BricksFallingWhenHit_Approach3.java)

#### 📝 Explanation

**Approach 1: DFS with Reverse Thinking**

**Core Intuition:**
Instead of simulating bricks falling after each hit (which is complex), we reverse the process: start from the final state after all hits, then add bricks back in reverse order and count how many become newly connected to the top.

---

**Key Observations**

1. **Reverse Thinking:**
   Removing bricks is hard because falling bricks cascade. Adding bricks is easier: when we add a brick, any bricks that become connected to the top are stable.

2. **Marking Strategy:**
   - First, apply all hits (decrement grid values: 1→0, 0→-1)
   - Then, perform DFS from top row to mark all stable bricks as `2`
   - Process hits in reverse: add brick back, check if it connects to stable region
   - If yes, DFS from that brick to count newly stabilized bricks

3. **Why DFS Works Here:**
   When a brick becomes stable (connected to top), all adjacent unstable bricks (`1`) become stable too and can be counted via DFS.

---

**Why This Version May TLE**

- Each DFS can traverse many cells
- In worst case, each hit could trigger a large DFS
- Total complexity: O(hits * m * n) → up to 40,000 * 40,000 = 1.6B operations

---

**Approach 2: Union-Find with Reverse Thinking (Optimized)**

**Core Intuition:**
Same reverse thinking as DFS, but use Union-Find (Disjoint Set Union) to efficiently track connected components and their sizes. The top row is connected to a special "roof" node.

---

**Key Observations for Union-Find**

1. **Special Roof Node:**
   Create an extra node `n*m` representing the "top" (row 0). Any brick in row 0 is connected to the roof.

2. **Union-Find Properties:**
   - `find(node)`: finds component representative
   - `unionBySize(u, v)`: merges components, tracking component size
   - `size[root]`: number of bricks in that component (including roof)

3. **Counting Falling Bricks:**
   When adding a brick back:
   - Record roof component size BEFORE adding (`bef`)
   - Connect brick to adjacent bricks and roof (if row 0)
   - Record roof component size AFTER adding (`aft`)
   - Bricks that become stable = `aft - bef - 1` (exclude the added brick itself)

---

**Step-by-Step Walkthrough (Example 1)**

**Initial grid:**

**Hits:** [[1,0]]

**After applying hits (decrement):**

**Initialize DSU with roof node (index 8 for 2x4 grid):**

**Connect stable bricks:**
- (0,0): row 0 → connect to roof
- (1,1): check above (0,1)=0, left (1,0)=0 → no connections yet
- (1,2): check above (0,2)=0, left (1,1)=1 → connect to (1,1)

**Components after initialization:**
- Roof component: {(0,0)} size = 2 (including roof)
- Component B: {(1,1),(1,2)} size = 2

**Process hits in reverse (only one hit):**
- Restore (1,0): grid[1][0]=1
- bef = size[roof] = 2
- Connect (1,0) to neighbors:
  - Up (0,0)=1 → connect to roof component
  - Right (1,1)=1 → connects both components
- aft = size[roof] = 5 (roof + 4 bricks)
- ans[0] = 5 - 2 - 1 = 2 ✓

---

**Complexity Analysis**

| Approach | Time | Space |
|----------|------|-------|
| DFS | O(hits * m * n) worst case | O(m*n) |
| Union-Find | O((m*n + hits) * α(m*n)) | O(m*n) |

Where α is the inverse Ackermann function (practically constant).

---

**Summary of Both Approaches**

| Aspect | DFS Approach | Union-Find Approach |
|--------|--------------|---------------------|
| **Core Idea** | Reverse thinking + DFS flooding | Reverse thinking + DSU connectivity |
| **Stable Marking** | Mark as 2 during DFS | Connect to roof node in DSU |
| **Counting** | DFS returns count of connected 1's | Compare roof component size before/after |
| **Complexity** | O(hits * m * n) | O((m*n + hits) * α(m*n)) |
| **Best For** | Understanding the concept | Large constraints (efficient) |

---

**Final Recommendation:**
Use **Union-Find approach** for large constraints (up to 40,000 hits, 200x200 grid). The DFS approach helps understand the reverse thinking concept but may TLE on larger inputs.

_Explanation source: [original post](https://leetcode.com/problems/bricks-falling-when-hit/solutions/7868309/)_

```java
import java.util.*;

public class Solution0803_BricksFallingWhenHit_Approach3 {
    int[][] grid;
    int n, m;
    
    // DFS to count and mark all connected bricks starting from (i,j)
    // Returns number of newly stabilized bricks (excluding the starting brick)
    private int dfs(int i, int j) {
        grid[i][j] = 2;  // Mark as stable
        int count = 0;
        
        // Check 4 directions
        if (i + 1 < n && grid[i + 1][j] == 1) 
            count += 1 + dfs(i + 1, j);
        if (i - 1 >= 0 && grid[i - 1][j] == 1) 
            count += 1 + dfs(i - 1, j);
        if (j + 1 < m && grid[i][j + 1] == 1) 
            count += 1 + dfs(i, j + 1);
        if (j - 1 >= 0 && grid[i][j - 1] == 1) 
            count += 1 + dfs(i, j - 1);
            
        return count;
    }
    
    public int[] hitBricks(int[][] grid, int[][] hits) {
        this.grid = grid;
        n = grid.length;
        m = grid[0].length;
        
        // Step 1: Apply all hits (decrement to mark as removed)
        for (int[] hit : hits) {
            grid[hit[0]][hit[1]]--;
        }
        
        // Step 2: Mark all stable bricks (connected to top) as 2
        for (int i = 0; i < m; i++) {
            if (grid[0][i] == 1) {
                dfs(0, i);
            }
        }
        
        // Step 3: Process hits in reverse order
        int l = hits.length;
        int[] ans = new int[l];
        
        for (int i = l - 1; i >= 0; i--) {
            int x = hits[i][0];
            int y = hits[i][1];
            grid[x][y]++;  // Restore the brick
            
            // Check if this brick should be stable:
            // - It's on top row, OR
            // - Adjacent to any stable brick (grid value 2)
            if (grid[x][y] == 1 && 
                (x == 0 || 
                 (x > 0 && grid[x - 1][y] == 2) ||
                 (x < n - 1 && grid[x + 1][y] == 2) ||
                 (y > 0 && grid[x][y - 1] == 2) ||
                 (y < m - 1 && grid[x][y + 1] == 2))) {
                
                ans[i] = dfs(x, y);  // Count newly stabilized bricks
            }
        }
        
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0803_BricksFallingWhenHit_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0803_bricks_falling_when_hit/java/Solution0803_BricksFallingWhenHit_Approach1Test.java)
- [`Solution0803_BricksFallingWhenHit_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0803_bricks_falling_when_hit/java/Solution0803_BricksFallingWhenHit_Approach2Test.java)
- [`Solution0803_BricksFallingWhenHit_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_0803_bricks_falling_when_hit/java/Solution0803_BricksFallingWhenHit_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
