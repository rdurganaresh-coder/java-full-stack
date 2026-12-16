<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3515 — Shortest Path in a Weighted Tree

### *Trees & Tries · Array, Tree, Depth-First Search, Binary Indexed Tree, Segment Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3515** | 🔴 Hard | Array, Tree, Depth-First Search, Binary Indexed Tree, Segment Tree | [`Solution3515_ShortestPathInAWeightedTree_Approach1.java`](./Solution3515_ShortestPathInAWeightedTree_Approach1.java) · [`Solution3515_ShortestPathInAWeightedTree_Approach2.java`](./Solution3515_ShortestPathInAWeightedTree_Approach2.java) · [`Solution3515_ShortestPathInAWeightedTree_Approach3.java`](./Solution3515_ShortestPathInAWeightedTree_Approach3.java) | [Open Problem](https://leetcode.com/problems/shortest-path-in-a-weighted-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` and an undirected, weighted tree rooted at node 1 with `n` nodes numbered from 1 to `n`. This is represented by a 2D array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i, w_i]` indicates an undirected edge from node `u_i` to `v_i` with weight `w_i`.

You are also given a 2D integer array `queries` of length `q`, where each `queries[i]` is either:

  * `[1, u, v, w']` – **Update** the weight of the edge between nodes `u` and `v` to `w'`, where `(u, v)` is guaranteed to be an edge present in `edges`.
  * `[2, x]` – **Compute** the **shortest** path distance from the root node 1 to node `x`.



Return an integer array `answer`, where `answer[i]` is the **shortest** path distance from node 1 to `x` for the `i^th` query of `[2, x]`.

**Example 1:**

**Input:** n = 2, edges = [[1,2,7]], queries = [[2,2],[1,1,2,4],[2,2]]

**Output:** [7,4]

**Explanation:**

![](./images/lc_3515_shortest_path_in_a_weighted_tree_img1.png)

  * Query `[2, 2]`: The shortest path from root node 1 to node 2 is 7.
  * Query `[1, 1, 2, 4]`: The weight of edge `(1, 2)` changes from 7 to 4.
  * Query `[2, 2]`: The shortest path from root node 1 to node 2 is 4.



**Example 2:**

**Input:** n = 3, edges = [[1,2,2],[1,3,4]], queries = [[2,1],[2,3],[1,1,3,7],[2,2],[2,3]]

**Output:** [0,4,2,7]

**Explanation:**

![](./images/lc_3515_shortest_path_in_a_weighted_tree_img2.png)

  * Query `[2, 1]`: The shortest path from root node 1 to node 1 is 0.
  * Query `[2, 3]`: The shortest path from root node 1 to node 3 is 4.
  * Query `[1, 1, 3, 7]`: The weight of edge `(1, 3)` changes from 4 to 7.
  * Query `[2, 2]`: The shortest path from root node 1 to node 2 is 2.
  * Query `[2, 3]`: The shortest path from root node 1 to node 3 is 7.



**Example 3:**

**Input:** n = 4, edges = [[1,2,2],[2,3,1],[3,4,5]], queries = [[2,4],[2,3],[1,2,3,3],[2,2],[2,3]]

**Output:** [8,3,2,5]

**Explanation:**

![](./images/lc_3515_shortest_path_in_a_weighted_tree_img3.png)

  * Query `[2, 4]`: The shortest path from root node 1 to node 4 consists of edges `(1, 2)`, `(2, 3)`, and `(3, 4)` with weights `2 + 1 + 5 = 8`.
  * Query `[2, 3]`: The shortest path from root node 1 to node 3 consists of edges `(1, 2)` and `(2, 3)` with weights `2 + 1 = 3`.
  * Query `[1, 2, 3, 3]`: The weight of edge `(2, 3)` changes from 1 to 3.
  * Query `[2, 2]`: The shortest path from root node 1 to node 2 is 2.
  * Query `[2, 3]`: The shortest path from root node 1 to node 3 consists of edges `(1, 2)` and `(2, 3)` with updated weights `2 + 3 = 5`.



**Constraints:**

  * `1 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i] == [u_i, v_i, w_i]`
  * `1 <= u_i, v_i <= n`
  * `1 <= w_i <= 10^4`
  * The input is generated such that `edges` represents a valid tree.
  * `1 <= queries.length == q <= 10^5`
  * `queries[i].length == 2` or `4`
    * `queries[i] == [1, u, v, w']` or,
    * `queries[i] == [2, x]`
    * `1 <= u, v, x <= n`
    * `(u, v)` is always an edge from `edges`.
    * `1 <= w' <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: FenTree + DFS - Deatailed Explanation - Python/Java/C++ — [`Solution3515_ShortestPathInAWeightedTree_Approach1.java`](./Solution3515_ShortestPathInAWeightedTree_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

1. **Preprocessing with DFS**:
- Run a DFS from the root (node $1$) to compute:
    - The initial distance from node $1$ to each node.
    - An path (`t_in` and `t_out` values) so that the subtree of each node corresponds to a contiguous segment in the path order.

2. **Mapping Each Edge to a Parent–Child Relation**:
- Since the tree is rooted at node 1, for any edge $(u,v)$ one of the two will be the parent and the other the child.
- We can then store the current weight for each edge.

3. **Range Updates using a Fenwick Tree:**
- An update on an edge changes the distance of every node in the subtree of the child by a fixed delta (`d`). We can support such range-addition updates (and point queries to know the extra delta that has been applied) using a FenTree.
- In a Fentree that supports range updates and point queries you update the range $[L,R]$ (where $L=t_in[child]$ and $R=t_out[child]$) with the value $d=new_w−old_w$. Then to answer a query (shortest path from $1$ to node $x$), you just add the tree’s point query at index  $t_in[x]$ to the initial distance computed by DFS.

4. **Processing Queries**:
- For query $[1,u,v,w′]$:
First, decide which is the parent and which is the child. Then compute the $d$ change and update the tree on the child’s subtree. Also update the stored weight.

- For query $[2,x]$:
Answer the query by returning $dist[x]+tree.query(tin[x])$ where $dist[x]$ was computed in the DFS.

**Complexity**

- Time complexity: $O((n+q)logn)$

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/shortest-path-in-a-weighted-tree/solutions/6644961/)_

```java
import java.util.*;

public class Solution3515_ShortestPathInAWeightedTree_Approach1 {
    static class FenTree {
        int[] tree;
        int n;

        FenTree(int n) {
            this.n = n;
            tree = new int[n + 2];
        }

        void update(int i, int d) {
            while (i <= n) {
                tree[i] += d;
                i += i & -i;
            }
        }

        int query(int i) {
            int sum = 0;
            while (i > 0) {
                sum += tree[i];
                i -= i & -i;
            }
            return sum;
        }

        void rangeUpdate(int l, int r, int d) {
            update(l, d);
            update(r + 1, -d);
        }
    }

    public int[] treeQueries(int n, int[][] edges, int[][] queries) {
        Map<Integer, List<int[]>> adj = new HashMap<>();
        for (int i = 1; i <= n; i++) adj.put(i, new ArrayList<>());

        for (int[] e : edges) {
            int u = e[0], v = e[1], w = e[2];
            adj.get(u).add(new int[]{v, w});
            adj.get(v).add(new int[]{u, w});
        }

        int[] t_in = new int[n + 1];
        int[] t_out = new int[n + 1];
        int[] dist = new int[n + 1];
        int[] time = {1};
        Map<String, Integer> mp = new HashMap<>();

        dfs(1, 0, 0, adj, t_in, t_out, dist, time, mp);

        FenTree tree = new FenTree(n);
        List<Integer> ansList = new ArrayList<>();

        for (int[] q : queries) {
            if (q[0] == 1) {
                int u = q[1], v = q[2], newW = q[3];
                int parent = (t_in[u] < t_in[v]) ? u : v;
                int child = (t_in[u] < t_in[v]) ? v : u;

                String key = parent + "," + child;
                int oldW = mp.get(key);
                int d = newW - oldW;

                tree.rangeUpdate(t_in[child], t_out[child], d);
                mp.put(key, newW);
            } else {
                int x = q[1];
                int total = dist[x] + tree.query(t_in[x]);
                ansList.add(total);
            }
        }

        int[] ans = new int[ansList.size()];
        for (int i = 0; i < ansList.size(); i++) {
            ans[i] = ansList.get(i);
        }

        return ans;
    }

    private void dfs(int u, int parent, int d, Map<Integer, List<int[]>> adj,
                     int[] t_in, int[] t_out, int[] dist, int[] time,
                     Map<String, Integer> mp) {
        dist[u] = d;
        t_in[u] = time[0]++;

        for (int[] nei : adj.get(u)) {
            int v = nei[0], w = nei[1];
            if (v != parent) {
                mp.put(u + "," + v, w);
                dfs(v, u, d + w, adj, t_in, t_out, dist, time, mp);
            }
        }
        t_out[u] = time[0] - 1;
    }
}
```

### 💡 Approach 2: 🧩Range Update (Fenwick) + Euler Tour | Beats 100%🚀| Brute + Optimal | Java, JavaScript,Python ,C++ — [`Solution3515_ShortestPathInAWeightedTree_Approach2.java`](./Solution3515_ShortestPathInAWeightedTree_Approach2.java)

#### 📝 Explanation

**📘 **Problem Description**

You are given a **weighted, undirected tree** of `n` nodes, rooted at node `1`.
Each edge `(u, v, w)` means there is an edge between `u` and `v` with weight `w`.

You must process two types of queries:

**1️⃣ Update edge weight**

**2️⃣ Query shortest distance**

Return the answers for all type-2 queries.

---

**🧠 **Intuition 1 — Brute Force (Dijkstra for every query)**

The simplest idea:

**❗ For every distance query `[2, x]`, run Dijkstra from node 1.**

Since the tree is weighted, BFS will not work reliably, so Dijkstra is the safest brute-force approach.

And when an edge weight changes, we simply update the adjacency list.

---

**🧪 **Dry Run of Brute Force**

Example:

---

**Query 1: [2,4]**

Run Dijkstra:

Answer = **8**

---

**Query 2: [2,3]**

Run Dijkstra again:

Answer = **3**

---

**Query 3: [1,2,3,3]**

Update edge (2,3) weight from 1 → 3
No output.

---

**Query 4: [2,2]**

Run Dijkstra again:

Answer = **2**

---

**Query 5: [2,3]**

Run Dijkstra again:

Answer = **5**

---

**-------------------------------------------**

**🧡 **Brute Force CODE in All 4 Languages**

**-------------------------------------------**

---

**✅ **JavaScript — Brute Force**

---

**✅ **Python — Brute Force**

---

**✅ **C++ — Brute Force**

---

**🧮 **Brute Force Complexity**

---

**🚨 **Why It Gives TLE**

* Every type-2 query recomputes Dijkstra from scratch
* Weight updates force full recomputation
* Too slow for `100,000` queries

---

**🧠 **Intuition 2 — Optimal Approach**

The key observation:

**⭐ **This is a TREE**

* There is **exactly one** path from root → any node.
* So distance from 1 → x is simply:

When an edge weight is updated (u, v):

**Only the **subtree** below that edge is affected.**

Example:

If the edge (2–3) changes, then:

✔ Node 3
✔ Node 3’s children
✔ All grandchildren

…their distances all change by the same **difference**.

This suggests:

**We must support**

* Add a value to an **entire subtree**
* Query a single node’s updated distance

This is exactly what **Euler Tour + Fenwick Tree** solves.

---

**🔍 **Concept: How Euler Tour Helps**

In DFS, we assign each node a time when we **enter** it:

In a tree, **all nodes in the subtree of x** appear consecutively between:

For example tree:

DFS order & intervals:

| Node | tin | tout | Subtree nodes |
| ---- | --- | ---- | ------------- |
| 1    | 1   | 4    | 1,2,4,3       |
| 2    | 2   | 3    | 2,4           |
| 4    | 3   | 3    | 4             |
| 3    | 4   | 4    | 3             |

This converts:

**"update all nodes in subtree(x)"**

into

**"update all array positions in index range [tin[x], tout[x]]"**

---

**🔍 **Concept: How Fenwick Tree Helps**

Fenwick Tree (BIT) efficiently supports:

**✔ Range add**

**✔ Point query**

Using the difference array trick:

To add a value `val` to all indices in `[l, r]`:

And to get the accumulated value at index `i`:

This gives:

**✔ Fast subtree updates**

**✔ Fast per-node queries**

**✔ Works perfectly with Euler Tour mapping**

---

**🔥 **Putting It All Together**

When an edge `(u, v)` weight changes from `old → new`:

1. Compute `diff = new - old`
2. Determine the **deeper node** = child
3. Apply subtree update:

To answer distance to node x:

This avoids recomputing the entire tree after each update.

---

**🧪 **Dry Run of the Optimal Method**

Tree:

DFS gives tin/tout:

Original distances:

**Query 1: [2,4]**

**Query 2: [2,3]**

**Query 3: [1,2,3,3]**

Update edge (2–3) from 1 → 3
`diff = +2`

Deeper node is `3`.

Apply subtree update:

Meaning nodes:

**Query 4: [2,2]**

**Query 5: [2,3]**

Result: `[8, 3, 2, 5]`

---

**-----------------------------------**

**🟩 **Optimal Code in All Languages**

**-----------------------------------**

---

**✅ **JavaScript (Optimal)**

---

**✅ **Java (Optimal)**

---

**✅ **C++ (Optimal)**

---

**🐍 **Python (Optimal)**

---

**🧮 **Time & Space Complexity**

**Time Complexity**

**Space Complexity**

---

_Explanation source: [original post](https://leetcode.com/problems/shortest-path-in-a-weighted-tree/solutions/7348183/)_

```java
import java.util.*;

class Fenwick {
    int n;
    long[] bit;
    Fenwick(int n){
        this.n=n;
        bit=new long[n+1];
    }
    void update(int i,long val){
        while(i<=n){
            bit[i]+=val;
            i+=i&-i;
        }
    }
    void rangeUpdate(int l,int r,long val){
        update(l,val);
        update(r+1,-val);
    }
    long query(int i){
        long sum=0;
        while(i>0){
            sum+=bit[i];
            i-=i&-i;
        }
        return sum;
    }
}

public class Solution3515_ShortestPathInAWeightedTree_Approach2 {
    public long[] treeQueries(int n, int[][] edges, int[][] queries) {
        List<List<int[]>> adj=new ArrayList<>();
        for(int i=0;i<=n;i++) adj.add(new ArrayList<>());

        Map<String,Integer> weight=new HashMap<>();

        for(int[] e:edges){
            int u=e[0], v=e[1], w=e[2];
            adj.get(u).add(new int[]{v,w});
            adj.get(v).add(new int[]{u,w});
            weight.put(key(u,v), w);
        }

        int[] parent=new int[n+1];
        int[] tin=new int[n+1];
        int[] tout=new int[n+1];
        long[] dist=new long[n+1];

        int[] timer={1};

        dfs(1,0,adj,parent,dist,tin,tout,timer);

        Fenwick fen=new Fenwick(n+2);
        List<Long> ans=new ArrayList<>();

        for(int[] q:queries){
            if(q[0]==1){
                int u=q[1], v=q[2], w=q[3];
                int old=weight.get(key(u,v));
                weight.put(key(u,v), w);
                long diff=w-old;

                int child = parent[u]==v ? u : v;

                fen.rangeUpdate(tin[child], tout[child], diff);
            }
            else{
                int x=q[1];
                ans.add(dist[x] + fen.query(tin[x]));
            }
        }

        long[] res=new long[ans.size()];
        for(int i=0;i<ans.size();i++) res[i]=ans.get(i);
        return res;
    }

    static void dfs(int node,int par,List<List<int[]>> adj,int[] parent,long[] dist,int[] tin,int[] tout,int[] timer){
        parent[node]=par;
        tin[node]=timer[0]++;

        for(int[] p:adj.get(node)){
            int nxt=p[0], w=p[1];
            if(nxt==par) continue;
            dist[nxt]=dist[node]+w;
            dfs(nxt,node,adj,parent,dist,tin,tout,timer);
        }
        tout[node]=timer[0]-1;
    }

    static String key(int u,int v){
        return u<v ? u+"-"+v : v+"-"+u;
    }
}
```

### 💡 Approach 3: ✅ Detailed explanation | Java — [`Solution3515_ShortestPathInAWeightedTree_Approach3.java`](./Solution3515_ShortestPathInAWeightedTree_Approach3.java)

#### 📝 Explanation

**Intuition**

The problem involves managing a tree structure where we need to handle two types of operations efficiently:
1. **Update** the weight of an edge between two nodes.
2. **Query** the sum of edge weights from the root to a given node.

The key insight is that each query requires the sum of weights along a path from the root to a node, which can be efficiently managed using **Euler Tour (In-Time and Out-Time)** and a **Fenwick Tree (Binary Indexed Tree)**. This allows us to perform both updates and queries in logarithmic time.

**Approach**

1. **Tree Representation**:
   - Represent the tree using an adjacency list, storing edges with their weights.
   - Perform a **DFS traversal** to compute:
     - **In-Time (`tin`) and Out-Time (`tout`)**: Used to represent the subtree of each node as a range in a linear array.
     - **Parent and Depth**: Track parent-child relationships and node depths.
     - **Root Distance (`rootD`)**: The sum of edge weights from the root to each node.

2. **Fenwick Tree (BIT)**:
   - Used to efficiently handle **range updates** (adding a delta to a subtree) and **point queries** (getting the sum up to a point).
   - When an edge weight is updated, the change propagates to all nodes in the subtree of the child node connected to that edge.

3. **Handling Queries**:
   - **Update Query (`1 u v c`)**:
     - Identify the child node (`c`) of the edge being updated.
     - Compute the delta (`new_weight - old_weight`).
     - Apply this delta to the Fenwick Tree over the range `[tin[c], tout[c]]` using **range update** (add delta at `tin[c]` and subtract at `tout[c] + 1`).
   - **Sum Query (`2 u`)**:
     - The result is the original root distance (`rootD[u]`) plus the sum of all updates affecting the path from the root to `u` (queried using `FenwickTree.query(tin[u])`).

**Complexity**

- **Tree Construction (DFS)**:
  - **Time**: `O(N)` (each node and edge is processed once).
  - **Space**: `O(N)` for adjacency list, parent, depth, in-time, out-time, and root distance arrays.

- **Fenwick Tree Operations**:
  - **Update**: `O(log N)` per operation (due to BIT properties).
  - **Query**: `O(log N)` per operation.

- **Overall for `Q` Queries**:
  - **Time**: `O(N + Q log N)` (DFS + each query/update in logarithmic time).
  - **Space**: `O(N)` (storage for tree and Fenwick Tree).

_Explanation source: [original post](https://leetcode.com/problems/shortest-path-in-a-weighted-tree/solutions/6644442/)_

```java
import java.util.*;

class FenwickTree {
    private int size;
    private long[] tree;

    public FenwickTree(int size) {
        this.size = size;
        this.tree = new long[size + 1];
    }

    public void update(int index, long delta) {
        for (; index <= size; index += index & -index) {
            tree[index] += delta;
        }
    }

    public long query(int index) {
        long sum = 0;
        for (; index > 0; index -= index & -index) {
            sum += tree[index];
        }
        return sum;
    }
}

class Tree {
    private int n;
    private List<List<int[]>> adj;
    private int[] tin, tout, parent, depth;
    private long[] rootDistance;
    private int timer;

    public Tree(int n) {
        this.n = n;
        this.adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        this.tin = new int[n + 1];
        this.tout = new int[n + 1];
        this.parent = new int[n + 1];
        this.depth = new int[n + 1];
        this.rootDistance = new long[n + 1];
    }

    public void addEdge(int u, int v, int w) {
        adj.get(u).add(new int[] { v, w });
        adj.get(v).add(new int[] { u, w });
    }

    public void initialize(int root) {
        this.timer = 0;
        dfs(root, 0, 0L);
    }

    private void dfs(int u, int p, long dist) {
        parent[u] = p;
        rootDistance[u] = dist;
        tin[u] = ++timer;
        depth[u] = depth[p] + 1;

        for (int[] edge : adj.get(u)) {
            int v = edge[0], w = edge[1];
            if (v != p) {
                dfs(v, u, dist + w);
            }
        }

        tout[u] = timer;
    }

    public int getInTime(int u) {
        return tin[u];
    }

    public int getOutTime(int u) {
        return tout[u];
    }

    public long getRootDistance(int u) {
        return rootDistance[u];
    }

    public int getParent(int u) {
        return parent[u];
    }

    // New method to get edges for a node
    public List<int[]> getEdges(int u) {
        return adj.get(u);
    }
}

public class Solution3515_ShortestPathInAWeightedTree_Approach3 {
    public int[] treeQueries(int n, int[][] edges, int[][] queries) {
        Tree tree = new Tree(n);

        // Build the tree
        for (int[] edge : edges) {
            tree.addEdge(edge[0], edge[1], edge[2]);
        }
        tree.initialize(1);

        FenwickTree fenwick = new FenwickTree(tree.getOutTime(1));
        int[] upEdgeWeight = new int[n + 1];

        // Initialize upEdgeWeight array using the new getEdges method
        for (int u = 2; u <= n; u++) {
            for (int[] edge : tree.getEdges(u)) {
                if (edge[0] == tree.getParent(u)) {
                    upEdgeWeight[u] = edge[1];
                    break;
                }
            }
        }

        List<Integer> result = new ArrayList<>();

        for (int[] query : queries) {
            if (query[0] == 1) {
                // Update operation
                int u = query[1], v = query[2], newWeight = query[3];
                int child = (tree.getParent(u) == v) ? u : v;

                long delta = newWeight - upEdgeWeight[child];
                fenwick.update(tree.getInTime(child), delta);
                fenwick.update(tree.getOutTime(child) + 1, -delta);
                upEdgeWeight[child] = newWeight;
            } else {
                // Query operation
                int u = query[1];
                long currentDistance = tree.getRootDistance(u) + fenwick.query(tree.getInTime(u));
                result.add((int) currentDistance);
            }
        }

        return result.stream().mapToInt(i -> i).toArray();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3515_ShortestPathInAWeightedTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3515_shortest_path_in_a_weighted_tree/java/Solution3515_ShortestPathInAWeightedTree_Approach1Test.java)
- [`Solution3515_ShortestPathInAWeightedTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3515_shortest_path_in_a_weighted_tree/java/Solution3515_ShortestPathInAWeightedTree_Approach2Test.java)
- [`Solution3515_ShortestPathInAWeightedTree_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3515_shortest_path_in_a_weighted_tree/java/Solution3515_ShortestPathInAWeightedTree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
