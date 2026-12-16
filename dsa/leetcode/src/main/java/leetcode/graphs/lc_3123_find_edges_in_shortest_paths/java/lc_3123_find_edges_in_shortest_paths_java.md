<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #3123 — Find Edges in Shortest Paths

### *Graphs & Shortest Path · Depth-First Search, Breadth-First Search, Graph Theory, Heap (Priority Queue), Shortest Path*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3123** | 🔴 Hard | Depth-First Search, Breadth-First Search, Graph Theory, Heap (Priority Queue), Shortest Path | [`Solution3123_FindEdgesInShortestPaths_Approach1.java`](./Solution3123_FindEdgesInShortestPaths_Approach1.java) · [`Solution3123_FindEdgesInShortestPaths_Approach2.java`](./Solution3123_FindEdgesInShortestPaths_Approach2.java) · [`Solution3123_FindEdgesInShortestPaths_Approach3.java`](./Solution3123_FindEdgesInShortestPaths_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-edges-in-shortest-paths/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an undirected weighted graph of `n` nodes numbered from 0 to `n - 1`. The graph consists of `m` edges represented by a 2D array `edges`, where `edges[i] = [a_i, b_i, w_i]` indicates that there is an edge between nodes `a_i` and `b_i` with weight `w_i`.

Consider all the shortest paths from node 0 to node `n - 1` in the graph. You need to find a **boolean** array `answer` where `answer[i]` is `true` if the edge `edges[i]` is part of **at least** one shortest path. Otherwise, `answer[i]` is `false`.

Return the array `answer`.

**Note** that the graph may not be connected.

**Example 1:**

![](./images/lc_3123_find_edges_in_shortest_paths_img1.png)

**Input:** n = 6, edges = [[0,1,4],[0,2,1],[1,3,2],[1,4,3],[1,5,1],[2,3,1],[3,5,3],[4,5,2]]

**Output:** [true,true,true,false,true,true,true,false]

**Explanation:**

The following are **all** the shortest paths between nodes 0 and 5:

  * The path `0 -> 1 -> 5`: The sum of weights is `4 + 1 = 5`.
  * The path `0 -> 2 -> 3 -> 5`: The sum of weights is `1 + 1 + 3 = 5`.
  * The path `0 -> 2 -> 3 -> 1 -> 5`: The sum of weights is `1 + 1 + 2 + 1 = 5`.



**Example 2:**

![](./images/lc_3123_find_edges_in_shortest_paths_img2.png)

**Input:** n = 4, edges = [[2,0,1],[0,1,1],[0,3,4],[3,2,2]]

**Output:** [true,false,false,true]

**Explanation:**

There is one shortest path between nodes 0 and 3, which is the path `0 -> 2 -> 3` with the sum of weights `1 + 2 = 3`.

**Constraints:**

  * `2 <= n <= 5 * 10^4`
  * `m == edges.length`
  * `1 <= m <= min(5 * 10^4, n * (n - 1) / 2)`
  * `0 <= a_i, b_i < n`
  * `a_i != b_i`
  * `1 <= w_i <= 10^5`
  * There are no repeated edges.

---

## ☕ Java Solutions

### 💡 Approach 1: Java - Dijkstra's Algorithm + Set — [`Solution3123_FindEdgesInShortestPaths_Approach1.java`](./Solution3123_FindEdgesInShortestPaths_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- The graph is represented using a `HashMap<Integer, List<Edge>>`, which maps each node to a list of its outgoing edges.
- Implement Dijkstra's algorithm using a `PriorityQueue` to efficiently find the shortest path from node 0 to all other nodes.
- After finding the shortest distances, use a `Queue` to perform a traceback from node n-1 to node 0. During this process, collect all the nodes that are part of the shortest path(s) and stored the edges between them in an encoded `Long` datatype set `Set<Long>`.
- For each edge, check whether both the nodes of that edge are part of the shortest path(s).
- The result is a boolean array where each entry corresponds to whether the edge at that index in the input array is part of at least one shortest path.
**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(V+ElogV)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(|V|)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-edges-in-shortest-paths/solutions/5052485/)_

```java
import java.util.*;

public class Solution3123_FindEdgesInShortestPaths_Approach1 {
    class Edge {
        int node;
        int weight;
        Edge(int node, int weight) {
            this.node = node;
            this.weight = weight;
        }
    }

    public boolean[] findAnswer(int n, int[][] edges) {
        // Initialize graph as an array of lists
        List<Edge>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }
        for (int[] edge : edges) {
            graph[edge[0]].add(new Edge(edge[1], edge[2]));
            graph[edge[1]].add(new Edge(edge[0], edge[2]));
        }

        // Dijkstra's algorithm to find the shortest path distances
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[0] = 0;
        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(e -> e.weight));
        pq.offer(new Edge(0, 0));

        while (!pq.isEmpty()) {
            Edge current = pq.poll();
            int currentNode = current.node;
            int currentWeight = current.weight;

            if (currentWeight > dist[currentNode]) continue;

            for (Edge neighbor : graph[currentNode]) {
                int newDist = dist[currentNode] + neighbor.weight;
                if (newDist < dist[neighbor.node]) {
                    dist[neighbor.node] = newDist;
                    pq.offer(new Edge(neighbor.node, newDist));
                }
            }
        }

        // Use a HashSet to track edges that are part of any shortest path
        Set<Long> shortestPathEdges = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();
        queue.add(n - 1);

        while (!queue.isEmpty()) {
            int currentNode = queue.poll();
            for (Edge neighbor : graph[currentNode]) {
                if (dist[currentNode] - neighbor.weight == dist[neighbor.node]) {
                    long edgeKey = encodeEdge(neighbor.node, currentNode);
                    if (!shortestPathEdges.contains(edgeKey)) {
                        shortestPathEdges.add(edgeKey);
                        queue.add(neighbor.node);
                    }
                }
            }
        }

        // Generate the final answer
        boolean[] answer = new boolean[edges.length];
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0], v = edges[i][1];
            long edgeForward = encodeEdge(u, v);
            long edgeBackward = encodeEdge(v, u);
            answer[i] = shortestPathEdges.contains(edgeForward) || shortestPathEdges.contains(edgeBackward);
        }

        return answer;
    }

    // Helper function to encode an edge (u, v) as a unique long key
    private long encodeEdge(int u, int v) {
        return ((long) u << 32) | (v & 0xFFFFFFFFL);
    }
}
```

### 💡 Approach 2: java solution || Dijkstra Algorithm  — [`Solution3123_FindEdgesInShortestPaths_Approach2.java`](./Solution3123_FindEdgesInShortestPaths_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: O(E∗V+∣E∣∗Log∣V∣)

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(V2)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-edges-in-shortest-paths/solutions/7535688/)_

```java
import java.util.*;

public class Solution3123_FindEdgesInShortestPaths_Approach2 {
    public class Pair{
        int vtx;
        int cost;
        public Pair(int vtx, int cost){
            this.vtx = vtx;
            this.cost = cost;
        }
    }
    public boolean[] findAnswer(int n, int[][] edges) {
        HashMap<Integer,HashMap<Integer,Integer>> map = new HashMap<>();
        for(int i = 0; i<n; i++){
            map.put(i,new HashMap<>());
        }
        for(int[] arr : edges){
            int a = arr[0];
            int b = arr[1];
            int c = arr[2];
            map.get(a).put(b,c);
            map.get(b).put(a,c);
        }

        int[] start = dijkstra(map,0);
        int[] end = dijkstra(map,n-1);

        boolean[] ans = new boolean[edges.length];
        int i = 0;
        for(int[] arr : edges){
            int a = arr[0];
            int b = arr[1];
            int c = arr[2];
            if(start[a] + end[b]+c == start[n-1]){
                ans[i] = true;
            }
            if(start[b] + c + end[a] == start[n-1]){
                ans[i] = true;
            }
            i++;
        }
        return ans;
    }
    public int[] dijkstra(HashMap<Integer,HashMap<Integer,Integer>> map, int src){
        PriorityQueue<Pair> pq = new PriorityQueue<>(new Comparator<Pair>(){
            @Override
            public int compare(Pair o1, Pair o2){
                return o1.cost - o2.cost;
            }
        });

        pq.add(new Pair(src,0));
        int[] dis = new int[map.size()];
        Arrays.fill(dis,(int)(1e9));
        dis[src] = 0;
        while(!pq.isEmpty()){
            Pair rv = pq.poll();
            int vtx = rv.vtx;
            int cost = rv.cost;
            for(int nbrs : map.get(vtx).keySet()){
                int c = map.get(vtx).get(nbrs) + cost;
                if(c < dis[nbrs]){
                    dis[nbrs] = c;
                    pq.add(new Pair(nbrs,c));
                }
            }
        }
        return dis;
    }
}
```

### 💡 Approach 3: BEST SOLUTION , YOU EVER FIND !! — [`Solution3123_FindEdgesInShortestPaths_Approach3.java`](./Solution3123_FindEdgesInShortestPaths_Approach3.java)

#### 📝 Explanation

**Intuition**

An edge belongs to a shortest path if it can be part of at least one optimal route from node `0` to node `n-1`.

Instead of checking every possible path, we compute the shortest distance from the source (`0`) to every node and from the destination (`n-1`) to every node using Dijkstra's algorithm.

For an edge `(u, v, wt)` to lie on a shortest path, one of the following **must be true**:

- `distFromSrc[u] + wt + distFromDest[v] == shortestPath`
- `distFromSrc[v] + wt + distFromDest[u] == shortestPath`

If either condition holds, the edge can be used in some shortest path from source to destination.

**Approach**

1. Build an undirected weighted graph.
2. Run Dijkstra from node `0` to obtain `distFromSrc`.
3. Run Dijkstra from node `n-1` to obtain `distFromDest`.
4. Let `shortestPath = distFromSrc[n-1]`.
5. For every edge `(u, v, wt)`:
   - Check whether traversing the edge from `u` to `v` can produce the shortest path.
   - Check whether traversing the edge from `v` to `u` can produce the shortest path.
6. Mark the edge as `true` if either condition is satisfied.
7. Return the resulting boolean array.

**Complexity**

- Time complexity:

  `O((V + E) log V)`

  Two Dijkstra runs are performed, each taking `O((V + E) log V)`.

- Space complexity:

  `O(V + E)`

  For the adjacency list, distance arrays, and priority queue.

_Explanation source: [original post](https://leetcode.com/problems/find-edges-in-shortest-paths/solutions/8327134/)_

```java
import java.util.*;

public class Solution3123_FindEdgesInShortestPaths_Approach3 {
    class State{
        int u;
        long wt;
        State(int u,long wt){
            this.u=u;
            this.wt=wt;
        }
    }

    List<List<State>> graph;

    public boolean[] findAnswer(int n, int[][] edges) {

        graph=new ArrayList<>();
        for(int i=0;i<n;i++) graph.add(new ArrayList<>());

        for(int e[] : edges){
            int u=e[0];
            int v=e[1];
            int wt=e[2];
            graph.get(u).add(new State(v,wt));
            graph.get(v).add(new State(u,wt));
        }

        long dist1[]=dijkstra(n,0);
        long dist2[]=dijkstra(n,n-1);

        boolean ans[]=new boolean[edges.length];

        int i=0;
        for(int e[] : edges){
            int u=e[0];
            int v=e[1];
            int wt=e[2];

            if(dist1[u] != Long.MAX_VALUE && dist2[v] != Long.MAX_VALUE &&
                            dist1[u] + wt + dist2[v] == dist1[n-1])
            {
                ans[i] = true;
            }
            else if(dist2[u] != Long.MAX_VALUE && dist1[v] != Long.MAX_VALUE &&
                    dist2[u] + wt + dist1[v] == dist1[n-1])
            {
                ans[i] = true;
            }
            i++;
        }
        return ans;     
    }

    long[] dijkstra(int n,int src)
    {
        long dist[]=new long[n];
        Arrays.fill(dist,Long.MAX_VALUE);
        dist[src]=0;

        PriorityQueue<State> pq=new PriorityQueue<>((a,b)->Long.compare(a.wt,b.wt));
        pq.offer(new State(src,0));

        while(!pq.isEmpty())
        {
            State curr=pq.poll();
            int u=curr.u;
            long wt1=curr.wt;

            if(wt1 > dist[u]) continue;

            for(State neigh : graph.get(u)){
                int v=neigh.u;
                long wt2=neigh.wt;

                if(dist[u] != Long.MAX_VALUE && wt1+wt2 < dist[v]){
                    dist[v]=wt1+wt2;
                    pq.offer(new State(v,dist[v]));
                }
            }
        }

        return dist;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3123_FindEdgesInShortestPaths_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_3123_find_edges_in_shortest_paths/java/Solution3123_FindEdgesInShortestPaths_Approach1Test.java)
- [`Solution3123_FindEdgesInShortestPaths_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_3123_find_edges_in_shortest_paths/java/Solution3123_FindEdgesInShortestPaths_Approach2Test.java)
- [`Solution3123_FindEdgesInShortestPaths_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_3123_find_edges_in_shortest_paths/java/Solution3123_FindEdgesInShortestPaths_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
