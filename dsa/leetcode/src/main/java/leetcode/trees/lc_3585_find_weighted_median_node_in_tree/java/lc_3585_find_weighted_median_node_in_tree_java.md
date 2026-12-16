<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3585 — Find Weighted Median Node in Tree

### *Trees & Tries · Array, Binary Search, Dynamic Programming, Bit Manipulation, Tree, Depth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3585** | 🔴 Hard | Array, Binary Search, Dynamic Programming, Bit Manipulation, Tree, Depth-First Search | [`Solution3585_FindWeightedMedianNodeInTree_Approach1.java`](./Solution3585_FindWeightedMedianNodeInTree_Approach1.java) · [`Solution3585_FindWeightedMedianNodeInTree_Approach2.java`](./Solution3585_FindWeightedMedianNodeInTree_Approach2.java) · [`Solution3585_FindWeightedMedianNodeInTree_Approach3.java`](./Solution3585_FindWeightedMedianNodeInTree_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-weighted-median-node-in-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` and an **undirected, weighted** tree rooted at node 0 with `n` nodes numbered from 0 to `n - 1`. This is represented by a 2D array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i, w_i]` indicates an edge from node `u_i` to `v_i` with weight `w_i`.

The **weighted median node** is defined as the **first** node `x` on the path from `u_i` to `v_i` such that the sum of edge weights from `u_i` to `x` is **greater than or equal to half** of the total path weight.

You are given a 2D integer array `queries`. For each `queries[j] = [u_j, v_j]`, determine the weighted median node along the path from `u_j` to `v_j`.

Return an array `ans`, where `ans[j]` is the node index of the weighted median for `queries[j]`.

**Example 1:**

**Input:** n = 2, edges = [[0,1,7]], queries = [[1,0],[0,1]]

**Output:** [0,1]

**Explanation:**

![](./images/lc_3585_find_weighted_median_node_in_tree_img1.png)

Query | Path | Edge  
Weights | Total  
Path  
Weight | Half | Explanation | Answer  
---|---|---|---|---|---|---  
`[1, 0]` | `1 → 0` | `[7]` | 7 | 3.5 | Sum from `1 → 0 = 7 >= 3.5`, median is node 0. | 0  
`[0, 1]` | `0 → 1` | `[7]` | 7 | 3.5 | Sum from `0 → 1 = 7 >= 3.5`, median is node 1. | 1  
  
**Example 2:**

**Input:** n = 3, edges = [[0,1,2],[2,0,4]], queries = [[0,1],[2,0],[1,2]]

**Output:** [1,0,2]

**E****xplanation:**

![](./images/lc_3585_find_weighted_median_node_in_tree_img2.png)

Query | Path | Edge  
Weights | Total  
Path  
Weight | Half | Explanation | Answer  
---|---|---|---|---|---|---  
`[0, 1]` | `0 → 1` | `[2]` | 2 | 1 | Sum from `0 → 1 = 2 >= 1`, median is node 1. | 1  
`[2, 0]` | `2 → 0` | `[4]` | 4 | 2 | Sum from `2 → 0 = 4 >= 2`, median is node 0. | 0  
`[1, 2]` | `1 → 0 → 2` | `[2, 4]` | 6 | 3 | Sum from `1 → 0 = 2 < 3`.  
Sum from `1 → 2 = 2 + 4 = 6 >= 3`, median is node 2. | 2  
  
**Example 3:**

**Input:** n = 5, edges = [[0,1,2],[0,2,5],[1,3,1],[2,4,3]], queries = [[3,4],[1,2]]

**Output:** [2,2]

**Explanation:**

![](./images/lc_3585_find_weighted_median_node_in_tree_img3.png)

Query | Path | Edge  
Weights | Total  
Path  
Weight | Half | Explanation | Answer  
---|---|---|---|---|---|---  
`[3, 4]` | `3 → 1 → 0 → 2 → 4` | `[1, 2, 5, 3]` | 11 | 5.5 | Sum from `3 → 1 = 1 < 5.5`.  
Sum from `3 → 0 = 1 + 2 = 3 < 5.5`.  
Sum from `3 → 2 = 1 + 2 + 5 = 8 >= 5.5`, median is node 2. | 2  
`[1, 2]` | `1 → 0 → 2` | `[2, 5]` | 7 | 3.5 |  Sum from `1 → 0 = 2 < 3.5`.  
Sum from `1 → 2 = 2 + 5 = 7 >= 3.5`, median is node 2. | 2  
  
**Constraints:**

  * `2 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i] == [u_i, v_i, w_i]`
  * `0 <= u_i, v_i < n`
  * `1 <= w_i <= 10^9`
  * `1 <= queries.length <= 10^5`
  * `queries[j] == [u_j, v_j]`
  * `0 <= u_j, v_j < n`
  * The input is generated such that `edges` represents a valid tree.

---

## ☕ Java Solutions

### 💡 Approach 1: 100% Beats | (C, C++, Python, Java, JS, Go, Swift, PHP) | Easy Sorting — [`Solution3585_FindWeightedMedianNodeInTree_Approach1.java`](./Solution3585_FindWeightedMedianNodeInTree_Approach1.java)

#### 📝 Explanation

**Intuition**

We want to find the weighted median node along the unique tree path between two nodes `u` and `v`. Any path in a tree splits cleanly at `lca = LCA(u, v)` into two directed segments: `u -> lca` and `lca -> v`. Using a single rooted DFS from node `0`, we can precompute `depth[x]` and `costs[x]` (path weight from root `0` to `x`), allowing us to compute the total path weight in $O(1)$ as `costs[u] + costs[v] - 2 * costs[lca]` and jump to any ancestor in $O(\log n)$ using binary lifting.

**Approach**

1. Build an undirected weighted adjacency list of size `n` and root the tree at node `0`.
2. Compute `depth[node]`, `costs[node]`, and immediate parent `parent[node][0]`, then fill the binary lifting table `parent[node][j]` for powers of two up to `LOG = 18` ($2^{17} > 10^5$).
3. For each query `(u, v)`:
   - Find `lca = findLCA(u, v)` and `totalCost = costs[u] + costs[v] - 2 * costs[lca]`.
   - If `costs[u] == costs[v]`, return `lca`.
   - Otherwise, binary search over ancestor steps `mid` from `0` to `depth[endpoint] - depth[lca]` (using `getKthAncestor`) and compare `2 * dist` against `totalCost` using 64-bit integers to avoid floating-point rounding and overflow.

**Complexity**

- Time complexity: <!-- Add your time complexity here, e.g. $$O(n \log n + q \log^2 n)$$ -->

- Space complexity: <!-- Add your space complexity here, e.g. $$O(n \log n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-weighted-median-node-in-tree/solutions/8618076/)_

```java
import java.util.*;

public class Solution3585_FindWeightedMedianNodeInTree_Approach1 {
    private static final int LOG = 18;
    private List<int[]>[] tree;
    private int[][] parent;
    private long[] costs;
    private int[] depth;

    private void dfs(int node, int par, long curCost, int dep) {
        parent[node][0] = par;
        costs[node] = curCost;
        depth[node] = dep;
        for (int[] edge : tree[node]) {
            int adj = edge[0], cost = edge[1];
            if (adj != par) {
                dfs(adj, node, curCost + cost, dep + 1);
            }
        }
    }

    private int findLCA(int u, int v) {
        if (depth[u] < depth[v]) {
            int temp = u; u = v; v = temp;
        }
        int diff = depth[u] - depth[v];
        for (int k = 0; k < LOG; k++) {
            if ((diff & (1 << k)) != 0) {
                u = parent[u][k];
            }
        }
        if (u == v) return u;
        for (int k = LOG - 1; k >= 0; k--) {
            if (parent[u][k] != parent[v][k]) {
                u = parent[u][k];
                v = parent[v][k];
            }
        }
        return parent[u][0];
    }

    private int getKthAncestor(int node, int k) {
        for (int j = 0; j < LOG; j++) {
            if ((k & (1 << j)) != 0) {
                node = parent[node][j];
                if (node == -1) break;
            }
        }
        return node;
    }

    private int findBetween(int u, int lca, long totalCost, boolean less) {
        int low = 0, high = depth[u] - depth[lca];
        int ans = u;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int x = getKthAncestor(u, mid);
            long dist = costs[u] - costs[x];
            if (!less) {
                if (2 * dist >= totalCost) {
                    ans = x;
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            } else {
                if (2 * dist <= totalCost) {
                    ans = x;
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }
        return ans;
    }

    @SuppressWarnings("unchecked")
    public int[] findMedian(int n, int[][] edges, int[][] queries) {
        tree = new ArrayList[n];
        for (int i = 0; i < n; i++) tree[i] = new ArrayList<>();
        for (int[] e : edges) {
            tree[e[0]].add(new int[]{e[1], e[2]});
            tree[e[1]].add(new int[]{e[0], e[2]});
        }

        parent = new int[n][LOG];
        for (int[] row : parent) Arrays.fill(row, -1);
        costs = new long[n];
        depth = new int[n];

        dfs(0, -1, 0L, 0);

        for (int j = 1; j < LOG; j++) {
            for (int i = 0; i < n; i++) {
                int curPar = parent[i][j - 1];
                if (curPar != -1) {
                    parent[i][j] = parent[curPar][j - 1];
                }
            }
        }

        int[] ans = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int u = queries[q][0], v = queries[q][1];
            int lca = findLCA(u, v);
            long totalCost = costs[u] + costs[v] - 2 * costs[lca];

            if (costs[u] == costs[v]) {
                ans[q] = lca;
            } else if (costs[u] > costs[v]) {
                ans[q] = findBetween(u, lca, totalCost, false);
            } else {
                ans[q] = findBetween(v, lca, totalCost, true);
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: JAVA || Binary Lifting || Binary Search On Path || Kth Parent — [`Solution3585_FindWeightedMedianNodeInTree_Approach2.java`](./Solution3585_FindWeightedMedianNodeInTree_Approach2.java)

```java
import java.util.*;

public class Solution3585_FindWeightedMedianNodeInTree_Approach2 {
    List<int[]>[] adj;
    long[] depth;
    long[] dist;
    int LOG = 20;
    int[][] up;

    public int[] findMedian(int n, int[][] edges, int[][] queries) {
        adj = new ArrayList[n + 1];
        depth = new long[n + 1];
        dist = new long[n + 1];
        up = new int[n + 1][LOG];
        for (int i = 0; i <= n; i++)
            adj[i] = new ArrayList<>();

        for (int[] e : edges) {
            int u = e[0] + 1;
            int v = e[1] + 1;
            int w = e[2];
            adj[u].add(new int[] {v, w});
            adj[v].add(new int[] {u, w});
        }

        depth[1] = 1;
        dfs(1, 0);

        for (int j = 1; j < LOG; j++) {
            for (int i = 1; i <= n; i++) {
                int p = up[i][j - 1];
                up[i][j] = (p != 0) ? up[p][j - 1] : 0;
            }
        }

        int q = queries.length;
        int[] ans = new int[q];
        for (int i = 0; i < q; i++) {
            int u = queries[i][0] + 1;
            int v = queries[i][1] + 1;
            int lca = LCA(u, v);

            long totalW = dist[u] + dist[v] - 2 * dist[lca];
            long tar = (totalW + 1) / 2;
            long len = depth[u] + depth[v] - 2 * depth[lca];

            long low = 0, high = len;
            int x = v;

            while (low <= high) {
                long mid = (low + high) / 2;
                int mNode = getMNode(u, v, (int) mid, lca);
                if (mNode == -1) break; 

                long weight = dist[u] + dist[mNode] - 2 * dist[LCA(u, mNode)];
                if (weight >= tar) {
                    x = mNode;
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }

            ans[i] = x - 1;
        }
        return ans;
    }

    void dfs(int node, int par) {
        up[node][0] = par;
        for (int[] e : adj[node]) {
            int nxt = e[0];
            int w = e[1];
            if (nxt != par) {
                depth[nxt] = depth[node] + 1;
                dist[nxt] = dist[node] + w;
                dfs(nxt, node);
            }
        }
    }

    int lift(int node, int k) {
        for (int j = LOG - 1; j >= 0; j--) {
            if (((k >> j) & 1) == 1) {
                node = up[node][j];
                if (node == 0) return -1; 
            }
        }
        return node;
    }

    int LCA(int u, int v) {
        if (depth[u] < depth[v]) {
            int tmp = u;
            u = v;
            v = tmp;
        }
        int diff = (int)(depth[u] - depth[v]);
        u = lift(u, diff);
        if (u == v) return u;
        for (int j = LOG - 1; j >= 0; j--) {
            if (up[u][j] != 0 && up[u][j] != up[v][j]) {
                u = up[u][j];
                v = up[v][j];
            }
        }
        return up[u][0];
    }

    int getMNode(int u, int v, int k, int lca) {
        int distU = (int)(depth[u] - depth[lca]);
        if (k <= distU) {
            return lift(u, k);
        } else {
            int distV = (int)(depth[v] - depth[lca]);
            int rem = distV - (k - distU);
            if (rem < 0) return -1; 
            return lift(v, rem);
        }
    }
}
```

### 💡 Approach 3: JAVA | LCA + Binary Search (Prefix Sum + Binary Lifting) — [`Solution3585_FindWeightedMedianNodeInTree_Approach3.java`](./Solution3585_FindWeightedMedianNodeInTree_Approach3.java)

#### 📝 Explanation

**Preprocessing**

    1. Convert input edge format to 1-based indexing.(up to you, change solution accordingly)
    2. Build an adjacency list.
    3. Run BFS from node 1 to compute:
        pref[i]: the prefix sum from root (node 1) to node i.
    4. Run DFS to:
        Compute depth of each node.
        Precompute the 2^i-th ancestors using Binary Lifting (for LCA & jumping up the tree).

**LCA Computation**

    For each query, compute the Lowest Common Ancestor (LCA) of u and v using binary lifting.

**Finding Median**

    1. Calculate the total path weight from u to v.
        -> pref[u] + pref[v] - 2 * pref[lca(u, v)];
    2. We try to find the first node from u to lca where prefix weight becomes ≥ half of total.
    3. If not found, search in the second half from lca to v.
           -> Remember to carry the prev_sum we have in the left side of the tree i.e from u to lca(u, v) which is equal to pref[u] - pref[lca(u, v)];

**Binary Search on Path**

    /*
        1
       / \
      2   3
     /   / \
    4   5   6
           /
          7
    */
    1. Use binary search to walk upwards from u and from v, using find_kth_parent.
    2. Use indexing low = 0, high = depth[u] - depth[lca(u, v)] for left side of tree.
    3. Use indexing low = 0, high = depth[v] - depth[lca(u, v)] for right side of tree.
    4. we jump mid amount upwards from u or v and then using pref sum array we decide the next move.
    5. Let u = 4 and v = 3, left part = 4, 2, 1 & right part = 3, 1
**Complexity**

- Time complexity:
        O(nlogn + qlogn)
- Space complexity:
        O(nlogn)

_Explanation source: [original post](https://leetcode.com/problems/find-weighted-median-node-in-tree/solutions/6846346/)_

```java
import java.util.*;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
public class Solution3585_FindWeightedMedianNodeInTree_Approach3 {
    static class Pair {
        int node;
        long weight;
        public Pair(int node, long weight) {
            this.node = node;
            this.weight = weight;
        }
        @Override
        public String toString() {
            return "(" + node + " " + weight + ")";
        }
    }
    private ArrayList<ArrayList<Pair >> adj;
    private long pref[];
    private int dp[][];
    private int depth[];
    public int[] findMedian(int n, int[][] edges, int[][] queries) {
        adj = new ArrayList<>();
        for (int i = 0; i <= n + 1; i++)
            adj.add(new ArrayList<>());
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1], w = edge[2];
            u++;
            v++;
            adj.get(u).add(new Pair(v, w * 1L));
            adj.get(v).add(new Pair(u, w * 1L));
        }
        Build_pref(n);
        dp = new int[n + 1][19];
        depth = new int[n + 1];
        dfs(1, 0);
        int res[] = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int u = queries[i][0] + 1, v = queries[i][1] + 1;
            if (u == v) {
                res[i] = u - 1;
                continue;
            }
            int lca = lca(u, v);
            long total_sum = pref[u] + pref[v] - 2 * pref[lca];

            /* u, . , . , lca, . . . , v */
            /* first check from u to lca if there exist some node */
            /* next check from lca to v */

            int check_left = check_left(u, lca, total_sum);
            if (check_left != -1)
                res[i] = check_left - 1;
            else
                res[i] = check_right(v, lca, total_sum, pref[u] - pref[lca]) - 1;
        }
        return res;
    }
    private int check_left(int u, int lca, long total) {
        int low = 0, high = depth[u] - depth[lca], ans = -1;
        double req = (double)(total * 1.0 / 2 * 1.0);
        while (low <= high) {
            int mid = low + (high - low) / 2;
            long sum = pref[u] - pref[find_kth_parent(u, mid)];
            if (sum >= req) {
                ans = find_kth_parent(u, mid);
                high = mid - 1;
            } else
                low = mid + 1;
        }
        return ans;
    }
    private int check_right(int v, int lca, long total, long prev_sum) {
        int low = 0, high = depth[v] - depth[lca], ans = -1;
        double req = (double)(total * 1.0 / 2 * 1.0);
        while (low <= high) {
            int mid = low + (high - low) / 2;
            long sum = prev_sum + pref[find_kth_parent(v, mid)] - pref[lca];
            if (sum >= req) {
                ans = find_kth_parent(v, mid);
                low = mid + 1;
            } else
                high = mid - 1;
        }
        return ans;
    }
    private int lca(int u, int v) {
        if (depth[u] > depth[v]) {
            int temp = u;
            u = v;
            v = temp;
        }
        int diff = depth[v] - depth[u];
        v = find_kth_parent(v, diff);
        if (u == v)
            return u;
        for (int i = 18; i >= 0; i--) {
            if (dp[u][i] != dp[v][i]) {
                u = dp[u][i];
                v = dp[v][i];
            }
        }
        return dp[u][0];
    }
    private int find_kth_parent(int u, int k) {
        int count = 0;
        while (k > 0) {
            if (k % 2 == 1)
                u = dp[u][count];
            count++;
            k >>= 1;
        }
        return u;
    }
    private void dfs(int u, int par) {
        dp[u][0] = par;
        for (int i = 1; i <= 18; i++)
            dp[u][i] = dp[dp[u][i - 1]][i - 1];
        for (int i = 0; i < adj.get(u).size(); i++) {
            int v = adj.get(u).get(i).node;
            if (v != par) {
                depth[v] = 1 + depth[u];
                dfs(v, u);
            }
        }
    }
    private void Build_pref(int n) {
        pref = new long[n + 1];
        int vis[] = new int[n + 1];
        pref[1] = 0;
        Queue<Integer> q = new LinkedList<>();
        q.offer(1);
        vis[1] = 1;
        while (q.size() > 0) {
            int curr_node = q.peek();
            q.poll();
            for (int i = 0; i < adj.get(curr_node).size(); i++) {
                int child_node = adj.get(curr_node).get(i).node;
                long child_dist = adj.get(curr_node).get(i).weight;
                if (vis[child_node] == 0) {
                    vis[child_node] = 1;
                    pref[child_node] = pref[curr_node] + child_dist;
                    q.offer(child_node);
                }
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3585_FindWeightedMedianNodeInTree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3585_find_weighted_median_node_in_tree/java/Solution3585_FindWeightedMedianNodeInTree_Approach1Test.java)
- [`Solution3585_FindWeightedMedianNodeInTree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3585_find_weighted_median_node_in_tree/java/Solution3585_FindWeightedMedianNodeInTree_Approach2Test.java)
- [`Solution3585_FindWeightedMedianNodeInTree_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_3585_find_weighted_median_node_in_tree/java/Solution3585_FindWeightedMedianNodeInTree_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
