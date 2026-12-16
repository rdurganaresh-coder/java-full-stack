[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #2608 — Shortest Cycle in a Graph (Python)

## 📖 Problem Statement

There is a **bi-directional** graph with `n` vertices, where each vertex is labeled from `0` to `n - 1`. The edges in the graph are represented by a given 2D integer array `edges`, where `edges[i] = [u_i, v_i]` denotes an edge between vertex `u_i` and vertex `v_i`. Every vertex pair is connected by at most one edge, and no vertex has an edge to itself.

Return _the length of the**shortest** cycle in the graph_. If no cycle exists, return `-1`.

A cycle is a path that starts and ends at the same node, and each edge in the path is used only once.

**Example 1:**

![](../java/images/lc_2608_shortest_cycle_in_a_graph_img1.png)
    
    
    **Input:** n = 7, edges = [[0,1],[1,2],[2,0],[3,4],[4,5],[5,6],[6,3]]
    **Output:** 3
    **Explanation:** The cycle with the smallest length is : 0 -> 1 -> 2 -> 0 
    

**Example 2:**

![](../java/images/lc_2608_shortest_cycle_in_a_graph_img2.png)
    
    
    **Input:** n = 4, edges = [[0,1],[0,2]]
    **Output:** -1
    **Explanation:** There are no cycles in this graph.
    

**Constraints:**

  * `2 <= n <= 1000`
  * `1 <= edges.length <= 1000`
  * `edges[i].length == 2`
  * `0 <= u_i, v_i < n`
  * `u_i != v_i`
  * There are no repeated edges.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2608_ShortestCycleInAGraph_Approach1_test.py`](../../../../../../test/python/arrays/lc_2608_shortest_cycle_in_a_graph/Solution2608_ShortestCycleInAGraph_Approach1_test.py) · [`Solution2608_ShortestCycleInAGraph_Approach2_test.py`](../../../../../../test/python/arrays/lc_2608_shortest_cycle_in_a_graph/Solution2608_ShortestCycleInAGraph_Approach2_test.py)

### 🐍 Python 1: Graph + BFS solution [EXPLAINED] — [`Solution2608_ShortestCycleInAGraph_Approach1.py`](./Solution2608_ShortestCycleInAGraph_Approach1.py)

#### 📝 Explanation

**Intuition**

Find the shortest cycle in an undirected graph. A cycle is a path where the first and last nodes are the same, and no edge is repeated. The goal is to detect this cycle in the shortest possible length. We can use a Breadth-First Search (BFS) approach to explore the graph. Starting from each node, we perform BFS to check for a cycle, updating the minimum cycle length whenever a cycle is found.

**Approach**

I've used BFS to explore the graph from every node, keeping track of the distance from the start node and its parent to avoid backtracking. If we find a node that has been visited and is not the parent of the current node, we've found a cycle. We calculate the cycle length and update the shortest cycle length accordingly. The graph is represented using an adjacency list, and we use a queue to manage the BFS traversal.

**Complexity**

- Time complexity:
O(n+m), where n is the number of nodes and m is the number of edges. This is because we perform BFS once for each node, and BFS explores all the nodes and edges.

- Space complexity:
O(n+m) because we store the graph in an adjacency list, and we also maintain an array for distances and visited nodes during BFS. The queue used in BFS also takes space proportional to the number of nodes.

_Explanation source: [original post](https://leetcode.com/problems/shortest-cycle-in-a-graph/solutions/6203153/)_

```python
from collections import deque

class Solution2608_ShortestCycleInAGraph_Approach1:
    def __init__(self):
        self.min_len = float('inf')

    def find_min_cycle(self, adj, cur, visit):
        dis = [-1] * len(visit)
        Q = deque([(cur, -1)])  # (node, parent)
        visit[cur] = 0
        dis[cur] = 0

        while Q:
            t, p = Q.popleft()

            cur_dis = dis[t]

            for neighbor in adj[t]:
                if neighbor == p:
                    continue
                elif dis[neighbor] != -1:
                    self.min_len = min(self.min_len, dis[neighbor] + dis[t] + 1)
                    continue

                dis[neighbor] = cur_dis + 1
                Q.append((neighbor, t))

    def findShortestCycle(self, n, edges):
        visit = [-1] * n
        adj = [[] for _ in range(n)]

        for u, v in edges:
            adj[u].append(v)
            adj[v].append(u)

        for i in range(n):
            if visit[i] == -1:
                self.find_min_cycle(adj, i, visit)

        return self.min_len if self.min_len != float('inf') else -1
```

### 🐍 Python 2: Solve Shortest cycle in the Graph using BFS — [`Solution2608_ShortestCycleInAGraph_Approach2.py`](./Solution2608_ShortestCycleInAGraph_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The inituition here is to use the BFS

**Approach**

<!-- Describe your approach to solving the problem. -->
for each neighbor visited in the Graph calculate the distance
and also keep track of the Parent. and append the neighbor to the queue to explore its childs . finally calculate the min len if the cycle is found .
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
O(V+E) because we need to visit all the nodes in teh graph

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
O(N)

_Explanation source: [original post](https://leetcode.com/problems/shortest-cycle-in-a-graph/solutions/7362518/)_

```python
class Solution2608_ShortestCycleInAGraph_Approach2:
    def findShortestCycle(self, n: int, edges: List[List[int]]) -> int:
        #Build adjacency list 

        graph = [[] for _ in range(n)]
        for u, v in edges:
            graph[u].append(v)
            graph[v].append(u)

        min_cycle = float("inf")

        for start in range(n):
            dist = [-1] * n 
            parent = [-1] * n 
            dist[start] = 0 

            queue = deque([start])

            while queue:
                curr = queue.popleft()
                for neighbor in graph[curr]:
                    if dist[neighbor] == -1:
                        dist[neighbor] = dist[curr]+1
                        parent[neighbor] = curr
                        queue.append(neighbor)
                    else:
                        if parent[curr] != neighbor:
                            cycle_length = dist[curr] + dist[neighbor] + 1
                            min_cycle  = min(min_cycle ,cycle_length)

        return min_cycle if min_cycle != float('inf') else -1
```
