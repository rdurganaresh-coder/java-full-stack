[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2685 — Count the Number of Complete Components (Python)

## 📖 Problem Statement

You are given an integer `n`. There is an **undirected** graph with `n` vertices, numbered from `0` to `n - 1`. You are given a 2D integer array `edges` where `edges[i] = [a_i, b_i]` denotes that there exists an **undirected** edge connecting vertices `a_i` and `b_i`.

Return _the number of**complete connected components** of the graph_.

A **connected component** is a subgraph of a graph in which there exists a path between any two vertices, and no vertex of the subgraph shares an edge with a vertex outside of the subgraph.

A connected component is said to be **complete** if there exists an edge between every pair of its vertices.

**Example 1:**

**![](../java/images/lc_2685_count_the_number_of_complete_components_img1.png)**
    
    
    **Input:** n = 6, edges = [[0,1],[0,2],[1,2],[3,4]]
    **Output:** 3
    **Explanation:** From the picture above, one can see that all of the components of this graph are complete.
    

**Example 2:**

**![](../java/images/lc_2685_count_the_number_of_complete_components_img2.png)**
    
    
    **Input:** n = 6, edges = [[0,1],[0,2],[1,2],[3,4],[3,5]]
    **Output:** 1
    **Explanation:** The component containing vertices 0, 1, and 2 is complete since there is an edge between every pair of two vertices. On the other hand, the component containing vertices 3, 4, and 5 is not complete since there is no edge between vertices 4 and 5. Thus, the number of complete components in this graph is 1.
    

**Constraints:**

  * `1 <= n <= 50`
  * `0 <= edges.length <= n * (n - 1) / 2`
  * `edges[i].length == 2`
  * `0 <= a_i, b_i <= n - 1`
  * `a_i != b_i`
  * There are no repeated edges.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2685_CountTheNumberOfCompleteComponents_Approach1_test.py`](../../../../../../test/python/arrays/lc_2685_count_the_number_of_complete_components/Solution2685_CountTheNumberOfCompleteComponents_Approach1_test.py) · [`Solution2685_CountTheNumberOfCompleteComponents_Approach2_test.py`](../../../../../../test/python/arrays/lc_2685_count_the_number_of_complete_components/Solution2685_CountTheNumberOfCompleteComponents_Approach2_test.py) · [`Solution2685_CountTheNumberOfCompleteComponents_Approach3_test.py`](../../../../../../test/python/arrays/lc_2685_count_the_number_of_complete_components/Solution2685_CountTheNumberOfCompleteComponents_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2685_CountTheNumberOfCompleteComponents_Approach1.py`](./Solution2685_CountTheNumberOfCompleteComponents_Approach1.py)

```python
class Solution2685_CountTheNumberOfCompleteComponents_Approach1:
    def countCompleteComponents(self, n: int, edges: List[List[int]]) -> int:
        # Adjacency lists for each vertex
        graph = [[] for _ in range(n)]
        # Map to store frequency of each unique adjacency list
        component_freq = defaultdict(int)

        # Initialize adjacency lists with self-loops
        for vertex in range(n):
            graph[vertex] = [vertex]

        # Build adjacency lists from edges
        for v1, v2 in edges:
            graph[v1].append(v2)
            graph[v2].append(v1)

        # Count frequency of each unique adjacency pattern
        for vertex in range(n):
            neighbors = tuple(sorted(graph[vertex]))
            component_freq[neighbors] += 1

        # Count complete components where size equals frequency
        return sum(
            1
            for neighbors, freq in component_freq.items()
            if len(neighbors) == freq
        )
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2685_CountTheNumberOfCompleteComponents_Approach2.py`](./Solution2685_CountTheNumberOfCompleteComponents_Approach2.py)

```python
class Solution2685_CountTheNumberOfCompleteComponents_Approach2:
    def countCompleteComponents(self, n: int, edges: List[List[int]]) -> int:
        # Adjacency lists for each vertex
        graph = defaultdict(list)

        # Build adjacency lists from edges
        for v1, v2 in edges:
            graph[v1].append(v2)
            graph[v2].append(v1)

        complete_count = 0
        visited = set()

        def _dfs(curr: int, info: list) -> None:
            visited.add(curr)
            info[0] += 1  # Increment vertex count
            info[1] += len(graph[curr])  # Add edges from current vertex

            # Explore unvisited neighbors
            for next_vertex in graph[curr]:
                if next_vertex not in visited:
                    _dfs(next_vertex, info)

        # Process each unvisited vertex
        for vertex in range(n):
            if vertex in visited:
                continue

            # info[0] = vertices count, info[1] = total edges count
            component_info = [0, 0]
            _dfs(vertex, component_info)

            # Check if component is complete - edges should be vertices * (vertices-1)
            if component_info[0] * (component_info[0] - 1) == component_info[1]:
                complete_count += 1

        return complete_count
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2685_CountTheNumberOfCompleteComponents_Approach3.py`](./Solution2685_CountTheNumberOfCompleteComponents_Approach3.py)

```python
class Solution2685_CountTheNumberOfCompleteComponents_Approach3:
    def countCompleteComponents(self, n: int, edges: list[list[int]]) -> int:
        # Create adjacency list representation of the graph
        graph = [[] for _ in range(n)]

        # Build graph from edges
        for u, v in edges:
            graph[u].append(v)
            graph[v].append(u)

        visited = [False] * n
        complete_components = 0

        # Process each unvisited vertex
        for vertex in range(n):
            if not visited[vertex]:
                # BFS to find all vertices in the current component
                component = []
                queue = [vertex]
                visited[vertex] = True

                while queue:
                    current = queue.pop(0)
                    component.append(current)

                    # Process neighbors
                    for neighbor in graph[current]:
                        if not visited[neighbor]:
                            queue.append(neighbor)
                            visited[neighbor] = True

                # Check if component is complete (all vertices have the right number of edges)
                is_complete = True
                for node in component:
                    if len(graph[node]) != len(component) - 1:
                        is_complete = False
                        break

                if is_complete:
                    complete_components += 1

        return complete_components
```
