<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #3311 — Construct 2D Grid Matching Graph Layout

### *Matrices & Grids · Array, Hash Table, Graph Theory, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3311** | 🔴 Hard | Array, Hash Table, Graph Theory, Matrix | [`Solution3311_Construct2dGridMatchingGraphLayout.java`](./Solution3311_Construct2dGridMatchingGraphLayout.java) | [Open Problem](https://leetcode.com/problems/construct-2d-grid-matching-graph-layout/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D integer array `edges` representing an **undirected** graph having `n` nodes, where `edges[i] = [u_i, v_i]` denotes an edge between nodes `u_i` and `v_i`.

Construct a 2D grid that satisfies these conditions:

  * The grid contains **all nodes** from `0` to `n - 1` in its cells, with each node appearing exactly **once**.
  * Two nodes should be in adjacent grid cells (**horizontally** or **vertically**) **if and only if** there is an edge between them in `edges`.



It is guaranteed that `edges` can form a 2D grid that satisfies the conditions.

Return a 2D integer array satisfying the conditions above. If there are multiple solutions, return _any_ of them.

**Example 1:**

**Input:** n = 4, edges = [[0,1],[0,2],[1,3],[2,3]]

**Output:** [[3,1],[2,0]]

**Explanation:**

![](./images/lc_3311_construct_2d_grid_matching_graph_layout_img1.png)

**Example 2:**

**Input:** n = 5, edges = [[0,1],[1,3],[2,3],[2,4]]

**Output:** [[4,2,3,1,0]]

**Explanation:**

![](./images/lc_3311_construct_2d_grid_matching_graph_layout_img2.png)

**Example 3:**

**Input:** n = 9, edges = [[0,1],[0,4],[0,5],[1,7],[2,3],[2,4],[2,5],[3,6],[4,6],[4,7],[6,8],[7,8]]

**Output:** [[8,6,3],[7,4,2],[1,0,5]]

**Explanation:**

![](./images/lc_3311_construct_2d_grid_matching_graph_layout_img3.png)

**Constraints:**

  * `2 <= n <= 5 * 10^4`
  * `1 <= edges.length <= 10^5`
  * `edges[i] = [u_i, v_i]`
  * `0 <= u_i < v_i < n`
  * All the edges are distinct.
  * The input is generated such that `edges` can form a 2D grid that satisfies the conditions.

---

## ☕ Java Solutions

### 💡 Approach 1: Simple grid formation — [`Solution3311_Construct2dGridMatchingGraphLayout.java`](./Solution3311_Construct2dGridMatchingGraphLayout.java)

#### 📝 Explanation

**Intuition**

- Make AdjacencyList using buildGraph method
- Maintain vis (containing the row,col in the result grid), to be occupied by it
- Get starting node (having least degree) and start this node by giving the pos = (0,0)
- Do BFS(ensuring adjaceny of all nodes are to be catered)
- While visiting unvisited neighbour do chech the adjacent nodes of the neighbour node (while visiting neighbour node in BFS , you need to give pos of it by looking at the adjacent node which are already placed in grid ie(Adjacent node of neighbour node which are already vis))
**GRID PLACING**

- if curr == startNode (then for valid grid possible for startNode, at max 2 neighbour present so assign(0,1), (1,0))
- else for Other Nodes :-
- Get neighbours of currNode & for each neighbour
- check connectedComponents count (adjacent of neighbour)
- Adjacent = 1 and MaxRow = 0 (then placemtn in col)
- Adjacent = 1 and MaxRow != 0 (then placemtn in row)
for more adjacents , assuming enough space present in grid in our to accomodate more adjacent components hence maxRow, maxcol change

At the end vis contains all node and position , make grid and retrun grid
**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(n+m)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n+m)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/construct-2d-grid-matching-graph-layout/solutions/6195695/)_

```java
import java.util.*;

public class Solution3311_Construct2dGridMatchingGraphLayout {
    Map<Integer,Set<Integer>> graph;
    Map<Integer,int[]> vis;
    public Map<Integer,Set<Integer>> buildGraph(int[][] edges, int n){
        Map<Integer,Set<Integer>> graph = new HashMap<>();
        for (int i = 0; i <n ; i++){
            graph.put(i, new HashSet<>());
        }
        for (int[] e: edges){
            int u = e[0];
            int v = e[1];
            graph.get(u).add(v);
            graph.get(v).add(u);
        }
        return graph;
    }
    public int[][] constructGridLayout(int n, int[][] edges) {
        Map<Integer,Set<Integer>> graph = buildGraph(edges,n);
        int[] degree = new int[n];
        for (int[] e:edges){
            degree[e[0]] += 1; 
            degree[e[1]] += 1; 
        }

        int minDeg = Integer.MAX_VALUE;
        int startNode = 0;
        for(int i = 0; i  < n ;i++){
            if (minDeg > degree[i]){
                minDeg = degree[i];
                startNode = i;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        vis = new HashMap<>();
        q.add(startNode);
        vis.put(startNode, new int[]{0,0});
        int rows = 1, cols = 1;

        while (!q.isEmpty()){
            int curr = q.poll();
            if (curr == startNode){
                int[][] directions = {{0,1},{1,0}};
                int idx = 0;
                for (int neighbour : graph.get(curr)){
                    q.add(neighbour);
                    vis.put(neighbour, new int[]{directions[idx][0], directions[idx][1]});
                    rows = Math.max(rows, directions[idx][0]+1);
                    cols = Math.max(cols, directions[idx][1]+1);
                    idx+= 1;
                }
        } else {
            for (int neighbour : graph.get(curr)){
                if (vis.containsKey(neighbour)){
                    continue;
                }
                q.add(neighbour);
                int maxRow = -1, maxCol = -1;
                int connectedComp = 0;
                for (int adj : graph.get(neighbour)){
                    if (vis.containsKey(adj)){
                        int[] pos = vis.get(adj);
                        maxRow = Math.max(maxRow, pos[0]);
                        maxCol = Math.max(maxCol, pos[1]);
                        connectedComp += 1;
                    }
                }
                if (connectedComp == 1){
                    if (maxRow == 0){
                        vis.put(neighbour, new int[]{maxRow, maxCol+1});
                        rows = Math.max(rows, maxRow+1);
                        cols = Math.max(cols , maxCol+2);
                    }else {
                        vis.put(neighbour , new int[]{maxRow+1, maxCol});
                        rows = Math.max(rows, maxRow+2);
                        cols = Math.max(cols, maxCol+1);
                    }
                }else {
                    vis.put(neighbour, new int[]{maxRow, maxCol});
                    rows = Math.max(rows, maxRow );
                    cols = Math.max(cols, maxCol);
                }
            }
        }
    }
    int[][] result = new int[rows][cols];
    for (Map.Entry<Integer,int[]> entry: vis.entrySet()){
        int[] pos = entry.getValue();
        result[pos[0]][pos[1]] = entry.getKey();
    }
    return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3311_Construct2dGridMatchingGraphLayoutTest.java`](../../../../../../test/java/leetcode/matrix/lc_3311_construct_2d_grid_matching_graph_layout/java/Solution3311_Construct2dGridMatchingGraphLayoutTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
