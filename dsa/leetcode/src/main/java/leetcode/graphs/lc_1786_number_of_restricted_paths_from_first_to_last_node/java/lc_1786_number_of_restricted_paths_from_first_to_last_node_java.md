<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #1786 — Number of Restricted Paths From First to Last Node

### *Graphs & Shortest Path · Dynamic Programming, Graph Theory, Topological Sort, Heap (Priority Queue), Shortest Path, Dijkstra's Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1786** | 🟡 Medium | Dynamic Programming, Graph Theory, Topological Sort, Heap (Priority Queue), Shortest Path, Dijkstra's Algorithm | [`Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach1.java`](./Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach1.java) · [`Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach2.java`](./Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach2.java) · [`Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach3.java`](./Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-restricted-paths-from-first-to-last-node/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an undirected weighted connected graph. You are given a positive integer `n` which denotes that the graph has `n` nodes labeled from `1` to `n`, and an array `edges` where each `edges[i] = [u_i, v_i, weight_i]` denotes that there is an edge between nodes `u_i` and `v_i` with weight equal to `weight_i`.

A path from node `start` to node `end` is a sequence of nodes `[z_0, z_1,_ z_2, ..., z_k]` such that `z_0 = start` and `z_k = end` and there is an edge between `z_i` and `z_i+1` where `0 <= i <= k-1`.

The distance of a path is the sum of the weights on the edges of the path. Let `distanceToLastNode(x)` denote the shortest distance of a path between node `n` and node `x`. A **restricted path** is a path that also satisfies that `distanceToLastNode(z_i) > distanceToLastNode(z_i+1)` where `0 <= i <= k-1`.

Return _the number of restricted paths from node_ `1` _to node_ `n`. Since that number may be too large, return it **modulo** `10^9 + 7`.

**Example 1:**

![](./images/lc_1786_number_of_restricted_paths_from_first_to_last_node_img1.png)
    
    
    **Input:** n = 5, edges = [[1,2,3],[1,3,3],[2,3,1],[1,4,2],[5,2,2],[3,5,1],[5,4,10]]
    **Output:** 3
    **Explanation:** Each circle contains the node number in black and its distanceToLastNode value in blue. The three restricted paths are:
    1) 1 --> 2 --> 5
    2) 1 --> 2 --> 3 --> 5
    3) 1 --> 3 --> 5
    

**Example 2:**

![](./images/lc_1786_number_of_restricted_paths_from_first_to_last_node_img2.png)
    
    
    **Input:** n = 7, edges = [[1,3,1],[4,1,2],[7,3,4],[2,5,3],[5,6,1],[6,7,2],[7,5,3],[2,6,4]]
    **Output:** 1
    **Explanation:** Each circle contains the node number in black and its distanceToLastNode value in blue. The only restricted path is 1 --> 3 --> 7.
    

**Constraints:**

  * `1 <= n <= 2 * 10^4`
  * `n - 1 <= edges.length <= 4 * 10^4`
  * `edges[i].length == 3`
  * `1 <= u_i, v_i <= n`
  * `u_i != v_i`
  * `1 <= weight_i <= 10^5`
  * There is at most one edge between any two nodes.
  * There is at least one path between any two nodes.

---

## ☕ Java Solutions

### 💡 Approach 1: Java solution || DFS approach — [`Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach1.java`](./Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/number-of-restricted-paths-from-first-to-last-node/solutions/7454885/)_

```java
import java.util.*;

public class Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach1 {
    int mod = 1000000007;

    public class Pair {
        int vtx;
        long cost;

        public Pair(int vtx, long cost) {
            this.vtx = vtx;
            this.cost = cost;
        }
    }

    public int countRestrictedPaths(int n, int[][] edges) {
        HashMap<Integer, HashMap<Integer, Integer>> map = new HashMap<>();
        for (int i = 1; i <= n; i++) {
            map.put(i, new HashMap<>());
        }
        for (int[] arr : edges) {
            int a = arr[0];
            int b = arr[1];
            int cost = arr[2];
            map.get(a).put(b, cost);
            map.get(b).put(a, cost);
        }

        long[] dis = new long[n + 1];
        Arrays.fill(dis, Long.MAX_VALUE);
        dijkstra(map, dis);
        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);
        return dfs(1, n, dp, map, dis);
    }

    public void dijkstra(HashMap<Integer, HashMap<Integer, Integer>> map, long[] dis) {
        PriorityQueue<Pair> pq = new PriorityQueue<>(new Comparator<Pair>() {
            @Override
            public int compare(Pair o1, Pair o2) {
                return Long.compare(o1.cost, o2.cost);
            }
        });
        int n = dis.length - 1;
        dis[n] = 0;
        pq.add(new Pair(n, 0));
        while (!pq.isEmpty()) {
            Pair rv = pq.poll();
            int vtx = rv.vtx;
            long cost = rv.cost;
            if (cost > dis[vtx]) continue;

            for (int nbrs : map.get(vtx).keySet()) {
                long c = map.get(vtx).get(nbrs) + cost;
                if (c < dis[nbrs]) {
                    dis[nbrs] = c;
                    pq.add(new Pair(nbrs, c));
                }
            }
        }
    }

    public int dfs(int node, int n, int[] dp, HashMap<Integer, HashMap<Integer, Integer>> map, long[] dis) {
        if (node == n) {
            return 1;
        }
        if (dp[node] != -1) {
            return dp[node];
        }

        long a = 0;
        for (int nbrs : map.get(node).keySet()) {

            if (dis[node] > dis[nbrs]) {
                a = (a + dfs(nbrs, n, dp, map, dis)) % mod;
            }
        }
        return dp[node] = (int) (a % mod);
    }
}
```

### 💡 Approach 2: BFS + DP MEMO IN java — [`Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach2.java`](./Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
First -> Simple Dijkshtra Algo
then traverse in revrse from n to 0;
Again apply dp with memo;
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(ElogV)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(N)

_Explanation source: [original post](https://leetcode.com/problems/number-of-restricted-paths-from-first-to-last-node/solutions/8354600/)_

```java
import java.util.*;

public class Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach2 {
    public int countRestrictedPaths(int n, int[][] edges) {
        int rows=edges.length;
        int cols=edges[0].length;
        List<List<int[]>> adj=new ArrayList<>();
        for(int i=0; i<=n; i++){
            adj.add(new ArrayList<>());
        }
        for(int[]edge:edges){
            int u=edge[0];
            int v=edge[1];
            int w=edge[2];
            adj.get(u).add(new int[]{v,w});
            adj.get(v).add(new int[]{u,w});
        }
        int[]dist=new int[n+1];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[n]=0;
        PriorityQueue<int[]>pq=new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));
        pq.add(new int[]{n,0});
        while(!pq.isEmpty()){
            int[]curr=pq.poll();
            int d=curr[1];
            int u=curr[0];
            if(d>dist[u]) continue;
            for(int []neigh:adj.get(u)){
                int v=neigh[0];
                int weight=neigh[1];
                if(dist[u]+weight<dist[v]){
                    dist[v]=dist[u]+weight;
                    pq.add(new int[]{v,dist[v]});
                }
            }
        }
        int[]dp=new int[n+1];
        Arrays.fill(dp,-1);
        return dfs(1,n,adj,dist,dp);
    }
    private int dfs(int u,int n,List<List<int[]>>adj,int[]dist,int[]dp){
        if(u==n) return 1;
        if(dp[u]!=-1) return dp[u];
        long totalWays=0;
        for(int []neigh:adj.get(u)){
            int v=neigh[0];
            if(dist[u]>dist[v]) {
                totalWays=(totalWays+dfs(v,n,adj,dist,dp)) % 1000000007;
            }
        }
        return dp[u]=(int)totalWays;
    }
}
```

### 💡 Approach 3: dijkstra + dp  — [`Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach3.java`](./Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach3.java)

```java
import java.util.*;

public class Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach3 {
    public int countRestrictedPaths(int n, int[][] edges) {
        int mod = 1000000007;
        List<int[]>[] paths = new ArrayList[n + 1];
        for(int i = 0; i <= n; i++){
            paths[i] = new ArrayList<>();
        }
        for(int[] x: edges){
            int u = x[0], v = x[1], w = x[2];
            paths[u].add(new int[]{v, w});
            paths[v].add(new int[]{u, w});
        }

        int[] weight = new int[n + 1];
        Arrays.fill(weight, Integer.MAX_VALUE);
        weight[n] = 0;

        Queue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        pq.add(new int[]{n, 0});

        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int u = curr[0], w = curr[1];

            if(w > weight[u]) continue;

            for(int[] x: paths[u]){
                int v = x[0], t = x[1];
                if(weight[v] > t + w){
                    weight[v] = t + w;
                    pq.add(new int[]{v, weight[v]});
                }
            }
        }

        int[] dp = new int[n + 1];
        dp[n] = 1;
        pq.add(new int[]{n, 0});
        boolean[] visited = new boolean[n + 1];
        visited[n] = true;

        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int u = curr[0], w = curr[1];

            for(int[] x: paths[u]){
                int v = x[0];
                if(weight[v] > weight[u]){
                    dp[v] = (dp[v] + dp[u]) % mod;
                    if(!visited[v]){
                        pq.add(new int[]{v, weight[v]});
                        visited[v] = true;
                    }
                }
            }
        }

        return dp[1];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_1786_number_of_restricted_paths_from_first_to_last_node/java/Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach1Test.java)
- [`Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_1786_number_of_restricted_paths_from_first_to_last_node/java/Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach2Test.java)
- [`Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_1786_number_of_restricted_paths_from_first_to_last_node/java/Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
