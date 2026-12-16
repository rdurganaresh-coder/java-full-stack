<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3543 — Maximum Weighted K-Edge Path

### *Dynamic Programming · Hash Table, Dynamic Programming, Graph Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3543** | 🟡 Medium | Hash Table, Dynamic Programming, Graph Theory | [`Solution3543_MaximumWeightedKEdgePath_Approach1.java`](./Solution3543_MaximumWeightedKEdgePath_Approach1.java) · [`Solution3543_MaximumWeightedKEdgePath_Approach2.java`](./Solution3543_MaximumWeightedKEdgePath_Approach2.java) · [`Solution3543_MaximumWeightedKEdgePath_Approach3.java`](./Solution3543_MaximumWeightedKEdgePath_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-weighted-k-edge-path/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer `n` and a **Directed Acyclic Graph (DAG)** with `n` nodes labeled from 0 to `n - 1`. This is represented by a 2D array `edges`, where `edges[i] = [u_i, v_i, w_i]` indicates a directed edge from node `u_i` to `v_i` with weight `w_i`.

You are also given two integers, `k` and `t`.

Your task is to determine the **maximum** possible sum of edge weights for any path in the graph such that:

  * The path contains **exactly** `k` edges.
  * The total sum of edge weights in the path is **strictly** less than `t`.



Return the **maximum** possible sum of weights for such a path. If no such path exists, return `-1`.

**Example 1:**

**Input:** n = 3, edges = [[0,1,1],[1,2,2]], k = 2, t = 4

**Output:** 3

**Explanation:**

![](./images/lc_3543_maximum_weighted_k_edge_path_img1.png)

  * The only path with `k = 2` edges is `0 -> 1 -> 2` with weight `1 + 2 = 3 < t`.
  * Thus, the maximum possible sum of weights less than `t` is 3.



**Example 2:**

**Input:** n = 3, edges = [[0,1,2],[0,2,3]], k = 1, t = 3

**Output:** 2

**Explanation:**

![](./images/lc_3543_maximum_weighted_k_edge_path_img2.png)

  * There are two paths with `k = 1` edge: 
    * `0 -> 1` with weight `2 < t`.
    * `0 -> 2` with weight `3 = t`, which is not strictly less than `t`.
  * Thus, the maximum possible sum of weights less than `t` is 2.



**Example 3:**

**Input:** n = 3, edges = [[0,1,6],[1,2,8]], k = 1, t = 6

**Output:** -1

**Explanation:**

![](./images/lc_3543_maximum_weighted_k_edge_path_img3.png)

  * There are two paths with k = 1 edge: 
    * `0 -> 1` with weight `6 = t`, which is not strictly less than `t`.
    * `1 -> 2` with weight `8 > t`, which is not strictly less than `t`.
  * Since there is no path with sum of weights strictly less than `t`, the answer is -1.



**Constraints:**

  * `1 <= n <= 300`
  * `0 <= edges.length <= 300`
  * `edges[i] = [u_i, v_i, w_i]`
  * `0 <= u_i, v_i < n`
  * `u_i != v_i`
  * `1 <= w_i <= 10`
  * `0 <= k <= 300`
  * `1 <= t <= 600`
  * The input graph is **guaranteed** to be a **DAG**.
  * There are no duplicate edges.

---

## ☕ Java Solutions

### 💡 Approach 1: DP || Tabulation — [`Solution3543_MaximumWeightedKEdgePath_Approach1.java`](./Solution3543_MaximumWeightedKEdgePath_Approach1.java)

#### 📝 Explanation

**Intuition**

- Brute force:
    - from every node, perform a BFS up to depth k, exploring all of its neighbors.
    - Then loop again to check the maximum sum for every node with depth k.
- Complexity of this would be exponential, so optimise via dynamic progamming.

**Approach**

- DP State:
    - dp[u][e] =  **set** of all possible total weights (< t) to reach node `u` using exactly `e` edges

- Base Case:
    - `dp[u][0] = {0} `
    - The weight to reach `u` using 0 edges is 0.

- Transitions:
    - For each number of edges used so far from `[0, k - 1]`:
        -  For each node `u`:
            - For each outgoing edge `u → v` with weight `wt`:
                -  For each weight `w` in `dp[u][e]` (i.e., reaching u with e edges and weight w):
                    - Compute `new_w = w + wt`
                    - If `new_w < t`, insert `new_w` into `dp[v][e + 1]`

                    - Thus, to reach `v` with `e + 1` edges, we must come from `u` with `e` edges and add the weight of the new edge.

- Result:
    - Iterate over all nodes u and take the maximum weight in `dp[u][k]` (i.e., total weights of paths that end at any node using exactly k edges).

**Complexity**

- Time complexity: $$O(n * k * w * m)$$

- Space complexity: $$O(n * k * w)$$

`m -> no.of edges,     w -> unique weights`
`k -> depth, n -> nodes`

_Explanation source: [original post](https://leetcode.com/problems/maximum-weighted-k-edge-path/solutions/6731226/)_

```java
import java.util.*;

public class Solution3543_MaximumWeightedKEdgePath_Approach1 {
    public int maxWeight(int n, int[][] edges, int k, int t) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) adj.get(e[0]).add(new int[]{e[1], e[2]});

        List<Set<Integer>>[] dp = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            dp[i] = new ArrayList<>();
            for (int j = 0; j <= k; j++) dp[i].add(new HashSet<>());
            dp[i].get(0).add(0);
        }

        for (int e = 0; e < k; e++) {
            for (int u = 0; u < n; u++) {
                for (int[] edge : adj.get(u)) {
                    int v = edge[0], wt = edge[1];
                    for (int w : dp[u].get(e)) {
                        int new_w = w + wt;
                        if (new_w < t) {
                            dp[v].get(e + 1).add(new_w);
                        }
                    }
                }
            }
        }

        int ans = -1;
        for (int u = 0; u < n; u++) {
            if (!dp[u].get(k).isEmpty()) {
                ans = Math.max(ans, Collections.max(dp[u].get(k)));
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2:  👍 DP on a DAG with Fixed Length Paths & Bitmasks  👍 — [`Solution3543_MaximumWeightedKEdgePath_Approach2.java`](./Solution3543_MaximumWeightedKEdgePath_Approach2.java)

#### 📝 Explanation

**Approach**

1. **Bit-mask DP state**

   * `dp[v]` is an integer whose 1-bits mark exactly which total weights (from 0 up to `t-1`) are reachable at node `v` using exactly *i* edges.
   * We only care about sums < `t`, so we keep a mask `mask_threshold = (1<<t) - 1`.

2. **Transition over exactly *k* edges**

   * Start with `dp[v] = 1` for every node (only sum=0 is reachable with 0 edges).
   * For each of the *k* rounds:

     * Build `next_dp = [0]*n`.
     * For each edge `(src→dest, weight)`, shift `dp[src]` left by `weight` and OR it into `next_dp[dest]`.
     * Mask out bits ≥ `t` in each `next_dp[dest]`.
     * Swap `dp = next_dp`.

3. **Extract answer**

   * OR together all `dp[v]` masks into `combined_mask`.
   * If `combined_mask == 0`, no valid path sums < `t` exist → return -1.
   * Otherwise, the highest set bit index (`bit_length()-1`) is the maximum achievable sum.

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-weighted-k-edge-path/solutions/6731546/)_

```java
import java.util.*;

import java.math.BigInteger;
import java.util.Arrays;

public class Solution3543_MaximumWeightedKEdgePath_Approach2 {
    public int maxWeight(int n, int[][] edges, int k, int t) {
        BigInteger one = BigInteger.ONE;
        BigInteger mask = one.shiftLeft(t).subtract(one);
        BigInteger[] dp = new BigInteger[n];
        Arrays.fill(dp, one);
        while (k-- > 0) {
            BigInteger[] ndp = new BigInteger[n];
            Arrays.fill(ndp, BigInteger.ZERO);
            for (int[] e : edges) {
                int u = e[0], v = e[1], w = e[2];
                BigInteger shifted = dp[u].shiftLeft(w);
                ndp[v] = ndp[v].or(shifted);
            }
            for (int i = 0; i < n; ++i) {
                ndp[i] = ndp[i].and(mask);
            }
            dp = ndp;
        }
        BigInteger all = BigInteger.ZERO;
        for (BigInteger x : dp) {
            all = all.or(x);
        }
        if (all.equals(BigInteger.ZERO)) {
            return -1;
        }
        return all.bitLength() - 1;
    }
}
```

### 💡 Approach 3: Easy Java Using DFS & DP — [`Solution3543_MaximumWeightedKEdgePath_Approach3.java`](./Solution3543_MaximumWeightedKEdgePath_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem involves finding the maximum weight path in a graph, where the path cannot exceed a certain number of edges k, and the total weight should be less than a given threshold t.

We need to explore all possible paths in the graph and calculate the total weight of the paths that satisfy these conditions.

Dynamic programming (DP) is used to avoid redundant calculations for the same state.

**Approach**

1. Create an adjacency list representation of the graph from the input edges.
2. Use a recursive function find() to explore all possible paths,
    starting from each node and considering paths that use up to k edges.
3. Memoize the state of each path (k, sum, x) to avoid recalculating paths with the same configuration.
4. The base case of the recursion ensures that once the number of edges or the total weight reaches a limiting condition, the function stops.
5. Return the maximum weight found across all valid paths.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
    O(n*k*t)
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
    O(n*k*t)

_Explanation source: [original post](https://leetcode.com/problems/maximum-weighted-k-edge-path/solutions/6731229/)_

```java
import java.util.*;

public class Solution3543_MaximumWeightedKEdgePath_Approach3 {
    int max = -1;
    HashMap<String,Boolean> dp=new HashMap<>();
    public int maxWeight(int n, int[][] edges, int k, int t) {
        ArrayList<int[]>[] graph=new ArrayList[n];
        for(int i=0;i<n;i++)
            graph[i]=new ArrayList<>();

        for(int[] e: edges)
            graph[e[0]].add(new int[]{e[1],e[2]});

        for(int i=0;i<n;i++){
            find(graph,k,t,0,i);
        }

        return max;
    }

    void find(ArrayList<int[]>[] graph,int k,int t,int sum,int x){
        if(k<=0)
        {
            if(sum<t)
                max=Math.max(max,sum);
            return ;
        }

        if(sum>=t)
            return;
        String key=Integer.toString(k)+"#"+Integer.toString(sum)+"#"+Integer.toString(x);
        if(dp.containsKey(key))
            return;
        for(int[] node: graph[x]){
            find(graph,k-1,t,sum+node[1],node[0]);
        }

        dp.put(key,true);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3543_MaximumWeightedKEdgePath_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3543_maximum_weighted_k_edge_path/java/Solution3543_MaximumWeightedKEdgePath_Approach1Test.java)
- [`Solution3543_MaximumWeightedKEdgePath_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3543_maximum_weighted_k_edge_path/java/Solution3543_MaximumWeightedKEdgePath_Approach2Test.java)
- [`Solution3543_MaximumWeightedKEdgePath_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3543_maximum_weighted_k_edge_path/java/Solution3543_MaximumWeightedKEdgePath_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
