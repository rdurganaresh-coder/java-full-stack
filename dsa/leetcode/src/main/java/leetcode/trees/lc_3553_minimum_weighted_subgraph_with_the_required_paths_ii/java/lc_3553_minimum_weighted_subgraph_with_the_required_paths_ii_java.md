<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3553 — Minimum Weighted Subgraph With the Required Paths II

### *Trees & Tries · Array, Dynamic Programming, Bit Manipulation, Tree, Depth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3553** | 🔴 Hard | Array, Dynamic Programming, Bit Manipulation, Tree, Depth-First Search | [`Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach1.java`](./Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach1.java) · [`Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach2.java`](./Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach2.java) · [`Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach3.java`](./Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-weighted-subgraph-with-the-required-paths-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an **undirected weighted** tree with `n` nodes, numbered from `0` to `n - 1`. It is represented by a 2D integer array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i, w_i]` indicates that there is an edge between nodes `u_i` and `v_i` with weight `w_i`.​

Additionally, you are given a 2D integer array `queries`, where `queries[j] = [src1_j, src2_j, dest_j]`.

Return an array `answer` of length equal to `queries.length`, where `answer[j]` is the **minimum total weight** of a subtree such that it is possible to reach `dest_j` from both `src1_j` and `src2_j` using edges in this subtree.

A **subtree** here is any connected subset of nodes and edges of the original tree forming a valid tree.

**Example 1:**

**Input:** edges = [[0,1,2],[1,2,3],[1,3,5],[1,4,4],[2,5,6]], queries = [[2,3,4],[0,2,5]]

**Output:** [12,11]

**Explanation:**

The blue edges represent one of the subtrees that yield the optimal answer.

![](./images/lc_3553_minimum_weighted_subgraph_with_the_required_paths_ii_img1.jpg)

  * `answer[0]`: The total weight of the selected subtree that ensures a path from `src1 = 2` and `src2 = 3` to `dest = 4` is `3 + 5 + 4 = 12`.

  * `answer[1]`: The total weight of the selected subtree that ensures a path from `src1 = 0` and `src2 = 2` to `dest = 5` is `2 + 3 + 6 = 11`.




**Example 2:**

**Input:** edges = [[1,0,8],[0,2,7]], queries = [[0,1,2]]

**Output:** [15]

**Explanation:**

![](./images/lc_3553_minimum_weighted_subgraph_with_the_required_paths_ii_img2.jpg)

  * `answer[0]`: The total weight of the selected subtree that ensures a path from `src1 = 0` and `src2 = 1` to `dest = 2` is `8 + 7 = 15`.



**Constraints:**

  * `3 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i].length == 3`
  * `0 <= u_i, v_i < n`
  * `1 <= w_i <= 10^4`
  * `1 <= queries.length <= 10^5`
  * `queries[j].length == 3`
  * `0 <= src1_j, src2_j, dest_j < n`
  * `src1_j`, `src2_j`, and `dest_j` are pairwise distinct.
  * The input is generated such that `edges` represents a valid tree.

---

## ☕ Java Solutions

### 💡 Approach 1: 136ms Beats 100%(WITH PICTURE PROOF) | Simple Binary Lifting Template — [`Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach1.java`](./Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach1.java)

#### 📝 Explanation

Ignore Leetcode's stupid sale banner.
**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
First lets choose some node as the root of the tree, it doesnt matter which.

Let $lca(a, b)$ be the Lowest Common Ancestor for nodes a and b
Let $dist(a)$ = root-to-node distance for node a
Let $ans(a, b, c)$ = minimum weighted subgraph for nodes a, b, and c

Let $f(a, b)$ = distance between nodes a and b
$f(a, b) = dist(a) + dist(b) - 2 * dist(lca(a, b))$
$ans(a, b, c) = (f(a, b) + f(b, c) + f(c, a)) / 2$

If we combine like terms and simplify:
$ans(a, b, c) = dist(a)+dist(b)+dist(c) - \\dist(lca(a, b))-dist(lca(b, c))-dist(lca(c, a))$

First we need to find the root-to-node distance for each node.
This is done easily with a simple dfs.

Next we need to be able to find the $lca$ of any two nodes.
Binary Lifting is a perfect technique for this.

Now we can just go through the queries and plug each one into our formula.
**Approach**

<!-- Describe your approach to solving the problem. -->
Look at the comments for more details.
**Complexity**

- Time complexity: $$O((n + m)*log(n))$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n*log(n))$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-weighted-subgraph-with-the-required-paths-ii/solutions/7365193/)_

```java
import java.util.*;

public class Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach1 {
    private int maxDepth = 0, maxPower = 0;
    private int[] depth, dist;
    private int[][] lift;
    private ArrayList<int[]>[] adj;
    public int[] minimumWeight(int[][] edges, int[][] queries) {
        int n = edges.length + 1, m = queries.length;
        lift = new int[16][n];
        depth = new int[n];
        dist = new int[n];
        adj = new ArrayList[n];
        for(int i = 0; i < n; ++i) adj[i] = new ArrayList<int[]>();
        for(int[] edge : edges) {
            int a = edge[0], b = edge[1], c = edge[2];
            adj[a].add(new int[] {b, c});
            adj[b].add(new int[] {a, c});
        }

        dfs(0, 0, 0); //calc depth and root-to-node distance for each node
        initLifting(n); //set up lifting array

        int[] ans = new int[m];
        for(int i = 0; i < m; ++i) {
            int a = queries[i][0], b = queries[i][1], c = queries[i][2];
            ans[i] = dist[a] + dist[b] + dist[c] - dist[lca(a, b)] - dist[lca(b, c)] - dist[lca(c, a)];
        }
        return ans;
    }
    private void initLifting(int n) {
        //standard binary lifting, lift[i][j] = the (2^i)th ancestor of node j
        for(int i = 1; (1 << i) <= maxDepth; ++i) {
            maxPower++;
            for(int j = 0; j < n; ++j) lift[i][j] = lift[i - 1][lift[i - 1][j]];
        }
    }
    private void dfs(int index, int prev, int d) {
        if(d > maxDepth) maxDepth = d; //track total max depth
        depth[index] = d; //track each node's depth
        lift[0][index] = prev; //set this node's 1st ancestor to it's parent 
        for(int[] next : adj[index]) {
            int a = next[0];
            if(a == prev) continue;
            dist[a] = dist[index] + next[1]; //track root to node weight sum
            dfs(a, index, d + 1);
        }
    }
    private int lca(int a, int b) { //Lowest Common Ancestor of nodes a and b
        int diff = depth[a] - depth[b];
        if(diff < 0) { //always make a the lower node and b the higher node for simplicity
            int temp = a;
            a = b;
            b = temp;
            diff = -diff;
        }
        //set a to it's ancestor with the same depth as b
        for(int i = 0; diff > 0; ++i) {
            if((diff & 1) == 1) a = lift[i][a];
            diff >>= 1;
        }
        if(a == b) return b; //if b is an ancestor of a, return early

        //if their (2^i)th ancestor differs, we can safely set a and b to their respective (2^i)th ancestor
        for(int i = maxPower; i >= 0; --i) {
            if(lift[i][a] != lift[i][b]) {
                a = lift[i][a];
                b = lift[i][b];
            }
        }
        return lift[0][a]; //we've found the ancestors of a and b which share the same parent, return the shared parent
    }
}
```

### 💡 Approach 2: Straight forward approach | Beats 71.72% solutions — [`Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach2.java`](./Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach2.java)

#### 📝 Explanation

**Intuition**

the intution behind this are:
1. when we connect source 1 , source 2 and target then there can be a section which could be repeated or overlapped.
2. to remove repeation we should try to look for lowest common ancester

**Approach**

1. we should some how stop repetion of counting or remove the repeated distance.
2. grouping the query optimise the iteration and only relevant are traversed
3. union find is best method to find ancestors and factoring in distance make it more reliable.
4. we are adding smaller size tree to it's higher counterapart

**Complexity**

- Time complexity:
Adj list -> O(n)
Grouping queries -> O(q)
dfs traversal for queries -> O(n+q)
Union find for n nodes -> ~O(n)
Total time complexity -> O(n+q)

- Space complexity:
O(n+q)

_Explanation source: [original post](https://leetcode.com/problems/minimum-weighted-subgraph-with-the-required-paths-ii/solutions/6770437/)_

```java
import java.util.*;

public class Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach2 {
    public int[] minimumWeight(int[][] edges, int[][] queries) {

        //prepare adjcency list
        List<List<int[]>> adj = new ArrayList<>();
        int n = edges.length + 1;
        for(int i=0;i<n;i++) {
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<n-1;i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            int w = edges[i][2];
            adj.get(u).add(new int[]{v,w});
            adj.get(v).add(new int[]{u,w});
        }
        //group queries by vertex so that we only process queries relevant to current vertex 
        List<List<int[]>> queries_by_vertex = new ArrayList<>();
        for(int i=0;i<n;i++) {
            queries_by_vertex.add(new ArrayList<>());
        }
        for(int i=0;i<queries.length;i++) {
            int s1 = queries[i][0];
            int s2 = queries[i][1];
            int s3 = queries[i][2];
            queries_by_vertex.get(s1).add(new int[]{s2,s3,i});
            queries_by_vertex.get(s2).add(new int[]{s3,s1,i});
            queries_by_vertex.get(s3).add(new int[]{s1,s2,i});
        }
        //initialise parent , size, visited , ancester, distance and answer
        int[] parent = new int[n];
        int[] size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
        boolean[] visited = new boolean[n];
        int[] ancester = new int[n];
        for (int i = 0; i < n; i++) {
            ancester[i] = i;
        }
        int[] dist = new int[n];
        int[] answer = new int[queries.length];
        //start dfs
        dfs(0,-1,adj,visited,ancester,dist,answer,parent,size,queries_by_vertex);
        return answer;
    }

    //implement union find 
    private int find(int p, int[] parent) {
        if (p != parent[p]) {
            parent[p] = find(parent[p],parent);
        }
        return parent[p];
    }

    private int union(int[] parent, int[] size, int a, int b) {
        a = find(a,parent);
        b = find(b,parent);
        if (a == b) return a;
        if (size[a] < size[b]) {
            int tmp = a; a = b; b = tmp;
        }
        parent[b] = a;
        size[a] += size[b];
        return a;
    }

    //implemnt dfs with distance and ancestor
    private void dfs(int node,int parentNode, List<List<int[]>> adj, boolean[] visited, int[] ancester, int[] dist, int[] answer, int[] parent, int[] size, List<List<int[]>> queries_by_vertex) {
        visited[node] = true;

        //process queries
        for(int[] q: queries_by_vertex.get(node)) {
            int a=q[0];
            int b=q[1];
            int index=q[2];

            answer[index] += dist[node];

            if(visited[a]) {
                answer[index] -= dist[ancester[find(a,parent)]];
            } 

            if(visited[b]) {
                answer[index] -= dist[ancester[find(b,parent)]];
            } 
        }

        //traverse neighbours
        for(int[] neigh: adj.get(node)) {
            int u = neigh[0];
            int w = neigh[1];
            if(u==parentNode) continue;
            dist[u] = dist[node]+w;
            dfs(u,node,adj,visited,ancester,dist,answer,parent,size,queries_by_vertex);

            //union current node and child subtree
            int newHead = union(parent,size,node,u);
            ancester[newHead] =node;
        }

    }

}
```

### 💡 Approach 3: Binary Lifting JAVA — [`Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach3.java`](./Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach3.java)

#### 📝 Explanation

**Intuition**

To compute any operation between the paths of two node. Binary Lifting helpful in that.

**Approach**

Root the tree at node 0.

Use Binary Lifting to compute the LCA of the sources (s1, s2). Let's say it is 'lca'.

If the LCA(s1, d1) == LCA(s2, d1) then d is on seprate branch than s1 and s2. Therefore we would add sum of path form LCA(s1, s2) to d1.

otherwise Find which path it's is on like of [LCA(s1, s2), s1] or [LCA(s1, s2), s2]. then compute the LCA(s1|s2, d1) and compute the distance between d1 to LCA(s1|s2, d1) and add to the answer.

**Complexity**

- Time complexity: O(n * log(n) + m * logn(n))

- Space complexity: 0 (n + n * log(n))

_Explanation source: [original post](https://leetcode.com/problems/minimum-weighted-subgraph-with-the-required-paths-ii/solutions/6914748/)_

```java
import java.util.*;

public class Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach3 {
    private List<List<Pair>> adList;
    private int[] depth;
    private int[] sum;
    private int[][] dp;

    private void initialize(int[][] edges) {
        int n = edges.length + 1;

        this.adList = new ArrayList<>();
        this.depth = new int[n];
        this.sum = new int[n];
        this.dp = new int[n][18];

        for (int i = 0; i < n; i++) {
            this.adList.add(new ArrayList<>());
        }

         for (int[] edge : edges) {
            this.adList.get(edge[0]).add(new Pair(edge[1], edge[2]));
            this.adList.get(edge[1]).add(new Pair(edge[0], edge[2]));
        }

       
    }

    void dfs(int u, int dep, int s, int p) {
        this.depth[u] = dep;
        this.sum[u] = s;
        if (p != -1) {
            this.dp[u][0] = p;
        }
        for (int k = 0; k < 17; k++) {
            this.dp[u][k + 1] = this.dp[this.dp[u][k]][k];
        }

        for (Pair v : this.adList.get(u)) {
            if (v.first != p) {
                dfs(v.first, dep + 1, s + v.second, u);
            }
        }
    }

    private int LCA(int u, int v) {
        if (u == v) {
            return v;
        }
        int uDepth = depth[u];
        int vDepth = depth[v];

        int x = u;
        int y = v;
        if (uDepth > vDepth) {
            int temp = x;
            x = y;
            y = temp;
        }
        int diff = Math.abs(uDepth - vDepth);
        int bitPos = 0;
        while (diff > 0) {
            int b = diff & 1;
            if (b > 0) {
                y = this.dp[y][bitPos];
            }
            ++bitPos;
            diff >>= 1;
        }
        if (x == y) {
            return x;
        }
        for (int i = 17; i >= 0; i--) {
            if (this.dp[x][i] != this.dp[y][i]) {
                x = this.dp[x][i];
                y = this.dp[y][i];
            }
        }
        return this.dp[x][0];
    }
    private int sumBetweenNode(int u, int v) {
        if (u == v) {
            return 0;
        }
        int lca = LCA(u, v);
        return sum[u] + sum[v] - 2 * sum[lca];
    }
    public int[] minimumWeight(int[][] edges, int[][] queries) {
        int n = edges.length + 1;
        int m = queries.length;
        initialize(edges);
        dfs(0, 0, 0, -1);

        int[] solution = new int[m];

        for (int i = 0; i < m; i++) {
            int s1 = queries[i][0];
            int s2 = queries[i][1];
            int d = queries[i][2];

            int lca = LCA(s1, s2);
            int s = sumBetweenNode(s1, s2);
            int l1 = LCA(s1, d);
            int l2 = LCA(s2, d);

            if (l1 == l2) {
                s += sumBetweenNode(lca, d);
            } else if (l1 != lca) {
                s += sumBetweenNode(l1, d);
            } else if (l2 != lca) {
                s += sumBetweenNode(l2, d);
            }
            solution[i] = s;
        }
        return solution;
    }
}

class Pair {
    public int first;
    public int second;

    public Pair(int first, int second) {
        this.first = first;
        this.second = second;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3553_minimum_weighted_subgraph_with_the_required_paths_ii/java/Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach1Test.java)
- [`Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3553_minimum_weighted_subgraph_with_the_required_paths_ii/java/Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach2Test.java)
- [`Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3553_minimum_weighted_subgraph_with_the_required_paths_ii/java/Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
