[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #2192 — All Ancestors of a Node in a Directed Acyclic Graph (Python)

## 📖 Problem Statement

You are given a positive integer `n` representing the number of nodes of a **Directed Acyclic Graph** (DAG). The nodes are numbered from `0` to `n - 1` (**inclusive**).

You are also given a 2D integer array `edges`, where `edges[i] = [from_i, to_i]` denotes that there is a **unidirectional** edge from `from_i` to `to_i` in the graph.

Return _a list_ `answer` _, where_`answer[i]`_is the**list of ancestors** of the_ `i^th` _node, sorted in**ascending order**_.

A node `u` is an **ancestor** of another node `v` if `u` can reach `v` via a set of edges.

**Example 1:**

![](../java/images/lc_2192_all_ancestors_of_a_node_in_a_directed_acyclic_graph_img1.png)
    
    
    **Input:** n = 8, edgeList = [[0,3],[0,4],[1,3],[2,4],[2,7],[3,5],[3,6],[3,7],[4,6]]
    **Output:** [[],[],[],[0,1],[0,2],[0,1,3],[0,1,2,3,4],[0,1,2,3]]
    **Explanation:**
    The above diagram represents the input graph.
    - Nodes 0, 1, and 2 do not have any ancestors.
    - Node 3 has two ancestors 0 and 1.
    - Node 4 has two ancestors 0 and 2.
    - Node 5 has three ancestors 0, 1, and 3.
    - Node 6 has five ancestors 0, 1, 2, 3, and 4.
    - Node 7 has four ancestors 0, 1, 2, and 3.
    

**Example 2:**

![](../java/images/lc_2192_all_ancestors_of_a_node_in_a_directed_acyclic_graph_img2.png)
    
    
    **Input:** n = 5, edgeList = [[0,1],[0,2],[0,3],[0,4],[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]]
    **Output:** [[],[0],[0,1],[0,1,2],[0,1,2,3]]
    **Explanation:**
    The above diagram represents the input graph.
    - Node 0 does not have any ancestor.
    - Node 1 has one ancestor 0.
    - Node 2 has two ancestors 0 and 1.
    - Node 3 has three ancestors 0, 1, and 2.
    - Node 4 has four ancestors 0, 1, 2, and 3.
    

**Constraints:**

  * `1 <= n <= 1000`
  * `0 <= edges.length <= min(2000, n * (n - 1) / 2)`
  * `edges[i].length == 2`
  * `0 <= from_i, to_i <= n - 1`
  * `from_i != to_i`
  * There are no duplicate edges.
  * The graph is **directed** and **acyclic**.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach1_test.py`](../../../../../../test/python/graphs/lc_2192_all_ancestors_of_a_node_in_a_directed_acyclic_graph/Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach1_test.py) · [`Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach2_test.py`](../../../../../../test/python/graphs/lc_2192_all_ancestors_of_a_node_in_a_directed_acyclic_graph/Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach2_test.py) · [`Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach3_test.py`](../../../../../../test/python/graphs/lc_2192_all_ancestors_of_a_node_in_a_directed_acyclic_graph/Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach1.py`](./Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach1.py)

```python
class Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach1:
    def getAncestors(self, n: int, edges: List[List[int]]) -> List[List[int]]:
        # Initialize adjacency list for the graph
        adjacency_list = [[] for _ in range(n)]

        # Populate the adjacency list with reversed edges
        for from_node, to_node in edges:
            adjacency_list[to_node].append(from_node)

        ancestors_list = []

        # For each node, find all its ancestors (children in reversed graph)
        for i in range(n):
            ancestors = []
            visited = set()
            self.find_children(i, adjacency_list, visited)
            # Add visited nodes to the current nodes' ancestor list
            for node in range(n):
                if node == i:
                    continue
                if node in visited:
                    ancestors.append(node)
            ancestors_list.append(ancestors)

        return ancestors_list

    # Helper method to perform DFS and find all children of a given node
    def find_children(self, current_node, adjacency_list, visited_nodes):
        # Mark current node as visited
        visited_nodes.add(current_node)

        # Recursively traverse all neighbors
        for neighbour in adjacency_list[current_node]:
            if neighbour not in visited_nodes:
                self.find_children(neighbour, adjacency_list, visited_nodes)
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach2.py`](./Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach2.py)

```python
class Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach2:
    def getAncestors(self, n, edges):
        # Initialize adjacency list for each node and ancestors list
        adjacency_list = [[] for _ in range(n)]
        ancestors = [[] for _ in range(n)]

        # Populate the adjacency list with edges
        for from_node, to_node in edges:
            adjacency_list[from_node].append(to_node)

        # Perform DFS for each node to find all its ancestors
        for i in range(n):
            self.find_ancestors_DFS(i, adjacency_list, i, ancestors)

        return ancestors

    # Helper method to perform DFS and find ancestors
    def find_ancestors_DFS(
        self, ancestor, adjacency_list, current_node, ancestors
    ):
        for child_node in adjacency_list[current_node]:
            # Check if the ancestor is already added to avoid duplicates
            if (
                not ancestors[child_node]
                or ancestors[child_node][-1] != ancestor
            ):
                ancestors[child_node].append(ancestor)
                self.find_ancestors_DFS(
                    ancestor, adjacency_list, child_node, ancestors
                )
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach3.py`](./Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach3.py)

```python
class Solution2192_AllAncestorsOfANodeInADirectedAcyclicGraph_Approach3:
    def getAncestors(self, n, edges):
        # Create adjacency list
        adjacency_list = [[] for _ in range(n)]

        # Fill the adjacency list and indegree array based on the edges
        indegree = [0 for _ in range(n)]
        for from_node, to_node in edges:
            adjacency_list[from_node].append(to_node)
            indegree[to_node] += 1

        # Queue for nodes with no incoming edges (starting points for topological sort)
        nodes_with_zero_indegree = [i for i in range(n) if indegree[i] == 0]

        # List to store the topological order of nodes
        topological_order = []
        while nodes_with_zero_indegree:
            current_node = nodes_with_zero_indegree.pop(0)
            topological_order.append(current_node)

            # Reduce indegree of neighboring nodes and add them to the queue
            # if they have no more incoming edges
            for neighbor in adjacency_list[current_node]:
                indegree[neighbor] -= 1
                if indegree[neighbor] == 0:
                    nodes_with_zero_indegree.append(neighbor)

        # Initialize the result list and set list for storing ancestors
        ancestors_list = [[] for _ in range(n)]
        ancestors_set_list = [set() for _ in range(n)]

        # Fill the set list with ancestors using the topological order
        for node in topological_order:
            for neighbor in adjacency_list[node]:
                # Add immediate parent, and other ancestors.
                ancestors_set_list[neighbor].add(node)
                ancestors_set_list[neighbor].update(ancestors_set_list[node])

        # Convert sets to lists and sort them
        for i in range(n):
            for node in range(n):
                if node == i:
                    continue
                if node in ancestors_set_list[i]:
                    ancestors_list[i].append(node)

        return ancestors_list
```
