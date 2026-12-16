<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #1591 — Strange Printer II

### *Graphs & Shortest Path · Array, Graph Theory, Topological Sort, Matrix, Directed Acyclic Graph*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1591** | 🔴 Hard | Array, Graph Theory, Topological Sort, Matrix, Directed Acyclic Graph | [`Solution1591_StrangePrinterIi_Approach1.java`](./Solution1591_StrangePrinterIi_Approach1.java) · [`Solution1591_StrangePrinterIi_Approach2.java`](./Solution1591_StrangePrinterIi_Approach2.java) · [`Solution1591_StrangePrinterIi_Approach3.java`](./Solution1591_StrangePrinterIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/strange-printer-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a strange printer with the following two special requirements:

  * On each turn, the printer will print a solid rectangular pattern of a single color on the grid. This will cover up the existing colors in the rectangle.
  * Once the printer has used a color for the above operation, **the same color cannot be used again**.



You are given a `m x n` matrix `targetGrid`, where `targetGrid[row][col]` is the color in the position `(row, col)` of the grid.

Return `true` _if it is possible to print the matrix_`targetGrid` _,__otherwise, return_`false`.

**Example 1:**

![](./images/lc_1591_strange_printer_ii_img1.jpg)
    
    
    **Input:** targetGrid = [[1,1,1,1],[1,2,2,1],[1,2,2,1],[1,1,1,1]]
    **Output:** true
    

**Example 2:**

![](./images/lc_1591_strange_printer_ii_img2.jpg)
    
    
    **Input:** targetGrid = [[1,1,1,1],[1,1,3,3],[1,1,3,4],[5,5,1,4]]
    **Output:** true
    

**Example 3:**
    
    
    **Input:** targetGrid = [[1,2,1],[2,1,2],[1,2,1]]
    **Output:** false
    **Explanation:** It is impossible to form targetGrid because it is not allowed to print the same color in different turns.
    

**Constraints:**

  * `m == targetGrid.length`
  * `n == targetGrid[i].length`
  * `1 <= m, n <= 60`
  * `1 <= targetGrid[row][col] <= 60`

---

## ☕ Java Solutions

### 💡 Approach 1: 31/10/26 - Topological sorting — [`Solution1591_StrangePrinterIi_Approach1.java`](./Solution1591_StrangePrinterIi_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/strange-printer-ii/solutions/8595744/)_

```java
import java.util.*;

// Intuition:
// - Each color must be printed exactly once, using a solid rectangle.
// - We can print a color's bounding rectangle, but this may overwrite cells
//   that ultimately need to contain other colors.
// - Therefore, the order in which we print colors matters.

// Approach:
// 1. Find the bounding rectangle of every color.
//    - sR = minimum row
//    - sC = minimum column
//    - eR = maximum row
//    - eC = maximum column
//    These bounds cover every occurrence of that color.

// 2. Build a directed graph representing printing dependencies.
//    - Consider the bounding rectangle of each color A.
//    - If a cell inside A's rectangle has target color B, where A != B,
//      then A must be printed before B.
//    - Otherwise, printing A after B would overwrite that cell.
//    - Add a directed edge A -> B.
//    - Avoid duplicate edges so indegrees are counted correctly.

// 3. Perform topological sorting using Kahn's algorithm.
//    - Calculate the indegree of each color.
//    - Add every color with indegree 0 to a queue.
//    - These colors have no prerequisites and can be printed first.
//    - Remove a color from the queue and consider it printed.
//    - Decrease the indegree of all its neighboring colors.
//    - Whenever a neighbor's indegree becomes 0, add it to the queue.

// 4. Decide the result.
//    - Count how many distinct colors actually appear in the grid.
//    - If topological sorting processes every such color, return true.
//    - Otherwise, some dependency cycle exists, so return false.

// Why does a cycle make printing impossible?
// - If A -> B, A must be printed before B.
// - If B -> C, B must be printed before C.
// - If C -> A, C must be printed before A.
// - These constraints contradict one another, so no valid order exists.

// Why not simply mark removed cells as -1?
// - A cell's target color does not necessarily tell us which color
//   should be printed first.
// - We must consider the entire bounding rectangle, including cells
//   that currently contain other colors.
// - The dependency graph captures all these constraints together.

// Complexity:
// - Let C be the number of distinct colors, with C <= 60.
// - Finding bounding rectangles takes O(m * n).
// - Building dependencies takes O(C * m * n).
// - Topological sorting takes O(C^2) with an adjacency matrix.
// - Total time: O(C * m * n + C^2).
// - Auxiliary space: O(C^2).
public class Solution1591_StrangePrinterIi_Approach1 {
    public boolean isPrintable(int[][] targetGrid) {
        int m = targetGrid.length;
        int n = targetGrid[0].length;

        //sR,sC,eR,eC
        int[][] bounds = new int[61][4];

        for(int i=1;i<=60;i++) {
            bounds[i][0] = Integer.MAX_VALUE;
            bounds[i][1] = Integer.MAX_VALUE;
            bounds[i][2] = Integer.MIN_VALUE;
            bounds[i][3] = Integer.MIN_VALUE;
        }

        for(int r=0;r<m;r++) {
            for(int c=0;c<n;c++) {
                int clr = targetGrid[r][c];

                bounds[clr][0] = Math.min(bounds[clr][0],r);
                bounds[clr][1] = Math.min(bounds[clr][1],c);
                bounds[clr][2] = Math.max(bounds[clr][2],r);
                bounds[clr][3] = Math.max(bounds[clr][3],c);
            }
        }

        boolean[][] hasEdge = new boolean[61][61];
        int[] indegree = new int[61];

        for(int clr=1;clr<=60;clr++) {
            int sR = bounds[clr][0];
            int sC = bounds[clr][1];
            int eR = bounds[clr][2];
            int eC = bounds[clr][3];

            if(sR == Integer.MAX_VALUE)
                continue;

            for(int r=sR;r<=eR;r++) {
                for(int c=sC;c<=eC;c++) {
                    int newClr = targetGrid[r][c];

                    if(newClr != clr && !hasEdge[clr][newClr]) {
                        hasEdge[clr][newClr] = true;
                        indegree[newClr]++;
                    }
                }
            }
        }

        Queue<Integer> q = new LinkedList<>();
        int coloured = 0;

        for(int clr=1;clr<=60;clr++) {
            if(bounds[clr][0] != Integer.MAX_VALUE) {
                coloured++;
                if(indegree[clr] == 0)
                    q.offer(clr);
            }
        }

        while(!q.isEmpty()) {
            
            int clr = q.poll();
            System.out.println(":"+clr);
            coloured--;

            for(int nxtClr=1;nxtClr<=60;nxtClr++) {
                if(clr == nxtClr)
                    continue;
                
                if(hasEdge[clr][nxtClr]) {
                    if(--indegree[nxtClr] == 0)
                        q.offer(nxtClr);
                }
            }

        }

        return coloured == 0;
    }
}
```

### 💡 Approach 2: Forward Star O(60*n*m) — [`Solution1591_StrangePrinterIi_Approach2.java`](./Solution1591_StrangePrinterIi_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/strange-printer-ii/solutions/6926902/)_

```java
import java.util.*;

import java.util.Arrays;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        Solution.isPrintable(new int[][]{{1,1,1},{3,1,3}});
    }
}

public class Solution1591_StrangePrinterIi_Approach2 {
    static int[] head = new int[61];
    static int[] next = new int[61<<6];
    static int[] to = new int[61<<6];
    static int[] inDegree = new int[61];
    static int[] queue = new int[61];
    static int cnt, l, r, n,m;

    static int[] top = new int[61];
    static int[] down = new int[61];
    static int[] left = new int[61];
    static int[] right = new int[61];
    static boolean[][] isConnected = new boolean[61][61];
    static boolean[] seen = new boolean[61];

    public static boolean isPrintable(int[][] targetGrid) {
        n = targetGrid.length;
        m = targetGrid[0].length;
        build();
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                int color = targetGrid[i][j];
                set.add(color);
                top[color] = Math.min(top[color], i);
                down[color] = Math.max(down[color], i);
                left[color] = Math.min(left[color], j);
                right[color] = Math.max(right[color], j);
            }
        }

        for (int i : set) {
            for (int j = top[i]; j <= down[i]; j++) {
                for (int k = left[i]; k <= right[i]; k++) {
                    int color = targetGrid[j][k];
                    if(color != i && !isConnected[i][color]){
                        insert(color, i);
                        isConnected[i][color] = true;
                    }
                }
            }
        }
        for (int u : set) {
            if(inDegree[u] == 0){
                queue[r++] = u;
            }
        }

        while (l < r){
            int size = r-l;
            while (size-->0){
                int u = queue[l++];
                seen[u] = true;
                for(int i = head[u], v; i > 0; i = next[i]){
                    v = to[i];
                    if(--inDegree[v] == 0)queue[r++] = v;
                }
            }
        }
        for (int u : set) {
            if(!seen[u])return false;
        }
        return true;
    }

    static void insert(int u, int v){
        next[cnt] = head[u];
        to[cnt] = v;
        head[u] = cnt++;
        inDegree[v]++;
    }

    static void build(){
        cnt = 1;
        l = r = 0;
        for (int i = 1; i < 61; i++) {
            head[i] = inDegree[i] = 0;
            top[i] = left[i] = 61;
            down[i] = right[i] = -1;
            Arrays.fill(isConnected[i],false);
            seen[i] = false;
        }
    }
}
```

### 💡 Approach 3: im the best  — [`Solution1591_StrangePrinterIi_Approach3.java`](./Solution1591_StrangePrinterIi_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/strange-printer-ii/solutions/8031773/)_

```java
import java.util.*;

public class Solution1591_StrangePrinterIi_Approach3 {
    public boolean isPrintable(int[][] targetGrid) {
        int m = targetGrid.length;
        int n = targetGrid[0].length;
        
        // 1. Find boundaries for each color (1-60)
        int[] minR = new int[61], maxR = new int[61];
        int[] minC = new int[61], maxC = new int[61];
        Arrays.fill(minR, 61); Arrays.fill(minC, 61);
        Arrays.fill(maxR, -1); Arrays.fill(maxC, -1);
        
        Set<Integer> colors = new HashSet<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int c = targetGrid[i][j];
                colors.add(c);
                minR[c] = Math.min(minR[c], i);
                maxR[c] = Math.max(maxR[c], i);
                minC[c] = Math.min(minC[c], j);
                maxC[c] = Math.max(maxC[c], j);
            }
        }
        
        // 2. Build Dependency Graph
        List<Integer>[] adj = new ArrayList[61];
        for (int i = 0; i < 61; i++) adj[i] = new ArrayList<>();
        int[] inDegree = new int[61];
        
        for (int color : colors) {
            // Check the rectangular area of 'color'
            for (int r = minR[color]; r <= maxR[color]; r++) {
                for (int c = minC[color]; c <= maxC[color]; c++) {
                    int otherColor = targetGrid[r][c];
                    if (otherColor != color) {
                        // color must be printed BEFORE otherColor
                        if (!adj[color].contains(otherColor)) {
                            adj[color].add(otherColor);
                            inDegree[otherColor]++;
                        }
                    }
                }
            }
        }
        
        // 3. Kahn's Algorithm (Topological Sort)
        Queue<Integer> queue = new LinkedList<>();
        for (int color : colors) {
            if (inDegree[color] == 0) queue.offer(color);
        }
        
        int count = 0;
        while (!queue.isEmpty()) {
            int u = queue.poll();
            count++;
            for (int v : adj[u]) {
                inDegree[v]--;
                if (inDegree[v] == 0) queue.offer(v);
            }
        }
        
        return count == colors.size();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1591_StrangePrinterIi_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_1591_strange_printer_ii/java/Solution1591_StrangePrinterIi_Approach1Test.java)
- [`Solution1591_StrangePrinterIi_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_1591_strange_printer_ii/java/Solution1591_StrangePrinterIi_Approach2Test.java)
- [`Solution1591_StrangePrinterIi_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_1591_strange_printer_ii/java/Solution1591_StrangePrinterIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
