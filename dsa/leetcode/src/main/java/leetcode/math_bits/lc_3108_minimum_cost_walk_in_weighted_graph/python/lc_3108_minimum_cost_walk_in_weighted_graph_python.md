[← Back to Bit Manipulation & Math](../../README.md)

# 🧩 #3108 — Minimum Cost Walk in Weighted Graph (Python)

## 📖 Problem Statement

There is an undirected weighted graph with `n` vertices labeled from `0` to `n - 1`.

You are given the integer `n` and an array `edges`, where `edges[i] = [u_i, v_i, w_i]` indicates that there is an edge between vertices `u_i` and `v_i` with a weight of `w_i`.

A walk on a graph is a sequence of vertices and edges. The walk starts and ends with a vertex, and each edge connects the vertex that comes before it and the vertex that comes after it. It's important to note that a walk may visit the same edge or vertex more than once.

The **cost** of a walk starting at node `u` and ending at node `v` is defined as the bitwise `AND` of the weights of the edges traversed during the walk. In other words, if the sequence of edge weights encountered during the walk is `w_0, w_1, w_2, ..., w_k`, then the cost is calculated as `w_0 & w_1 & w_2 & ... & w_k`, where `&` denotes the bitwise `AND` operator.

You are also given a 2D array `query`, where `query[i] = [s_i, t_i]`. For each query, you need to find the minimum cost of the walk starting at vertex `s_i` and ending at vertex `t_i`. If there exists no such walk, the answer is `-1`.

Return _the array_`answer` _, where_`answer[i]`_denotes the**minimum** cost of a walk for query _`i`.

**Example 1:**

**Input:** n = 5, edges = [[0,1,7],[1,3,7],[1,2,1]], query = [[0,3],[3,4]]

**Output:** [1,-1]

**Explanation:**

![](../java/images/lc_3108_minimum_cost_walk_in_weighted_graph_img1.png)

To achieve the cost of 1 in the first query, we need to move on the following edges: `0->1` (weight 7), `1->2` (weight 1), `2->1` (weight 1), `1->3` (weight 7).

In the second query, there is no walk between nodes 3 and 4, so the answer is -1.

**Example 2:**

**Input:** n = 3, edges = [[0,2,7],[0,1,15],[1,2,6],[1,2,1]], query = [[1,2]]

**Output:** [0]

**Explanation:**

![](../java/images/lc_3108_minimum_cost_walk_in_weighted_graph_img2.png)

To achieve the cost of 0 in the first query, we need to move on the following edges: `1->2` (weight 1), `2->1` (weight 6), `1->2` (weight 1).

**Constraints:**

  * `2 <= n <= 10^5`
  * `0 <= edges.length <= 10^5`
  * `edges[i].length == 3`
  * `0 <= u_i, v_i <= n - 1`
  * `u_i != v_i`
  * `0 <= w_i <= 10^5`
  * `1 <= query.length <= 10^5`
  * `query[i].length == 2`
  * `0 <= s_i, t_i <= n - 1`
  * `s_i != t_i`

---

## 🐍 Python Solutions

**Python tests:** [`Solution3108_MinimumCostWalkInWeightedGraph_Approach1_test.py`](../../../../../../test/python/math_bits/lc_3108_minimum_cost_walk_in_weighted_graph/Solution3108_MinimumCostWalkInWeightedGraph_Approach1_test.py) · [`Solution3108_MinimumCostWalkInWeightedGraph_Approach2_test.py`](../../../../../../test/python/math_bits/lc_3108_minimum_cost_walk_in_weighted_graph/Solution3108_MinimumCostWalkInWeightedGraph_Approach2_test.py) · [`Solution3108_MinimumCostWalkInWeightedGraph_Approach3_test.py`](../../../../../../test/python/math_bits/lc_3108_minimum_cost_walk_in_weighted_graph/Solution3108_MinimumCostWalkInWeightedGraph_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3108_MinimumCostWalkInWeightedGraph_Approach1.py`](./Solution3108_MinimumCostWalkInWeightedGraph_Approach1.py)

```python
class Solution3108_MinimumCostWalkInWeightedGraph_Approach1:
    def minimumCost(self, n, edges, queries):
        # Initialize the parent array with -1 as initially each node belongs to its own component
        self.parent = [-1] * n
        self.depth = [0] * n

        # All values are initially set to the number with only 1s in its binary representation
        component_cost = [-1] * n

        # Construct the connected components of the graph
        for edge in edges:
            self._union(edge[0], edge[1])

        # Calculate the cost of each component by performing bitwise AND of all edge weights in it
        for edge in edges:
            root = self._find(edge[0])
            component_cost[root] &= edge[2]

        answer = []
        for query in queries:
            start, end = query

            # If the two nodes are in different connected components, return -1
            if self._find(start) != self._find(end):
                answer.append(-1)
            else:
                # Find the root of the edge's component
                root = self._find(start)
                # Return the precomputed cost of the component
                answer.append(component_cost[root])

        return answer

    # Find function to return the root (representative) of a node's component
    def _find(self, node):
        # If the node is its own parent, it is the root of the component
        if self.parent[node] == -1:
            return node
        # Otherwise, recursively find the root and apply path compression
        self.parent[node] = self._find(self.parent[node])
        return self.parent[node]

    # Union function to merge the components of two nodes
    def _union(self, node1, node2):
        root1 = self._find(node1)
        root2 = self._find(node2)

        # If the two nodes are already in the same component, do nothing
        if root1 == root2:
            return

        # Union by depth: ensure the root of the deeper tree becomes the parent
        if self.depth[root1] < self.depth[root2]:
            root1, root2 = root2, root1

        # Merge the two components by making root1 the parent of root2
        self.parent[root2] = root1

        # If both components had the same depth, increase the depth of the new root
        if self.depth[root1] == self.depth[root2]:
            self.depth[root1] += 1
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3108_MinimumCostWalkInWeightedGraph_Approach2.py`](./Solution3108_MinimumCostWalkInWeightedGraph_Approach2.py)

```python
class Solution3108_MinimumCostWalkInWeightedGraph_Approach2:
    def minimumCost(self, n, edges, queries):
        # Create the adjacency list of the graph
        adj_list = [[] for _ in range(n)]
        for edge in edges:
            adj_list[edge[0]].append((edge[1], edge[2]))
            adj_list[edge[1]].append((edge[0], edge[2]))

        visited = [False] * n

        # Array to store the component ID of each node
        components = [0] * n
        component_cost = []

        component_id = 0

        # Perform BFS for each unvisited node to identify components and calculate their costs
        for node in range(n):
            if not visited[node]:
                # Get the component cost and mark all nodes in the component
                component_cost.append(
                    self._get_component_cost(
                        node, adj_list, visited, components, component_id
                    )
                )
                component_id += 1

        result = []
        for query in queries:
            start, end = query

            if components[start] == components[end]:
                # If they are in the same component, return the precomputed cost for the component
                result.append(component_cost[components[start]])
            else:
                # If they are in different components, return -1
                result.append(-1)

        return result

    # Helper function to calculate the cost of a component using BFS
    def _get_component_cost(
        self, source, adj_list, visited, components, component_id
    ):
        nodes_queue = deque()

        # Initialize the component cost to the number that has only 1s in its binary representation
        component_cost = -1

        nodes_queue.append(source)
        visited[source] = True

        # Perform BFS to explore the component and calculate the cost
        while nodes_queue:
            node = nodes_queue.popleft()

            # Mark the node as part of the current component
            components[node] = component_id

            # Explore all neighbors of the current node
            for neighbor, weight in adj_list[node]:
                # Update the component cost by performing a bitwise AND of the edge weights
                component_cost &= weight

                # If the neighbor hasn't been visited, mark it as visited and add it to the queue
                if visited[neighbor]:
                    continue
                visited[neighbor] = True
                nodes_queue.append(neighbor)

        return component_cost
```

### 🐍 Python 3: Official Editorial #3 — [`Solution3108_MinimumCostWalkInWeightedGraph_Approach3.py`](./Solution3108_MinimumCostWalkInWeightedGraph_Approach3.py)

```python
class Solution3108_MinimumCostWalkInWeightedGraph_Approach3:
    def minimumCost(self, n, edges, queries):
        # Create the adjacency list of the graph
        adj_list = [[] for _ in range(n)]
        for edge in edges:
            adj_list[edge[0]].append((edge[1], edge[2]))
            adj_list[edge[1]].append((edge[0], edge[2]))

        visited = [False] * n

        # Array to store the component ID of each node
        components = [0] * n
        component_cost = []

        component_id = 0

        # Perform DFS for each unvisited node to identify components and calculate their costs
        for node in range(n):
            if not visited[node]:
                # Get the component cost and mark all nodes in the component
                component_cost.append(
                    self._get_component_cost(
                        node, adj_list, visited, components, component_id
                    )
                )
                component_id += 1

        result = []
        for query in queries:
            start, end = query

            if components[start] == components[end]:
                # If they are in the same component, return the precomputed cost for the component
                result.append(component_cost[components[start]])
            else:
                # If they are in different components, return -1
                result.append(-1)

        return result

    # Helper function to calculate the cost of a component using BFS
    def _get_component_cost(
        self, node, adj_list, visited, components, component_id
    ):

        # Initialize the cost to the number that has only 1s in its binary representation
        current_cost = -1

        # Mark the node as part of the current component
        components[node] = component_id
        visited[node] = True

        # Explore all neighbors of the current node
        for neighbor, weight in adj_list[node]:
            # Update the component cost by performing a bitwise AND of the edge weights
            current_cost &= weight
            if not visited[neighbor]:
                # Recursively calculate the cost of the rest of the component
                # and accumulate it into currentCost
                current_cost &= self._get_component_cost(
                    neighbor, adj_list, visited, components, component_id
                )

        return current_cost
```
