[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #2737 — Find the Closest Marked Node (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/find-the-closest-marked-node/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution2737_FindTheClosestMarkedNode_Approach1_test.py`](../../../../../../test/python/graphs/lc_2737_find_the_closest_marked_node/Solution2737_FindTheClosestMarkedNode_Approach1_test.py) · [`Solution2737_FindTheClosestMarkedNode_Approach2_test.py`](../../../../../../test/python/graphs/lc_2737_find_the_closest_marked_node/Solution2737_FindTheClosestMarkedNode_Approach2_test.py) · [`Solution2737_FindTheClosestMarkedNode_Approach3_test.py`](../../../../../../test/python/graphs/lc_2737_find_the_closest_marked_node/Solution2737_FindTheClosestMarkedNode_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2737_FindTheClosestMarkedNode_Approach1.py`](./Solution2737_FindTheClosestMarkedNode_Approach1.py)

```python
class Solution2737_FindTheClosestMarkedNode_Approach1:
    def minimumDistance(
        self, n: int, edges: list[list[int]], s: int, marked: list[int]
    ) -> int:
        # Convert marked array to set for O(1) lookups
        mark_set = set(marked)

        # Build adjacency list representation of the graph
        adj = defaultdict(list)
        for u, v, w in edges:
            adj[u].append((v, w))

        # Distance dictionary initialized only for `s`
        dist = {s: 0}

        # Min heap prioritized by distance
        min_heap = [(0, s)]

        # Dijkstra's algorithm
        while min_heap:
            distance, node = heapq.heappop(min_heap)

            # Found a marked node, return its distance
            if node in mark_set:
                return dist[node]

            # Explore neighbors
            for next_node, weight in adj[node]:
                new_dist = distance + weight

                # If we found a shorter path, update and add to the priority queue
                if new_dist < dist.get(next_node, float("inf")):
                    dist[next_node] = new_dist
                    heapq.heappush(min_heap, (new_dist, next_node))

        # No path found to any marked node
        return -1
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2737_FindTheClosestMarkedNode_Approach2.py`](./Solution2737_FindTheClosestMarkedNode_Approach2.py)

```python
class Solution2737_FindTheClosestMarkedNode_Approach2:
    def minimumDistance(
        self, n: int, edges: list[list[int]], s: int, marked: list[int]
    ) -> int:
        # Initialize distances array with maximum values
        dist = [float("inf")] * n
        dist[s] = 0

        # Bellman-Ford algorithm: relax edges n-1 times
        for _ in range(n - 1):
            for from_node, to_node, weight in edges:
                # Relaxation step: if we can improve the path to 'to_node' via 'from_node'
                if (
                    dist[from_node] != float("inf")
                    and dist[from_node] + weight < dist[to_node]
                ):
                    dist[to_node] = dist[from_node] + weight

        # Find minimum distance to any marked node
        min_dist = min((dist[node] for node in marked), default=float("inf"))

        # Return -1 if no path exists, otherwise return the minimum distance
        return -1 if min_dist == float("inf") else min_dist
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2737_FindTheClosestMarkedNode_Approach3.py`](./Solution2737_FindTheClosestMarkedNode_Approach3.py)

```python
class Solution2737_FindTheClosestMarkedNode_Approach3:
    def minimumDistance(
        self, n: int, edges: list[list[int]], s: int, marked: list[int]
    ) -> int:
        # Adjacency list representation
        graph = defaultdict(list)

        # Build the graph
        for from_node, to_node, weight in edges:
            graph[from_node].append((to_node, weight))

        # Distance array
        dist = [float("inf")] * n
        dist[s] = 0

        queue = deque([s])

        # Track nodes in queue
        in_queue = [False] * n
        in_queue[s] = True

        while queue:
            current = queue.popleft()
            in_queue[current] = False

            # Explore neighbors
            for next_node, weight in graph[current]:
                # Relaxation step
                if dist[next_node] > dist[current] + weight:
                    dist[next_node] = dist[current] + weight

                    # Add to queue if not already in queue
                    if not in_queue[next_node]:
                        queue.append(next_node)
                        in_queue[next_node] = True

        # Find minimum distance to any marked node
        min_dist = min((dist[node] for node in marked), default=float("inf"))

        return -1 if min_dist == float("inf") else min_dist
```
