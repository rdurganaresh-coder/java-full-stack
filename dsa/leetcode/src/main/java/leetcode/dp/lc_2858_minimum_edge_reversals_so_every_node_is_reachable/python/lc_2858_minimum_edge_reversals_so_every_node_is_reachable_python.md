[← Back to Dynamic Programming](../../README.md)

# 🧩 #2858 — Minimum Edge Reversals So Every Node Is Reachable (Python)

## 📖 Problem Statement

There is a **simple directed graph** with `n` nodes labeled from `0` to `n - 1`. The graph would form a **tree** if its edges were bi-directional.

You are given an integer `n` and a **2D** integer array `edges`, where `edges[i] = [u_i, v_i]` represents a **directed edge** going from node `u_i` to node `v_i`.

An **edge reversal** changes the direction of an edge, i.e., a directed edge going from node `u_i` to node `v_i` becomes a directed edge going from node `v_i` to node `u_i`.

For every node `i` in the range `[0, n - 1]`, your task is to **independently** calculate the **minimum** number of **edge reversals** required so it is possible to reach any other node starting from node `i` through a **sequence** of **directed edges**.

Return _an integer array_`answer` _, where_`answer[i]`_is the_ __ _**minimum** number of **edge reversals** required so it is possible to reach any other node starting from node _`i` _through a**sequence** of **directed edges**._

**Example 1:**

![](../java/images/lc_2858_minimum_edge_reversals_so_every_node_is_reachable_img1.png)
    
    
    **Input:** n = 4, edges = [[2,0],[2,1],[1,3]]
    **Output:** [1,1,0,2]
    **Explanation:** The image above shows the graph formed by the edges.
    For node 0: after reversing the edge [2,0], it is possible to reach any other node starting from node 0.
    So, answer[0] = 1.
    For node 1: after reversing the edge [2,1], it is possible to reach any other node starting from node 1.
    So, answer[1] = 1.
    For node 2: it is already possible to reach any other node starting from node 2.
    So, answer[2] = 0.
    For node 3: after reversing the edges [1,3] and [2,1], it is possible to reach any other node starting from node 3.
    So, answer[3] = 2.
    

**Example 2:**

![](../java/images/lc_2858_minimum_edge_reversals_so_every_node_is_reachable_img2.png)
    
    
    **Input:** n = 3, edges = [[1,2],[2,0]]
    **Output:** [2,0,1]
    **Explanation:** The image above shows the graph formed by the edges.
    For node 0: after reversing the edges [2,0] and [1,2], it is possible to reach any other node starting from node 0.
    So, answer[0] = 2.
    For node 1: it is already possible to reach any other node starting from node 1.
    So, answer[1] = 0.
    For node 2: after reversing the edge [1, 2], it is possible to reach any other node starting from node 2.
    So, answer[2] = 1.
    

**Constraints:**

  * `2 <= n <= 10^5`
  * `edges.length == n - 1`
  * `edges[i].length == 2`
  * `0 <= u_i == edges[i][0] < n`
  * `0 <= v_i == edges[i][1] < n`
  * `u_i != v_i`
  * The input is generated such that if the edges were bi-directional, the graph would be a tree.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_test.py`](../../../../../../test/python/dp/lc_2858_minimum_edge_reversals_so_every_node_is_reachable/Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable_test.py)

### 🐍 Python 1: DFS + BFS [EXPLAINED] — [`Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable.py`](./Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable.py)

#### 📝 Explanation

**Intuition**

Calculate the minimum number of edge reversals needed so that every node can reach every other node in the graph. We can think of the graph as a tree where we might need to reverse certain edges to make all nodes reachable from each other.

**Approach**

I use depth-first search (DFS) to traverse the graph twice: first to calculate the size of each subtree and the initial number of reversals needed, then to adjust the result by considering the impact of edge reversals. I use an adjacency list to store the graph and two arrays to store the size of each subtree and the result of the minimum reversals for each node.

**Complexity**

- Time complexity:
O(n), because we perform two DFS traversals over all edges and nodes, where n is the number of nodes.

- Space complexity:
O(n), due to the adjacency list and the arrays storing the size and results for each node.

_Explanation source: [original post](https://leetcode.com/problems/minimum-edge-reversals-so-every-node-is-reachable/solutions/6286166/)_

```python
class Solution2858_MinimumEdgeReversalsSoEveryNodeIsReachable:
    def minEdgeReversals(self, n, edges):
        # Adjacency list to represent the graph
        graph = defaultdict(list)  # Adjacency list for the graph
        Size = [0] * n  # Array to store the size of each subtree rooted at a node
        res = [0] * n  # Array to store the result for each node

        # Depth-first search to calculate the size of each subtree and initial result values
        def dfs(x, f):
            Size[x] = 1  # Initialize the size of the subtree rooted at x to 1
            res[x] = 0   # Initialize the result for node x to 0
            for neighbor, weight in graph[x]:
                if neighbor != f:
                    dfs(neighbor, x)  # Recursively traverse the subtree
                    Size[x] += Size[neighbor]  # Update the size of the subtree rooted at x
                    res[x] += res[neighbor]    # Update the result for node x
                    res[x] += weight          # Add the edge weight to the result

        # Second depth-first search to calculate the result values after edge reversals
        def dfs2(x, f, val):
            for neighbor, weight in graph[x]:
                if neighbor != f:
                    add = res[x] - res[neighbor]
                    if weight:
                        add -= 1  # If the edge is reversed, subtract 1 from add
                    else:
                        add += 1  # If the edge is not reversed, add 1 to add
                    dfs2(neighbor, x, val + add)  # Recursively traverse the subtree
            res[x] += val  # Update the result for node x with the calculated value

        # Build the graph
        for u, v in edges:
            graph[u].append((v, 0))  # Add edge to the graph
            graph[v].append((u, 1))  # Add reversed edge to the graph

        # Call dfs to calculate initial result values
        dfs(0, -1)
        # Call dfs2 to calculate result values after edge reversals
        dfs2(0, -1, 0)

        return res  # Return the result
```
