[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #882 — Reachable Nodes In Subdivided Graph (Python)

## 📖 Problem Statement

You are given an undirected graph (the **"original graph"**) with `n` nodes labeled from `0` to `n - 1`. You decide to **subdivide** each edge in the graph into a chain of nodes, with the number of new nodes varying between each edge.

The graph is given as a 2D array of `edges` where `edges[i] = [u_i, v_i, cnt_i]` indicates that there is an edge between nodes `u_i` and `v_i` in the original graph, and `cnt_i` is the total number of new nodes that you will **subdivide** the edge into. Note that `cnt_i == 0` means you will not subdivide the edge.

To **subdivide** the edge `[u_i, v_i]`, replace it with `(cnt_i + 1)` new edges and `cnt_i` new nodes. The new nodes are `x_1`, `x_2`, ..., `x_cnti`, and the new edges are `[u_i, x_1]`, `[x_1, x_2]`, `[x_2, x_3]`, ..., `[x_cnti-1, x_cnti]`, `[x_cnti, v_i]`.

In this **new graph** , you want to know how many nodes are **reachable** from the node `0`, where a node is **reachable** if the distance is `maxMoves` or less.

Given the original graph and `maxMoves`, return _the number of nodes that are**reachable** from node _`0` _in the new graph_.

**Example 1:**

![](../java/images/lc_0882_reachable_nodes_in_subdivided_graph_img1.png)
    
    
    **Input:** edges = [[0,1,10],[0,2,1],[1,2,2]], maxMoves = 6, n = 3
    **Output:** 13
    **Explanation:** The edge subdivisions are shown in the image above.
    The nodes that are reachable are highlighted in yellow.
    

**Example 2:**
    
    
    **Input:** edges = [[0,1,4],[1,2,6],[0,2,8],[1,3,1]], maxMoves = 10, n = 4
    **Output:** 23
    

**Example 3:**
    
    
    **Input:** edges = [[1,2,4],[1,4,5],[1,3,1],[2,3,4],[3,4,5]], maxMoves = 17, n = 5
    **Output:** 1
    **Explanation:** Node 0 is disconnected from the rest of the graph, so only node 0 is reachable.
    

**Constraints:**

  * `0 <= edges.length <= min(n * (n - 1) / 2, 10^4)`
  * `edges[i].length == 3`
  * `0 <= u_i < v_i < n`
  * There are **no multiple edges** in the graph.
  * `0 <= cnt_i <= 10^4`
  * `0 <= maxMoves <= 10^9`
  * `1 <= n <= 3000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0882_ReachableNodesInSubdividedGraph_Approach1_test.py`](../../../../../../test/python/graphs/lc_0882_reachable_nodes_in_subdivided_graph/Solution0882_ReachableNodesInSubdividedGraph_Approach1_test.py) · [`Solution0882_ReachableNodesInSubdividedGraph_Approach2_test.py`](../../../../../../test/python/graphs/lc_0882_reachable_nodes_in_subdivided_graph/Solution0882_ReachableNodesInSubdividedGraph_Approach2_test.py) · [`Solution0882_ReachableNodesInSubdividedGraph_Approach3_test.py`](../../../../../../test/python/graphs/lc_0882_reachable_nodes_in_subdivided_graph/Solution0882_ReachableNodesInSubdividedGraph_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0882_ReachableNodesInSubdividedGraph_Approach1.py`](./Solution0882_ReachableNodesInSubdividedGraph_Approach1.py)

```python
class Solution0882_ReachableNodesInSubdividedGraph_Approach1(object):
    def reachableNodes(self, edges, M, N):
        graph = collections.defaultdict(dict)
        for u, v, w in edges:
            graph[u][v] = graph[v][u] = w

        pq = [(0, 0)]
        dist = {0: 0}
        used = {}
        ans = 0

        while pq:
            d, node = heapq.heappop(pq)
            if d > dist[node]: continue
            # Each node is only visited once.  We've reached
            # a node in our original graph.
            ans += 1

            for nei, weight in graph[node].iteritems():
                # M - d is how much further we can walk from this node;
                # weight is how many new nodes there are on this edge.
                # v is the maximum utilization of this edge.
                v = min(weight, M - d)
                used[node, nei] = v

                # d2 is the total distance to reach 'nei' (neighbor) node
                # in the original graph.
                d2 = d + weight + 1
                if d2 < dist.get(nei, M+1):
                    heapq.heappush(pq, (d2, nei))
                    dist[nei] = d2

        # At the end, each edge (u, v, w) can be used with a maximum
        # of w new nodes: a max of used[u, v] nodes from one side,
        # and used[v, u] nodes from the other.
        for u, v, w in edges:
            ans += min(w, used.get((u, v), 0) + used.get((v, u), 0))

        return ans
```

### 🐍 Python 2: [Dijkstra + Formula] Clean and Simple Solution | 882. Reachable Nodes in Subdivided Graph — [`Solution0882_ReachableNodesInSubdividedGraph_Approach2.py`](./Solution0882_ReachableNodesInSubdividedGraph_Approach2.py)

#### 📝 Explanation

**Intuition**

We don’t expand all subdivided nodes (too large). Instead, run Dijkstra from node 0 to compute shortest distances. A node is reachable if dist[node] ≤ maxMoves. For each edge (u,v,w), we can visit up to min(w, (maxMoves - dist[u]) + (maxMoves - dist[v])) new nodes.

**Approach**

Build the graph.
Run Dijkstra to get dist[u].
Count reachable original nodes.
For each edge, add reachable subdivided nodes using the formula above.

**Complexity**

Time: O(E log V)

Space: O(V + E)

_Explanation source: [original post](https://leetcode.com/problems/reachable-nodes-in-subdivided-graph/solutions/7126720/)_

```python
import heapq

class Solution0882_ReachableNodesInSubdividedGraph_Approach2:
    def reachableNodes(self, edges: List[List[int]], maxMoves: int, n: int) -> int:
        graph = collections.defaultdict(list)
        for u, v, w in edges:
            graph[u].append((v, w))
            graph[v].append((u, w))

        dist = {0: 0}
        pq = [(0, 0)]
        while pq:
            d, node = heapq.heappop(pq)
            if d > dist[node]:
                continue
            for nei, w in graph[node]:
                nd = d + w + 1
                if nd <= maxMoves and (nei not in dist or nd < dist[nei]):
                    dist[nei] = nd
                    heapq.heappush(pq, (nd, nei))

        ans = len(dist)
        used = {}
        for u, v, w in edges:
            used_uv = max(0, maxMoves - dist.get(u, float('inf')))
            used_vu = max(0, maxMoves - dist.get(v, float('inf')))
            ans += min(w, used_uv + used_vu)

        return ans
```

### 🐍 Python 3: Reachable Nodes In Subdivided Graph — Dijkstra’s Algorithm & Graph Expansion Optimization. — [`Solution0882_ReachableNodesInSubdividedGraph_Approach3.py`](./Solution0882_ReachableNodesInSubdividedGraph_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/reachable-nodes-in-subdivided-graph/solutions/7746620/)_

```python
class Solution0882_ReachableNodesInSubdividedGraph_Approach3:
  def reachableNodes(self, edges: List[List[int]], maxMoves: int, n: int) -> int:
    graph = [[] for _ in range(n)]
    dist = [maxMoves + 1] * n

    for u, v, cnt in edges:
      graph[u].append((v, cnt))
      graph[v].append((u, cnt))

    reachableNodes = self._dijkstra(graph, 0, maxMoves, dist)
    reachableSubnodes = 0

    for u, v, cnt in edges:
      # the number of reachable nodes of (u, v) from `u`
      a = 0 if dist[u] > maxMoves else min(maxMoves - dist[u], cnt)
      # the number of reachable nodes of (u, v) from `v`
      b = 0 if dist[v] > maxMoves else min(maxMoves - dist[v], cnt)
      reachableSubnodes += min(a + b, cnt)

    return reachableNodes + reachableSubnodes

  def _dijkstra(self, graph: List[List[Tuple[int, int]]], src: int, maxMoves: int, dist: List[int]) -> int:
    dist[src] = 0
    minHeap = [(dist[src], src)]  # (d, u)

    while minHeap:
      d, u = heapq.heappop(minHeap)
      # Already took `maxMoves` to reach `u`, so can't explore anymore.
      if dist[u] >= maxMoves:
        break
      for v, w in graph[u]:
        newDist = d + w + 1
        if newDist < dist[v]:
          dist[v] = newDist
          heapq.heappush(minHeap, (newDist, v))

    return sum(d <= maxMoves for d in dist)
```
