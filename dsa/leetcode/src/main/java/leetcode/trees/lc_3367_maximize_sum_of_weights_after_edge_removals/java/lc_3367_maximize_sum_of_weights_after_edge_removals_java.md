<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #3367 — Maximize Sum of Weights after Edge Removals

### *Trees & Tries · Dynamic Programming, Tree, Depth-First Search, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3367** | 🔴 Hard | Dynamic Programming, Tree, Depth-First Search, Sorting | [`Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach1.java`](./Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach1.java) · [`Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach2.java`](./Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximize-sum-of-weights-after-edge-removals/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There exists an **undirected** tree with `n` nodes numbered `0` to `n - 1`. You are given a 2D integer array `edges` of length `n - 1`, where `edges[i] = [u_i, v_i, w_i]` indicates that there is an edge between nodes `u_i` and `v_i` with weight `w_i` in the tree.

Your task is to remove _zero or more_ edges such that:

  * Each node has an edge with **at most** `k` other nodes, where `k` is given.
  * The sum of the weights of the remaining edges is **maximized**.



Return the **maximum** possible sum of weights for the remaining edges after making the necessary removals.

**Example 1:**

**Input:** edges = [[0,1,4],[0,2,2],[2,3,12],[2,4,6]], k = 2

**Output:** 22

**Explanation:**

![](./images/lc_3367_maximize_sum_of_weights_after_edge_removals_img1.png)

  * Node 2 has edges with 3 other nodes. We remove the edge `[0, 2, 2]`, ensuring that no node has edges with more than `k = 2` nodes.
  * The sum of weights is 22, and we can't achieve a greater sum. Thus, the answer is 22.



**Example 2:**

**Input:** edges = [[0,1,5],[1,2,10],[0,3,15],[3,4,20],[3,5,5],[0,6,10]], k = 3

**Output:** 65

**Explanation:**

  * Since no node has edges connecting it to more than `k = 3` nodes, we don't remove any edges.
  * The sum of weights is 65. Thus, the answer is 65.



**Constraints:**

  * `2 <= n <= 10^5`
  * `1 <= k <= n - 1`
  * `edges.length == n - 1`
  * `edges[i].length == 3`
  * `0 <= edges[i][0] <= n - 1`
  * `0 <= edges[i][1] <= n - 1`
  * `1 <= edges[i][2] <= 10^6`
  * The input is generated such that `edges` form a valid tree.

---

## ☕ Java Solutions

### 💡 Approach 1: 🌳 Tree DP + Greedy Gain Sorting — [`Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach1.java`](./Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
I did not find any greedy way to move forward, so then i thoght in way of executing all possible ways i.e. at evry edge try with taking the edges as well as ignoring the edge.

**Approach**

<!-- Describe your approach to solving the problem. -->
Break the Whole Tree into problems of subTrees and then try to think about transition state which connects the current node with the subproblem.

**Complexity**

- Time complexity: O(2*N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(2*N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximize-sum-of-weights-after-edge-removals/solutions/7511984/)_

```java
import java.util.*;

public class Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach1 {
    // Adjacency list: for each node store (child, weight)
        List<List<int[]>> adj = new ArrayList<>();
    
        /**
         * DP function:
         * node = current node
         * par  = parent node (to avoid going back)
         * key  = how many children have been "taken" from ancestors (0 or 1 here)
         * k    = maximum number of child edges allowed to be 'taken'
         * dp[node][key] = memoized best answer
         */
        public long func(int node, int par, int key, int k, long[][] dp){
            
            // Memo check
            if(dp[node][key] != -1){
                return dp[node][key];
            }
    
            // `pair` stores children where taking gives benefit
            // long[]{takeValue, notTakeValue, gain = take - notTake}
            List<long[]> pair = new ArrayList<>();
    
            long ans = 0;  // final value from this node
            
            // Traverse children
            for(int[] adjNode : adj.get(node)){
                if(adjNode[0] == par) continue;  // don't go back
    
                // Option 1: take this edge
                long take = adjNode[1] + func(adjNode[0], node, 1, k, dp);
    
                // Option 2: don't take this edge
                long not_take = func(adjNode[0], node, 0, k, dp);
    
                // Greedy: if not_take >= take, better to not take immediately
                if(not_take >= take){
                    ans += not_take;
                }
                else{
                    // Mark this child as beneficial for future greedy sort
                    pair.add(new long[]{take, not_take, take - not_take});
                }
            }
    
            /**
             * Sort children by maximum gain (take - not_take)
             * Highest gain first because we want to use our 'k' slots optimally.
             * This is similar to a greedy knapsack on the children of each node.
             */
            pair.sort((a, b) -> Long.compare(b[2], a[2]));
    
            int used = key;  // tracks how many edges have already been taken so far
    
            // Now iterate through children in sorted gain order
            for(long[] p : pair){
                if(used < k){
                    // If we still have capacity (used < k), take it
                    ans += p[0];
                    used++;
                } else {
                    // Otherwise we must not take it
                    ans += p[1];
                }
            }
    
            // Memoize and return
            return dp[node][key] = ans;
        }
    
        /**
         * Main function that builds graph and calls DP
         */
        public long maximizeSumOfWeights(int[][] edges, int k) {
    
            int n = edges.length + 1;  // tree nodes = edges + 1
            
            // Build adjacency list
            for(int i = 0; i < n; i++){
                adj.add(new ArrayList<>());
            }
    
            for(int[] e : edges){
                adj.get(e[0]).add(new int[]{e[1], e[2]});
                adj.get(e[1]).add(new int[]{e[0], e[2]});
            }
    
            // dp[node][key] where key ∈ {0,1}
            long[][] dp = new long[n+1][2];
            for(long[] row : dp){
                Arrays.fill(row, -1L);
            }
    
            // Root the tree at 0 and start with key = 0
            return func(0, -1, 0, k, dp);
        }
    }
}
```

### 💡 Approach 2: DFS + PriorityQueue — [`Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach2.java`](./Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach2.java)

#### 📝 Explanation

**Approach**

For every vertex make a recursive dfs call for it's child with return type as pair of (maximum cost by including edge with parent, maximum cost by exluding edge with parent) and make sure that degree of any vertex doesn't exceed k

If child vertex has more cost when parent is excluded then prefer the cost by excluding the parent as it won't increase the degree of current vertex

If child vertex has more cost when parent is included then store the result in a priority with comparator as profit. Profit = (cost by includingParent) - (cost by excludingParent);

Store the top k elements in the priority queue. If priority size exceeds k then pop the minimum element and consider cost by exluding edge with parent (as we get more profit when we including parent for remaining vertices in priority queue)

If priorityqueue size is k then we can find cost by including parent by considering only cost by exluding edge with parent for the vertex at top of priorityqueue and include parent cost

If priorityqueue size is less then k it means degree of vertex is still less then and parent cost can included to the cost includingParent without any modification

**Complexity**

- Time complexity:
O(E*log(v))

- Space complexity:
O(E)

_Explanation source: [original post](https://leetcode.com/problems/maximize-sum-of-weights-after-edge-removals/solutions/6533804/)_

```java
import java.util.*;

class Result {
    public long includingParent;
    public long excludingParent;

    public Result(long excludingParent, long includingParent) {
        this.includingParent = includingParent;
        this.excludingParent = excludingParent;
    }
}

class MyBean {
    public int vertex;
    public long weight;

    public MyBean(int vertex, long weight) {
        this.vertex = vertex;
        this.weight = weight;
    }
}
public class Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach2 {
    public long maximizeSumOfWeights(int[][] edges, int k) {
        int n = edges.length + 1;
        List<MyBean> adj[] = new List[n];

        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }

        for (int i = 0; i < edges.length; i++) {
            adj[edges[i][0]].add(new MyBean(edges[i][1], (long)edges[i][2]));
            adj[edges[i][1]].add(new MyBean(edges[i][0], (long)edges[i][2]));
        }

        return maximizeSumOfWeightsHelper(adj, 0, -1, 0, k).excludingParent;
        
    }

    public Result maximizeSumOfWeightsHelper(List<MyBean> adj[], int start, int parent, long parentCost, int k) {

        long excludingParent = 0;
        long includingParent = 0;
        PriorityQueue<Result> pq = new PriorityQueue<>((r1, r2) -> {
            long diff1 = r1.includingParent - r1.excludingParent;
            long diff2 = r2.includingParent - r2.excludingParent;

            return (int)(Long.compare(diff1, diff2));
        });

        for (MyBean adjBean : adj[start]) {
            if (adjBean.vertex == parent) {
                continue;
            }

            Result vertexResult = maximizeSumOfWeightsHelper(adj, adjBean.vertex, start, adjBean.weight, k);

            if (vertexResult.excludingParent >= vertexResult.includingParent) {
                excludingParent = excludingParent + vertexResult.excludingParent;
            } else {
                pq.add(vertexResult);

                if (pq.size() > k) {
                    Result top = pq.poll();
                    excludingParent = excludingParent + top.excludingParent;
                }
            }
        }

            if (parent == -1) {
                 while (!pq.isEmpty()) {
                    Result top = pq.poll();
                    excludingParent = excludingParent + top.includingParent;
                 }

                 return new Result(excludingParent, includingParent);
            }

            if (pq.size() == k) {
                Result min = pq.peek();

                 while (!pq.isEmpty()) {
                    Result top = pq.poll();
                    excludingParent = excludingParent + top.includingParent;
                 }

                 includingParent = excludingParent - min.includingParent + min.excludingParent + parentCost;

                  return new Result(excludingParent, includingParent);

            } else {
                 while (!pq.isEmpty()) {
                    Result top = pq.poll();
                    excludingParent = excludingParent + top.includingParent;
                 }

                  return new Result(excludingParent, excludingParent + parentCost);
            }
        

    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_3367_maximize_sum_of_weights_after_edge_removals/java/Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach1Test.java)
- [`Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_3367_maximize_sum_of_weights_after_edge_removals/java/Solution3367_MaximizeSumOfWeightsAfterEdgeRemovals_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
