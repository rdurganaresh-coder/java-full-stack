[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #2876 — Count Visited Nodes in a Directed Graph (Python)

## 📖 Problem Statement

There is a **directed** graph consisting of `n` nodes numbered from `0` to `n - 1` and `n` directed edges.

You are given a **0-indexed** array `edges` where `edges[i]` indicates that there is an edge from node `i` to node `edges[i]`.

Consider the following process on the graph:

  * You start from a node `x` and keep visiting other nodes through edges until you reach a node that you have already visited before on this **same** process.



Return _an array_`answer` _where_`answer[i]`_is the number of**different** nodes that you will visit if you perform the process starting from node _`i`.

**Example 1:**

![](../java/images/lc_2876_count_visited_nodes_in_a_directed_graph_img1.png)
    
    
    **Input:** edges = [1,2,0,0]
    **Output:** [3,3,3,4]
    **Explanation:** We perform the process starting from each node in the following way:
    - Starting from node 0, we visit the nodes 0 -> 1 -> 2 -> 0. The number of different nodes we visit is 3.
    - Starting from node 1, we visit the nodes 1 -> 2 -> 0 -> 1. The number of different nodes we visit is 3.
    - Starting from node 2, we visit the nodes 2 -> 0 -> 1 -> 2. The number of different nodes we visit is 3.
    - Starting from node 3, we visit the nodes 3 -> 0 -> 1 -> 2 -> 0. The number of different nodes we visit is 4.
    

**Example 2:**

![](../java/images/lc_2876_count_visited_nodes_in_a_directed_graph_img2.png)
    
    
    **Input:** edges = [1,2,3,4,0]
    **Output:** [5,5,5,5,5]
    **Explanation:** Starting from any node we can visit every node in the graph in the process.
    

**Constraints:**

  * `n == edges.length`
  * `2 <= n <= 10^5`
  * `0 <= edges[i] <= n - 1`
  * `edges[i] != i`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2876_CountVisitedNodesInADirectedGraph_Approach1_test.py`](../../../../../../test/python/graphs/lc_2876_count_visited_nodes_in_a_directed_graph/Solution2876_CountVisitedNodesInADirectedGraph_Approach1_test.py) · [`Solution2876_CountVisitedNodesInADirectedGraph_Approach2_test.py`](../../../../../../test/python/graphs/lc_2876_count_visited_nodes_in_a_directed_graph/Solution2876_CountVisitedNodesInADirectedGraph_Approach2_test.py)

### 🐍 Python 1: Graph + DFS [EXPLAINED] — [`Solution2876_CountVisitedNodesInADirectedGraph_Approach1.py`](./Solution2876_CountVisitedNodesInADirectedGraph_Approach1.py)

#### 📝 Explanation

**Intuition**

I need to count how many distinct nodes are visited starting from each node in a directed graph. This means we have to follow the edges starting from each node and determine when we loop back to a previously visited node.

**Approach**

I used a Disjoint Set Union (DSU) to group nodes that form a cycle or connected component. Then, for each component, I tracked the nodes visited by starting from each node in that component, using DFS-like traversal. I memoized the results in dp to avoid redundant calculations.

**Complexity**

- Time complexity:
O(n), where n is the number of nodes. DSU operations (find and union) are almost constant time due to path compression and union by rank. For each component, we traverse all nodes once.

- Space complexity:
O(n) for storing the parent array in DSU, the visited nodes array, and the result array (dp). The space used is proportional to the number of nodes.

_Explanation source: [original post](https://leetcode.com/problems/count-visited-nodes-in-a-directed-graph/solutions/6286205/)_

```python
class DSU:
    def __init__(self, n):
        self.parent = list(range(n))

    def find_par(self, u):
        if self.parent[u] == u:
            return u
        self.parent[u] = self.find_par(self.parent[u])
        return self.parent[u]

    def union(self, u, v):
        u_par = self.find_par(u)
        v_par = self.find_par(v)
        self.parent[u_par] = v_par


class Solution2876_CountVisitedNodesInADirectedGraph_Approach1:
    def solve(self, i, vis, dp, l, edges):
        if vis[i]:
            dp[i] = l
            return dp[i]
        if dp[i] != -1:
            return dp[i]
        dp[i] = 1 + self.solve(edges[i], vis, dp, l, edges)
        return dp[i]

    def countVisitedNodes(self, edges):
        n = len(edges)
        dp = [-1] * n
        ds = DSU(n)

        for i in range(n):
            ds.union(i, edges[i])

        mp = {}
        for j in range(n):
            root = ds.find_par(j)
            if root not in mp:
                mp[root] = []
            mp[root].append(j)

        for root, nodes in mp.items():
            i = root
            l = 0
            vis = [False] * n
            while not vis[i]:
                vis[i] = True
                i = edges[i]

            for j in range(n):
                vis[j] = False

            while not vis[i]:
                vis[i] = True
                i = edges[i]
                l += 1

            for y in nodes:
                self.solve(y, vis, dp, l, edges)

        return dp
```

### 🐍 Python 2: 🔥🔥 Easy to Understand | DFS  — [`Solution2876_CountVisitedNodesInADirectedGraph_Approach2.py`](./Solution2876_CountVisitedNodesInADirectedGraph_Approach2.py)

#### 📝 Explanation

**Problem Summary**

You are given a directed graph with `n` nodes where each node `i` has exactly one outgoing edge to `edges[i]`.
Starting from any node `x`, keep following outgoing edges until a node is visited again within the same walk, and the task is to compute (for every start node) how many **distinct** nodes were visited before stopping.

**Key Insight**

This graph is a *functional graph* (outdegree = 1), so every walk eventually enters a cycle, and all nodes either lie on a cycle or lead into one.
If the cycle length is known for cycle nodes, then any node that leads into that cycle has answer = (answer of its next node) + 1.

**Algorithm**

- Maintain `visited` states:
  - `0`: unvisited
  - `1`: currently in recursion stack (seen in current DFS path)
  - `2`: fully processed (final answer already computed)
- Use `res[i]` in two phases:
  - While exploring, temporarily store the discovery `depth` at which `i` was first seen.
  - When a cycle is detected (revisiting a `visited == 1` node), convert that stored depth into the cycle length for that node.
- DFS logic:
  - If `visited[i] == 2`, nothing to do (already solved).
  - If `visited[i] == 1`, a cycle is found; compute cycle length using `depth - res[i]`, mark processed, and continue to ensure all cycle nodes get the same cycle length.
  - After returning from deeper calls, any node still marked `1` is not in the cycle; set `res[i] = res[edges[i]] + 1` and mark it processed.

**Complexity**

- Time: `O(n)` because each node transitions to `visited == 2` once, and work per node is constant aside from its single DFS edge.
- Space: `O(n)` for `visited` and `res`, plus recursion stack up to `O(n)` in the worst case.

**Solution**

_Explanation source: [original post](https://leetcode.com/problems/count-visited-nodes-in-a-directed-graph/solutions/7451275/)_

```python
class Solution2876_CountVisitedNodesInADirectedGraph_Approach2:
    def countVisitedNodes(self, edges: List[int]) -> List[int]:
        n = len(edges)

        '''
        visited[i] = 0 -> not visited
        visited[i] = 1 -> seen
        visited[i] = 2 -> visited
        '''
        visited = [0] * n

        res = [0] * n
        def dfs(i, depth = 0):
            if visited[i] == 2:
                return

            elif visited[i] == 1:
                res[i] = depth - res[i]
                visited[i] = 2
                dfs(edges[i], depth+1)
                return

            visited[i] = 1
            res[i] = depth
            dfs(edges[i], depth + 1)
            if visited[i] == 1: # did not see in a cycle
                res[i] = res[edges[i]] + 1
                visited[i] = 2

        for i in range(n):
            dfs(i)


        return res
```
