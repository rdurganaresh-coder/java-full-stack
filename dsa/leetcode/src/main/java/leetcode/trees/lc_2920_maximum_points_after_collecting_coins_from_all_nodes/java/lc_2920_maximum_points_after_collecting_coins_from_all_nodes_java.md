<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2920 — Maximum Points After Collecting Coins From All Nodes

### *Trees & Tries · Array, Dynamic Programming, Bit Manipulation, Tree, Depth-First Search, Memoization, DP on Trees*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2920** | 🔴 Hard | Array, Dynamic Programming, Bit Manipulation, Tree, Depth-First Search, Memoization, DP on Trees | [`Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach1.java`](./Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach1.java) · [`Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach2.java`](./Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-points-after-collecting-coins-from-all-nodes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There exists an undirected tree rooted at node `0` with `n` nodes labeled from `0` to `n - 1`. You are given a 2D **integer** array `edges` of length `n - 1`, where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the tree. You are also given a **0-indexed** array `coins` of size `n` where `coins[i]` indicates the number of coins in the vertex `i`, and an integer `k`.

Starting from the root, you have to collect all the coins such that the coins at a node can only be collected if the coins of its ancestors have been already collected.

Coins at `node_i` can be collected in one of the following ways:

  * Collect all the coins, but you will get `coins[i] - k` points. If `coins[i] - k` is negative then you will lose `abs(coins[i] - k)` points.
  * Collect all the coins, but you will get `floor(coins[i] / 2)` points. If this way is used, then for all the `node_j` present in the subtree of `node_i`, `coins[j]` will get reduced to `floor(coins[j] / 2)`.



Return _the**maximum points** you can get after collecting the coins from **all** the tree nodes._

**Example 1:**

![](./images/lc_2920_maximum_points_after_collecting_coins_from_all_nodes_img1.png)
    
    
    **Input:** edges = [[0,1],[1,2],[2,3]], coins = [10,10,3,3], k = 5
    **Output:** 11                        
    **Explanation:** 
    Collect all the coins from node 0 using the first way. Total points = 10 - 5 = 5.
    Collect all the coins from node 1 using the first way. Total points = 5 + (10 - 5) = 10.
    Collect all the coins from node 2 using the second way so coins left at node 3 will be floor(3 / 2) = 1. Total points = 10 + floor(3 / 2) = 11.
    Collect all the coins from node 3 using the second way. Total points = 11 + floor(1 / 2) = 11.
    It can be shown that the maximum points we can get after collecting coins from all the nodes is 11. 
    

**Example 2:**

**![](./images/lc_2920_maximum_points_after_collecting_coins_from_all_nodes_img2.png)**
    
    
    **Input:** edges = [[0,1],[0,2]], coins = [8,4,4], k = 0
    **Output:** 16
    **Explanation:** 
    Coins will be collected from all the nodes using the first way. Therefore, total points = (8 - 0) + (4 - 0) + (4 - 0) = 16.
    

**Constraints:**

  * `n == coins.length`
  * `2 <= n <= 10^5`
  * `0 <= coins[i] <= 10^4`
  * `edges.length == n - 1`
  * `0 <= edges[i][0], edges[i][1] < n`
  * `0 <= k <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Easiest solution || Beginner friendly || Intutive — [`Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach1.java`](./Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The tree starts at node 0, and coins must be collected top-down (i.e., you can only collect a node's coins after its parent’s coins). At each node, you have two choices:

Collect coins directly, gaining coins[i] - k points (can be negative).

Halve coins, gain floor(coins[i]/2) points, but all subtree coins also get halved (recursively).

We explore both choices at every node recursively and take the maximum.

Memoization (dp[node][red]) is used to avoid recomputation. The state red tracks how many times the current node's coins have been halved by its ancestors.

**Approach**

<!-- Describe your approach to solving the problem. -->
Build an adjacency list to represent the undirected tree.

Use DFS from the root node 0, tracking:

node: current node.

parent: to avoid revisiting the parent in undirected graph.

red: number of times coins are halved from ancestors.

For each node:

Option 1: Collect coins with penalty -k, recurse on children with the same red.

Option 2: Collect half coins, recurse on children with red + 1.

Cache the results in dp[node][red].

Return the maximum of both options.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(n * 14) → where n is the number of nodes and 14 is the max value of red needed.

Why 14? Because 2^14 = 16,384, and all coins[i] ≤ 10^4, so after 14 halvings all coins become 0.

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(n * 14) for dp.

O(n) recursion stack for DFS.

O(n) for adjacency list.

Total: O(n)

_Explanation source: [original post](https://leetcode.com/problems/maximum-points-after-collecting-coins-from-all-nodes/solutions/6941558/)_

```java
import java.util.*;

public class Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach1 {
    public int maximumPoints(int[][] edges, int[] coins, int k) {
        int n = coins.length;
        List<List<Integer>> graph = new ArrayList<>();

        
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] e : edges) {
            int u = e[0], v = e[1];
            graph.get(u).add(v);
            graph.get(v).add(u);
        }

       
        Integer[][] dp = new Integer[n][15];  
        return dfs(0, -1, 0, graph, coins, k, dp);
    }

    private int dfs(int node, int parent, int red, List<List<Integer>> graph, int[] coins, int k, Integer[][] dp) {
        if (red >= 14) return 0;

        if (dp[node][red] != null) return dp[node][red];

        int currCoins = coins[node] / (1 << red);  
        int way1 = currCoins - k;
        int way2 = currCoins / 2;

        for (int neighbor : graph.get(node)) {
            if (neighbor == parent) continue; 

            way1 += dfs(neighbor, node, red, graph, coins, k, dp);     
            way2 += dfs(neighbor, node, red + 1, graph, coins, k, dp);  
        }

        return dp[node][red] = Math.max(way1, way2);
    }
}
```

### 💡 Approach 2: DFS + MEMOIZATION(DP) easy to understand (JAVA) — [`Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach2.java`](./Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach2.java)

#### 📝 Explanation

**Intuition**

Choice of way1, way2 shows their accumulated effect shows how final result is (maxPts) maximised, so to continue applying them :
DP (MEMO)+dfs (to explore all possible possibilities)

> What are the variables and what to memoize ?

1.  CurrNode (for which points are to be calculated),
2.  Reduction ` (confused?)`

Look over way2 , you've to 1/2 the coins collected and for the subTree nodes as well, if you chose way2, then its in next level you'll need to do 1/4th , then 1/8th ...

ie Power of 2(in Denominator is increasing ) hence this power of 2(Reduction is to be kept tracked) ,
- If way1 then red same
- If way2 then red + 1

**Approach**

- Get Adjancency list (easier to reach childNodes in tree)
- Get vis to track whether any node already visited
- Perform DFS, starting with 0th node, and call dfs for way1 & way2
Why doing dfs ?
For currNode the currPoint earned :
currCoins = coins[currNode]
- Way1 = currCoins/1<<red - k ; (currCoins gives the right coins that can be considered after reduction applied on ancestral nodes)
- Way2 = currCoins/2 (again 1/2)
- DFS for unvisited childNodes.

* Take max of them, and do retrack `vis[currNode] = false`, allowing to discover maximum possible pts overEach node by different set of choices ..
**Complexity**

- Time complexity: O(e + n) n nodes of trees, e edges
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n*13) graph , vis , recursive start
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-points-after-collecting-coins-from-all-nodes/solutions/6273849/)_

```java
import java.util.*;

public class Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach2 {
    public int maximumPoints(int[][] edges, int[] coins, int k) {
        int n = coins.length ;
        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i <n ; i++){
            graph.add(new ArrayList<>());
        }
        for (int[] e: edges){
            int s = e[0];
            int d = e[1];
            graph.get(s).add(d);
            graph.get(d).add(s);
        }
        boolean[] vis = new boolean[n];
        Integer[][] dp = new Integer[n][14];
        dfs(0,0,vis,graph,k,dp, coins);
        return dp[0][0];
    }
    private int dfs(int currNode, int red, boolean[] vis, List<List<Integer>>graph, int k, Integer[][] dp, int[]coins){
        if (red >= 14) return 0;
        if (dp[currNode][red] != null){
            return dp[currNode][red];
        }

        vis[currNode] = true;
        int currCoins = coins[currNode]/(1<<red);
        int way1 = currCoins - k;
        int way2 = currCoins/2;
        for (Integer child : graph.get(currNode)){
            if (!vis[child]){
                way1 += dfs(child, red, vis, graph, k, dp, coins);
                way2 += dfs(child, red+1, vis, graph, k, dp, coins);
            }
        }
        vis[currNode] = false;
        return dp[currNode][red] = Math.max(way1, way2);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2920_maximum_points_after_collecting_coins_from_all_nodes/java/Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach1Test.java)
- [`Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2920_maximum_points_after_collecting_coins_from_all_nodes/java/Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
