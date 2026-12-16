<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2846 — Minimum Edge Weight Equilibrium Queries in a Tree

### *Trees & Tries · Array, Dynamic Programming, Bit Manipulation, Tree, Depth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2846** | 🔴 Hard | Array, Dynamic Programming, Bit Manipulation, Tree, Depth-First Search | [`Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach1.java`](./Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach1.java) · [`Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach2.java`](./Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-edge-weight-equilibrium-queries-in-a-tree/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an undirected tree with `n` nodes labeled from `0` to `n - 1`. You are given the integer `n` and a 2D integer array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i, w_i]` indicates that there is an edge between nodes `u_i` and `v_i` with weight `w_i` in the tree.

You are also given a 2D integer array `queries` of length `m`, where `queries[i] = [a_i, b_i]`. For each query, find the **minimum number of operations** required to make the weight of every edge on the path from `a_i` to `b_i` equal. In one operation, you can choose any edge of the tree and change its weight to any value.

**Note** that:

  * Queries are **independent** of each other, meaning that the tree returns to its **initial state** on each new query.
  * The path from `a_i` to `b_i` is a sequence of **distinct** nodes starting with node `a_i` and ending with node `b_i` such that every two adjacent nodes in the sequence share an edge in the tree.



Return _an array_`answer` _of length_`m` _where_ `answer[i]` _is the answer to the_ `i^th` _query._

**Example 1:**

![](./images/lc_2846_minimum_edge_weight_equilibrium_queries_in_a_tree_img1.png)
    
    
    **Input:** n = 7, edges = [[0,1,1],[1,2,1],[2,3,1],[3,4,2],[4,5,2],[5,6,2]], queries = [[0,3],[3,6],[2,6],[0,6]]
    **Output:** [0,0,1,3]
    **Explanation:** In the first query, all the edges in the path from 0 to 3 have a weight of 1. Hence, the answer is 0.
    In the second query, all the edges in the path from 3 to 6 have a weight of 2. Hence, the answer is 0.
    In the third query, we change the weight of edge [2,3] to 2. After this operation, all the edges in the path from 2 to 6 have a weight of 2. Hence, the answer is 1.
    In the fourth query, we change the weights of edges [0,1], [1,2] and [2,3] to 2. After these operations, all the edges in the path from 0 to 6 have a weight of 2. Hence, the answer is 3.
    For each queries[i], it can be shown that answer[i] is the minimum number of operations needed to equalize all the edge weights in the path from a_i to b_i.
    

**Example 2:**

![](./images/lc_2846_minimum_edge_weight_equilibrium_queries_in_a_tree_img2.png)
    
    
    **Input:** n = 8, edges = [[1,2,6],[1,3,4],[2,4,6],[2,5,3],[3,6,6],[3,0,8],[7,0,2]], queries = [[4,6],[0,4],[6,5],[7,4]]
    **Output:** [1,2,2,3]
    **Explanation:** In the first query, we change the weight of edge [1,3] to 6. After this operation, all the edges in the path from 4 to 6 have a weight of 6. Hence, the answer is 1.
    In the second query, we change the weight of edges [0,3] and [3,1] to 6. After these operations, all the edges in the path from 0 to 4 have a weight of 6. Hence, the answer is 2.
    In the third query, we change the weight of edges [1,3] and [5,2] to 6. After these operations, all the edges in the path from 6 to 5 have a weight of 6. Hence, the answer is 2.
    In the fourth query, we change the weights of edges [0,7], [0,3] and [1,3] to 6. After these operations, all the edges in the path from 7 to 4 have a weight of 6. Hence, the answer is 3.
    For each queries[i], it can be shown that answer[i] is the minimum number of operations needed to equalize all the edge weights in the path from a_i to b_i.
    

**Constraints:**

  * `1 <= n <= 10^4`
  * `edges.length == n - 1`
  * `edges[i].length == 3`
  * `0 <= u_i, v_i < n`
  * `1 <= w_i <= 26`
  * The input is generated such that `edges` represents a valid tree.
  * `1 <= queries.length == m <= 2 * 10^4`
  * `queries[i].length == 2`
  * `0 <= a_i, b_i < n`

---

## ☕ Java Solutions

### 💡 Approach 1: Binary Lifting + LCA + Prefix || With prerequisite problem + Hint — [`Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach1.java`](./Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach1.java)

#### 📝 Explanation

**Prerequisites**

1. Binary lifting
2. LCA using Binary Lifting
3. solve this first :
        https://cses.fi/problemset/task/1135
        its solutions for reference :
            https://cses.fi/paste/f18ebcbb55426d0e10ba2a6/
**Now this problem is easy**

**Intuition / Hint**

can we somehow know what is the most frequent element on path `u->v`?
Look at constraints : $w<=26$ => can we use prefix sum from root to each node for frequencies

**Approach**

To minimize the number of operations required to make all edge weights on a path equal, we should identify the **most frequent edge weight** currently on that path. We then change all the remaining edges to match this most frequent weight. Because the maximum edge weight is small $(w <= 26)$, we can easily **track the frequencies** of all possible weights from the root to every node using a prefix sum array.
1. **Tree Preprocessing (DFS):** Root the tree arbitrarily at node 0. Traverse the tree using DFS to compute the `depth` of each node. Simultaneously, build a prefix frequency array `f[u][w]` that stores the count of edges with weight `w` on the path from the root to node `u`.
2. **Binary Lifting:** Precompute an `up` table where `up[i][j]` stores the $2^jth$ ancestor of node `i`. This allows us to find the Lowest Common Ancestor (LCA) of any two nodes in $O(\log N)$ time.
3. **Answering Queries:** For any query `(u, v)`:
   * Find their Lowest Common Ancestor: `l = lca(u, v)`.
   * The total length of the path (total edges) is given by: `dist = depth[u] + depth[v] - 2 * depth[l]`.
   * The frequency of any specific weight `w` on the path between `u` and `v` can be found using our prefix sums: `freq(w) = f[u][w] + f[v][w] - 2 * f[l][w]`.
   * Iterate through all possible weights (1 to 26) to find the maximum frequency (`maxi`).
   * The minimum operations required for the query is simply the total path distance minus the frequency of the most common element: `dist - maxi`.

**Complexity**

- **Time complexity:**
  - **Preprocessing:** $O(N \log N + N \times 26)$ to build the binary lifting table and the prefix sum frequencies.
  - **Queries:** $O(M \times (\log N + 26))$ where $M$ is the number of queries. For each query, finding the LCA takes $O(\log N)$ and checking all weights takes $O(26)$.
  - **Total Time Complexity:** $O((N + M) \log N)$

- **Space complexity:**
  - **Binary Lifting Table (`up`):** $O(N \log N)$
  - **Frequency Array (`f`):** $O(N \times 26)$
  - **Total Space Complexity:** $O(N \log N)$

_Explanation source: [original post](https://leetcode.com/problems/minimum-edge-weight-equilibrium-queries-in-a-tree/solutions/8332431/)_

```java
import java.util.*;

public class Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach1 {
    int maxbits;
    int[][] up;
    int[] depth;
    int[][] f;
    List<int[]>[] adj;

    private void dfs(int u, int p) {
        up[u][0] = p;
        for (int[] edge : adj[u]) {
            int nb = edge[0];
            int w = edge[1];
            if (nb == p) continue;
            
            depth[nb] = depth[u] + 1;
            
            // Fast array copy for frequency tracking
            System.arraycopy(f[u], 0, f[nb], 0, 27);
            f[nb][w]++;
            
            dfs(nb, u);
        }
    }

    private int getKthAncestor(int node, int k) {
        for (int j = 0; j < maxbits; j++) {
            if (((k >> j) & 1) == 1) {
                node = up[node][j];
            }
        }
        return node;
    }

    private int getLca(int u, int v) {
        if (depth[u] > depth[v]) u = getKthAncestor(u, depth[u] - depth[v]);
        else if (depth[v] > depth[u]) v = getKthAncestor(v, depth[v] - depth[u]);

        if (u == v) return u;

        for (int j = maxbits - 1; j >= 0; j--) {
            if (up[u][j] != up[v][j]) {
                u = up[u][j];
                v = up[v][j];
            }
        }
        return up[u][0];
    }

    public int[] minOperationsQueries(int n, int[][] edges, int[][] queries) {
        maxbits = (int) (Math.log(n) / Math.log(2)) + 2;
        up = new int[n][maxbits];
        depth = new int[n];
        f = new int[n][27];
        
        adj = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }
        for (int[] e : edges) {
            adj[e[0]].add(new int[]{e[1], e[2]});
            adj[e[1]].add(new int[]{e[0], e[2]});
        }

        dfs(0, 0);

        // Build binary lifting table
        for (int j = 1; j < maxbits; j++) {
            for (int i = 0; i < n; i++) {
                up[i][j] = up[up[i][j-1]][j-1];
            }
        }

        int m = queries.length;
        int[] ans = new int[m];
        
        for (int i = 0; i < m; i++) {
            int u = queries[i][0];
            int v = queries[i][1];
            
            int lcaNode = getLca(u, v);
            int dist = depth[u] + depth[v] - 2 * depth[lcaNode];
            
            int maxFreq = 0;
            for (int w = 0; w < 27; w++) {
                int freq = f[u][w] + f[v][w] - 2 * f[lcaNode][w];
                if (freq > maxFreq) {
                    maxFreq = freq;
                }
            }
            ans[i] = dist - maxFreq;
        }
        
        return ans;
    }
}
```

### 💡 Approach 2:     Binary Lifting + Prefix Frequency Count | O((N + Q) log N) — [`Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach2.java`](./Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The tree contains weighted edges where each weight is between 1 and 26. For every query (u, v), we need the minimum number of edge weight changes so that all edges on the path from u to v have the same weight.

The key observation is that if a weight appears most frequently on the path, we can keep all those edges unchanged and change every other edge to that weight.

So, if:

* pathLength = total number of edges on the path
* maxFrequency = maximum occurrence of any weight on that path

Then the answer is:

\text{pathLength} - \text{maxFrequency}

The challenge is efficiently finding the frequency of each weight on the path for many queries.

To achieve this:

1. Perform a DFS from the root.
2. For every node, store a prefix frequency array freq[node][w], where freq[node][w] represents how many edges of weight w appear on the path from the root to that node.
3. Build a Binary Lifting table to answer Lowest Common Ancestor (LCA) queries in O(log n).
4. For each query:
    * Find the LCA of the two nodes.
    * Compute the frequency of every weight on the path using:
    * frequency(w) =

freq[u][w] + freq[v][w] - 2 * freq[lca][w]

5. The total number of edges on the path is the sum of these frequencies. The minimum operations required are:
 totalEdges - maximumFrequency
Since there are only 26 possible edge weights, checking all weights for every query is very efficient.

**Approach**

<!-- Describe your approach to solving the problem. -->

1. Build the adjacency list of the tree.
2. Run DFS from node 0 to compute:
    * node depths,
    * Binary Lifting parent (up[node][0]),
    * prefix frequency array for each node.
3. Build the Binary Lifting table.
4. For every query:
    * Find the LCA.
    * Calculate the frequency of each weight on the path.
    * Compute:
        * total edges,
        * maximum frequency,
        * answer = total edges − maximum frequency.
5. Return all answers.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

* DFS: O(n × 26)
* Binary Lifting preprocessing: O(n log n)
* Each LCA query: O(log n)
* Frequency computation per query: O(26)

Overall:

\boxed{O(n \log n + q(\log n + 26))}

Since 26 is a constant:

\boxed{O(n \log n + q \log n)}

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
* Adjacency list: O(n)
* Binary Lifting table: O(n log n)
* Frequency array: O(26n) = O(n)
* Depth and visited arrays: O(n)

Overall:

\boxed{O(n \log n)}

_Explanation source: [original post](https://leetcode.com/problems/minimum-edge-weight-equilibrium-queries-in-a-tree/solutions/8389001/)_

```java
import java.util.*;

public class Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach2 {
    int col;
    int row;
    int[][] up;
    boolean[] vis;
      int[][] fre;
      int[] depth;
        List<List<int[]>> adj;
      public void dfs(int node,int par){
        vis[node]=true;
        up[node][0]=par;
        
       
        for(int[] nev:adj.get(node)){
           
            int v=nev[0];
            int w=nev[1];
            if(v==par) continue;
            depth[v]=depth[node]+1;
          
            
            if(!vis[v]){
                  fre[v][w]++;
                 for(int i=0;i<27;i++)
            fre[v][i]+=fre[node][i];

                dfs(v,node);
            }

        


        }
      }
      public int getLCA(int a,int b){
        //a lways depth a big
        if(depth[a]<depth[b]){
            int t=a;
            a=b;
            b=t;
        }
        int k=depth[a]-depth[b];
        // k step up
        for(int j=0;j<col;j++){
            if((k &(1<<j))!=0){
                //set jth bit
                a=up[a][j]; //uper ja rha hu
            }
        }
        if(a==b) return a;
        // now find lca
        for(int j=col-1;j>=0;j--){
            if(up[a][j]!=up[b][j]){
                // tab tk upper jao efficinty
                a=up[a][j];
                b=up[b][j];
            }
        }
        return up[a][0];

      }
    public int[] minOperationsQueries(int n, int[][] edges, int[][] queries) {
// getLCA build binary liffing algo
this.row=n;
this.col=(int)(Math.log(n)/Math.log(2))+1;
up=new int[row][col];
for(int[] r:up) Arrays.fill(r,-1);
depth=new int[n];

 




          fre= new int[n][27];
       // root node has no wei
       for(int i=0;i<27;i++) fre[0][i]=0;

         adj=new ArrayList<>();
       for(int i=0;i<n;i++) adj.add(new ArrayList<>());
       for(int[] e:edges){
        int u=e[0];
        int v=e[1];
        int w=e[2];
        adj.get(u).add(new int[]{v,w});
        adj.get(v).add(new int[]{u,w});
       }
       vis =new boolean[n];
      
       dfs(0,-1);

     for(int j=1;j<col;j++){
        for(int node=0;node<n;node++){
          if(up[node][j-1]!=-1)  up[node][j]=up[up[node][j-1]][j-1];
        }
     }

        
       int m=queries.length;
       int[] ans=new int[m];

       for(int i=0;i<m;i++){
        int a=queries[i][0];
        int b=queries[i][1];
        // frq b/w a to b
       
        int max=Integer.MIN_VALUE;
        int sum=0;
        for(int j=0;j<27;j++){
            int freq=fre[a][j]+fre[b][j]-2*fre[getLCA(a,b)][j];
            sum+=freq;
            max=Math.max(max,freq);

            
        }
        ans[i]=sum-max;
      


       }
       return ans;



        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2846_minimum_edge_weight_equilibrium_queries_in_a_tree/java/Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach1Test.java)
- [`Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2846_minimum_edge_weight_equilibrium_queries_in_a_tree/java/Solution2846_MinimumEdgeWeightEquilibriumQueriesInATree_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
