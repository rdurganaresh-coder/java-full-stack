[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #1786 — Number of Restricted Paths From First to Last Node (Python)

## 📖 Problem Statement

There is an undirected weighted connected graph. You are given a positive integer `n` which denotes that the graph has `n` nodes labeled from `1` to `n`, and an array `edges` where each `edges[i] = [u_i, v_i, weight_i]` denotes that there is an edge between nodes `u_i` and `v_i` with weight equal to `weight_i`.

A path from node `start` to node `end` is a sequence of nodes `[z_0, z_1,_ z_2, ..., z_k]` such that `z_0 = start` and `z_k = end` and there is an edge between `z_i` and `z_i+1` where `0 <= i <= k-1`.

The distance of a path is the sum of the weights on the edges of the path. Let `distanceToLastNode(x)` denote the shortest distance of a path between node `n` and node `x`. A **restricted path** is a path that also satisfies that `distanceToLastNode(z_i) > distanceToLastNode(z_i+1)` where `0 <= i <= k-1`.

Return _the number of restricted paths from node_ `1` _to node_ `n`. Since that number may be too large, return it **modulo** `10^9 + 7`.

**Example 1:**

![](../java/images/lc_1786_number_of_restricted_paths_from_first_to_last_node_img1.png)
    
    
    **Input:** n = 5, edges = [[1,2,3],[1,3,3],[2,3,1],[1,4,2],[5,2,2],[3,5,1],[5,4,10]]
    **Output:** 3
    **Explanation:** Each circle contains the node number in black and its distanceToLastNode value in blue. The three restricted paths are:
    1) 1 --> 2 --> 5
    2) 1 --> 2 --> 3 --> 5
    3) 1 --> 3 --> 5
    

**Example 2:**

![](../java/images/lc_1786_number_of_restricted_paths_from_first_to_last_node_img2.png)
    
    
    **Input:** n = 7, edges = [[1,3,1],[4,1,2],[7,3,4],[2,5,3],[5,6,1],[6,7,2],[7,5,3],[2,6,4]]
    **Output:** 1
    **Explanation:** Each circle contains the node number in black and its distanceToLastNode value in blue. The only restricted path is 1 --> 3 --> 7.
    

**Constraints:**

  * `1 <= n <= 2 * 10^4`
  * `n - 1 <= edges.length <= 4 * 10^4`
  * `edges[i].length == 3`
  * `1 <= u_i, v_i <= n`
  * `u_i != v_i`
  * `1 <= weight_i <= 10^5`
  * There is at most one edge between any two nodes.
  * There is at least one path between any two nodes.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach1_test.py`](../../../../../../test/python/graphs/lc_1786_number_of_restricted_paths_from_first_to_last_node/Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach1_test.py) · [`Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach2_test.py`](../../../../../../test/python/graphs/lc_1786_number_of_restricted_paths_from_first_to_last_node/Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach2_test.py) · [`Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach3_test.py`](../../../../../../test/python/graphs/lc_1786_number_of_restricted_paths_from_first_to_last_node/Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach3_test.py)

### 🐍 Python 1: Python3 | Optimal Dijkstra's Algorithm + Dynamic Programming Solution 🔥🔥🔥 — [`Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach1.py`](./Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach1.py)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
I used a Dijkstra's Algorithm + Dynamic Programming approach .

We first start by building a graph, where we point it both ways when we store them. Then we create a `dist` list where it contains the minimum distance traveling from each node to another, and build our `heap`.

While our `heap` isn't empty, we will pop out of it. If the current distant is greater than what was stored in `dist`, it means it is out of date, so we just skip it.

For each `next_node` and their `weight` in `graph[node]`, we calculate their new distant. If the new distant is less than what is stored, meaning it is better, we will update `dist` and push it into the heap.

Then we use DP to find the numbers of paths. However, we need to build `nodes` list, that way as we iterate, we have our nodes sorted in an ascending order. We only update `dp` if `dist[u]` is greater than `dist[v]`.

We return `dp[1]` as our final result in the end.
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(ElogV + VlogV + E)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(E + V)$$
**PLEASE UPVOTE IF THIS WAS HELPFUL!!!**

_Explanation source: [original post](https://leetcode.com/problems/number-of-restricted-paths-from-first-to-last-node/solutions/8164752/)_

```python
class Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach1:
    def countRestrictedPaths(self, n: int, edges: List[List[int]]) -> int:
        mod = 10**9 + 7
        graph = {}
        for u, v, w in edges:
            if u not in graph:
                graph[u] = []
            graph[u].append((v, w))
            if v not in graph:
                graph[v] = []
            graph[v].append((u, w))

        dist = [float('inf')] * (n + 1)
        dist[n] = 0
        heap = []
        heapq.heappush(heap, (0, n))

        while heap:
            curr_dist, node = heapq.heappop(heap)
            if curr_dist > dist[node]:
                continue
            for next_node, weight in graph.get(node, []):
                new_dist = weight + curr_dist
                if new_dist < dist[next_node]:
                    dist[next_node] = new_dist
                    heapq.heappush(heap, (new_dist, next_node))

        dp = [0] * (n + 1)
        dp[n] = 1
        nodes = list(range(1, n+1))
        nodes.sort(key=lambda x: dist[x])
        for u in nodes:
            for v, w in graph.get(u, []):
                if dist[u] > dist[v]:
                    dp[u] = (dp[u] + dp[v]) % mod
        return dp[1]
```

### 🐍 Python 2: Python | C++ DIjkstra + TopologicaSorting + DP — [`Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach2.py`](./Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach2.py)

#### 📝 Explanation

Interviews be like:
- How many algorithms do you want?
- Yes
**Complexity**

- Time complexity: O((V + E)logV + V + V)
- Space complexity: O(V)

_Explanation source: [original post](https://leetcode.com/problems/number-of-restricted-paths-from-first-to-last-node/solutions/7176242/)_

```python
class Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach2:
    def dijkstra(self, source: int, edges: list[list[int]], costs: list[int]) -> None:
        adj_list: dict[int, list[tuple[int, int]]] = defaultdict(list)
        for u, v, c in edges:
            adj_list[u].append((v, c))
            adj_list[v].append((u, c))
        min_heap: list[tuple[int, int]] = [(0, source)]
        while min_heap:
            cost, vertex = heapq.heappop(min_heap)
            for neighbor, price in adj_list[vertex]:
                next_cost: int = cost + price
                if next_cost >= costs[neighbor]: continue
                costs[neighbor] = next_cost
                heapq.heappush(min_heap, (next_cost, neighbor))

    def countRestrictedPaths(self, n: int, edges: List[List[int]]) -> int:
        costs: list[int] = [float('inf')] * (n + 1)
        costs[n] = 0
        self.dijkstra(n, edges, costs)
        in_degree: list[int] = [0] * (n + 1)
        adj_list: dict[int, list[int]] = defaultdict(list)
        for u, v, c in edges:
            if costs[u] > costs[v]:
                in_degree[v] += 1
                adj_list[u].append(v)
            elif costs[v] > costs[u]:
                in_degree[u] += 1
                adj_list[v].append(u)
        nodes: list[int] = deque()
        for vertex in range(1, n + 1):
            if in_degree[vertex]: continue
            nodes.append(vertex)
        topological_order: list[int] = []
        while nodes:
            node: int = nodes.popleft()
            topological_order.append(node)
            for neighbor in adj_list[node]:
                in_degree[neighbor] -= 1
                if not in_degree[neighbor]: nodes.append(neighbor)
        dp: list[int] = [0] * (n + 1)
        dp[1] = 1
        mod: int = 10**9 + 7
        for vertex in topological_order:
            for neighbor in adj_list[vertex]:
                dp[neighbor] = (dp[neighbor] + dp[vertex]) % mod
        return dp[n]
```

### 🐍 Python 3: Python3 - Dijkstra + Memoization — [`Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach3.py`](./Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach3.py)

```python
class Solution1786_NumberOfRestrictedPathsFromFirstToLastNode_Approach3:
    def countRestrictedPaths(self, n: int, edges: List[List[int]]) -> int:
        graph = defaultdict(list)
        for u,v,w in edges:
            graph[u].append((v,w))
            graph[v].append((u,w))

        def dijkstra(start, graph):
            dist = {i : float('inf') for i in range(1,n+1)}
            dist[start] = 0
            pq = [(0, start)]

            while pq:
                dis, node = heapq.heappop(pq)

                if dis > dist[node]:
                    continue

                for nei, w in graph[node]:
                    new_dis = dis + w
                    if new_dis < dist[nei]:
                        dist[nei] = new_dis
                        heapq.heappush(pq, (new_dis, nei))
            return dist

        shortest_path = dijkstra(n, graph)
        count = 0
        MOD = 10**9 + 7
        memo = {}

        def dfs(node):
            if node == n:
                return 1

            if node in memo:
                return memo[node]

            cnt = 0
            for nei, _ in graph[node]:
                if shortest_path[node] > shortest_path[nei]:
                    cnt = (cnt + dfs(nei)) % MOD

            memo[node] = cnt
            return memo[node]

        return dfs(1)
```
