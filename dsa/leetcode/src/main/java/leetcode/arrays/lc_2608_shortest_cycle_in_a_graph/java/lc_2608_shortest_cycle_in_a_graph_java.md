<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2608 — Shortest Cycle in a Graph

### *Arrays, Hashing & Greedy · Breadth-First Search, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2608** | 🔴 Hard | Breadth-First Search, Graph Theory | [`Solution2608_ShortestCycleInAGraph_Approach1.java`](./Solution2608_ShortestCycleInAGraph_Approach1.java) · [`Solution2608_ShortestCycleInAGraph_Approach2.java`](./Solution2608_ShortestCycleInAGraph_Approach2.java) | [Open Problem](https://leetcode.com/problems/shortest-cycle-in-a-graph/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a **bi-directional** graph with `n` vertices, where each vertex is labeled from `0` to `n - 1`. The edges in the graph are represented by a given 2D integer array `edges`, where `edges[i] = [u_i, v_i]` denotes an edge between vertex `u_i` and vertex `v_i`. Every vertex pair is connected by at most one edge, and no vertex has an edge to itself.

Return _the length of the**shortest** cycle in the graph_. If no cycle exists, return `-1`.

A cycle is a path that starts and ends at the same node, and each edge in the path is used only once.

**Example 1:**

![](./images/lc_2608_shortest_cycle_in_a_graph_img1.png)
    
    
    **Input:** n = 7, edges = [[0,1],[1,2],[2,0],[3,4],[4,5],[5,6],[6,3]]
    **Output:** 3
    **Explanation:** The cycle with the smallest length is : 0 -> 1 -> 2 -> 0 
    

**Example 2:**

![](./images/lc_2608_shortest_cycle_in_a_graph_img2.png)
    
    
    **Input:** n = 4, edges = [[0,1],[0,2]]
    **Output:** -1
    **Explanation:** There are no cycles in this graph.
    

**Constraints:**

  * `2 <= n <= 1000`
  * `1 <= edges.length <= 1000`
  * `edges[i].length == 2`
  * `0 <= u_i, v_i < n`
  * `u_i != v_i`
  * There are no repeated edges.

---

## ☕ Java Solutions

### 💡 Approach 1: Most Optimal Approach using BFS! — [`Solution2608_ShortestCycleInAGraph_Approach1.java`](./Solution2608_ShortestCycleInAGraph_Approach1.java)

#### 📝 Explanation

**Intuition**

The problem asks us to find the **shortest cycle** in an undirected graph.
A cycle is detected when we revisit an already visited node that is **not the parent** of the current node during traversal.
Using **BFS** helps us find the shortest path naturally, which allows detecting the shortest cycle efficiently.

**Approach**

1. Represent the graph using an adjacency list for efficient traversal.
2. For each node, perform a **BFS** to explore all possible cycles that include that node.
3. Maintain:
   - A `parent` array to track the node from which we arrived.
   - A `level` array to store the distance from the starting node.
4. When a visited node is found that isn’t the parent, it means we found a cycle.
   The cycle length is `level[curr] + level[neighbour] + 1`.
5. Keep track of the smallest such cycle found during all BFS traversals.
6. Return `-1` if no cycle exists.

**Complexity**

- **Time complexity:**
  O(V * (V + E)) — since BFS runs for each node.

- **Space complexity:**
  O(V + E) — for adjacency list, queue, and helper arrays.

_Explanation source: [original post](https://leetcode.com/problems/shortest-cycle-in-a-graph/solutions/7316880/)_

```java
import java.util.*;

public class Solution2608_ShortestCycleInAGraph_Approach1 {
    public int findShortestCycle(int n, int[][] edges) {

        // Represent edge -> graph
        ArrayList<Integer>[] graph = new ArrayList[n];
        for(int i=0; i<n; i++){
            graph[i] = new ArrayList<>();
        }
        for(int i=0; i<edges.length; i++){
            int u = edges[i][0];
            int v = edges[i][1];
            graph[u].add(v);
            graph[v].add(u);
        }

        int shortest = Integer.MAX_VALUE; // ans
        for(int start=0; start<n; start++){
            int[] parent = new int[n]; // will store the parent for each nodes
            Arrays.fill(parent, -1); // initially
            int[] level = new int[n]; // will store the dist from parent node
            Arrays.fill(level, -1); // initially to mark as un-visited

            Queue<Integer> q = new LinkedList<>(); // for bfs
            q.offer(start); // start from this node
            level[start] = 0; // starting dist

            //BFS

            while(!q.isEmpty()){
                int curr = q.poll();
                for(int neighbour : graph[curr]){
                    if(level[neighbour]==-1){ // matlb abhi visited nahi h
                        level[neighbour] = level[curr] + 1; // increase dist
                        parent[neighbour] = curr; // assign parent
                        q.offer(neighbour); // add it to q for next processing
                    }else if(neighbour != parent[curr]){ // visited hai aur parent bhi nahi h, matlb back edge h (kisi ne visit kiya h pkka cycle h)
                    int currCycle = level[neighbour] + level[curr] + 1; // curr tak ka dist + curr se neighbour tak ka dist + 1 (for parent)
                        shortest = Math.min(shortest, currCycle); // update shortest
                    }
                }
            }
        }
        return shortest==Integer.MAX_VALUE? -1 : shortest;
    }
}
```

### 💡 Approach 2: 💡BFS | ✅Clean Code | Java — [`Solution2608_ShortestCycleInAGraph_Approach2.java`](./Solution2608_ShortestCycleInAGraph_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
       Use BFS from each node to track distances and detect cycles
       by revisiting a visited node with a different parent.

       The shortest cycle is found by minimizing the sum of
       distances when a cycle is detected.

_Explanation source: [original post](https://leetcode.com/problems/shortest-cycle-in-a-graph/solutions/6583081/)_

```java
import java.util.*;

public class Solution2608_ShortestCycleInAGraph_Approach2 {
    int max = Integer.MAX_VALUE; 
    
    class Pair {
        int node, parent;
        Pair(int node, int parent) {
            this.node = node;
            this.parent = parent;
        }
    };

    public int findShortestCycle(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
        
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        for (int i = 0; i < n; i++) {
            BFS(graph, i, n);
        }

        return max == Integer.MAX_VALUE ? -1 : max;
    }

    public void BFS(List<List<Integer>> graph, int start, int n) {
        int[] dist = new int[n];
        Arrays.fill(dist, -1);

        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(start, -1));
        dist[start] = 0;

        while (!q.isEmpty()) {
            Pair p = q.poll();
            int node = p.node, parent = p.parent;

            for (int nbr : graph.get(node)) {
                if (nbr == parent) continue;

                if (dist[nbr] == -1) { 
                    dist[nbr] = dist[node] + 1;
                    q.add(new Pair(nbr, node));
                } else { 
                    max = Math.min(max, dist[node] + dist[nbr] + 1);
                }
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2608_ShortestCycleInAGraph_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2608_shortest_cycle_in_a_graph/java/Solution2608_ShortestCycleInAGraph_Approach1Test.java)
- [`Solution2608_ShortestCycleInAGraph_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2608_shortest_cycle_in_a_graph/java/Solution2608_ShortestCycleInAGraph_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
