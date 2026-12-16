[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #684 — Redundant Connection (Python)

## 📖 Problem Statement

In this problem, a tree is an **undirected graph** that is connected and has no cycles.

You are given a graph that started as a tree with `n` nodes labeled from `1` to `n`, with one additional edge added. The added edge has two **different** vertices chosen from `1` to `n`, and was not an edge that already existed. The graph is represented as an array `edges` of length `n` where `edges[i] = [a_i, b_i]` indicates that there is an edge between nodes `a_i` and `b_i` in the graph.

Return _an edge that can be removed so that the resulting graph is a tree of_`n` _nodes_. If there are multiple answers, return the answer that occurs last in the input.

**Example 1:**

![](../java/images/lc_0684_redundant_connection_img1.jpg)
    
    
    **Input:** edges = [[1,2],[1,3],[2,3]]
    **Output:** [2,3]
    

**Example 2:**

![](../java/images/lc_0684_redundant_connection_img2.jpg)
    
    
    **Input:** edges = [[1,2],[2,3],[3,4],[1,4],[1,5]]
    **Output:** [1,4]
    

**Constraints:**

  * `n == edges.length`
  * `3 <= n <= 1000`
  * `edges[i].length == 2`
  * `1 <= a_i < b_i <= edges.length`
  * `a_i != b_i`
  * There are no repeated edges.
  * The given graph is connected.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0684_RedundantConnection_Approach1_test.py`](../../../../../../test/python/arrays/lc_0684_redundant_connection/Solution0684_RedundantConnection_Approach1_test.py) · [`Solution0684_RedundantConnection_Approach2_test.py`](../../../../../../test/python/arrays/lc_0684_redundant_connection/Solution0684_RedundantConnection_Approach2_test.py) · [`Solution0684_RedundantConnection_Approach3_test.py`](../../../../../../test/python/arrays/lc_0684_redundant_connection/Solution0684_RedundantConnection_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0684_RedundantConnection_Approach1.py`](./Solution0684_RedundantConnection_Approach1.py)

```python
class Solution0684_RedundantConnection_Approach1:
    # Performs DFS and returns True if there's a path between src and target.
    def _is_connected(self, src, target, visited, adj_list):
        visited[src] = True

        if src == target:
            return True

        is_found = False
        for adj in adj_list[src]:
            if not visited[adj]:
                is_found = is_found or self._is_connected(
                    adj, target, visited, adj_list
                )

        return is_found

    def findRedundantConnection(self, edges):
        N = len(edges)

        adj_list = [[] for _ in range(N)]

        for edge in edges:
            visited = [False] * N

            # If DFS returns True, we will return the edge.
            if self._is_connected(edge[0] - 1, edge[1] - 1, visited, adj_list):
                return edge

            adj_list[edge[0] - 1].append(edge[1] - 1)
            adj_list[edge[1] - 1].append(edge[0] - 1)

        return []
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0684_RedundantConnection_Approach2.py`](./Solution0684_RedundantConnection_Approach2.py)

```python
class Solution0684_RedundantConnection_Approach2:
    cycle_start = -1

    # Perform the DFS and store a node in the cycle as cycleStart.
    def _DFS(self, src, visited, adj_list, parent):
        visited[src] = True

        for adj in adj_list[src]:
            if not visited[adj]:
                parent[adj] = src
                self._DFS(adj, visited, adj_list, parent)
                # If the node is visited and the parent is different then the
                # node is part of the cycle.
            elif adj != parent[src] and self.cycle_start == -1:
                self.cycle_start = adj
                parent[adj] = src

    def findRedundantConnection(self, edges):
        N = len(edges)

        visited = [False] * N
        parent = [-1] * N

        adj_list = [[] for _ in range(N)]
        for edge in edges:
            adj_list[edge[0] - 1].append(edge[1] - 1)
            adj_list[edge[1] - 1].append(edge[0] - 1)

        self._DFS(0, visited, adj_list, parent)

        cycle_nodes = {}
        node = self.cycle_start
        # Start from the cycleStart node and backtrack to get all the nodes in
        # the cycle. Mark them all in the map.
        while True:
            cycle_nodes[node] = 1
            node = parent[node]
            if node == self.cycle_start:
                break

        # If both nodes of the edge were marked as cycle nodes then this edge
        # can be removed.
        for i in range(len(edges) - 1, -1, -1):
            if (edges[i][0] - 1) in cycle_nodes and (
                edges[i][1] - 1
            ) in cycle_nodes:
                return edges[i]

        return []  # This line should theoretically never be reached
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0684_RedundantConnection_Approach3.py`](./Solution0684_RedundantConnection_Approach3.py)

```python
class DSU:
    def __init__(self, N):
        # Initialize DSU class, size of each component will be one and each node
        # will be representative of its own.
        self.N = N
        self.size = [1] * N
        self.representative = list(range(N))

    def _find(self, node):
        # Returns the ultimate representative of the node.
        if self.representative[node] == node:
            return node
        self.representative[node] = self._find(self.representative[node])
        return self.representative[node]

    def _do_union(self, nodeOne, nodeTwo):
        # Returns true if node nodeOne and nodeTwo belong to different component and update the
        # representatives accordingly, otherwise returns false.
        nodeOne = self._find(nodeOne)
        nodeTwo = self._find(nodeTwo)

        if nodeOne == nodeTwo:
            return False
        else:
            if self.size[nodeOne] > self.size[nodeTwo]:
                self.representative[nodeTwo] = nodeOne
                self.size[nodeOne] += self.size[nodeTwo]
            else:
                self.representative[nodeOne] = nodeTwo
                self.size[nodeTwo] += self.size[nodeOne]
            return True


class Solution0684_RedundantConnection_Approach3:
    def findRedundantConnection(self, edges):
        N = len(edges)

        dsu = DSU(N)
        for edge in edges:
            # If union returns false, we know the nodes are already connected
            # and hence we can return this edge.
            if not dsu._do_union(edge[0] - 1, edge[1] - 1):
                return edge

        return []
```
