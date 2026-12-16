[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #1976 — Number of Ways to Arrive at Destination (Python)

## 📖 Problem Statement

You are in a city that consists of `n` intersections numbered from `0` to `n - 1` with **bi-directional** roads between some intersections. The inputs are generated such that you can reach any intersection from any other intersection and that there is at most one road between any two intersections.

You are given an integer `n` and a 2D integer array `roads` where `roads[i] = [u_i, v_i, time_i]` means that there is a road between intersections `u_i` and `v_i` that takes `time_i` minutes to travel. You want to know in how many ways you can travel from intersection `0` to intersection `n - 1` in the **shortest amount of time**.

Return _the**number of ways** you can arrive at your destination in the **shortest amount of time**_. Since the answer may be large, return it **modulo** `10^9 + 7`.

**Example 1:**

![](../java/images/lc_1976_number_of_ways_to_arrive_at_destination_img1.png)
    
    
    **Input:** n = 7, roads = [[0,6,7],[0,1,2],[1,2,3],[1,3,3],[6,3,3],[3,5,1],[6,5,1],[2,5,1],[0,4,5],[4,6,2]]
    **Output:** 4
    **Explanation:** The shortest amount of time it takes to go from intersection 0 to intersection 6 is 7 minutes.
    The four ways to get there in 7 minutes are:
    - 0 ➝ 6
    - 0 ➝ 4 ➝ 6
    - 0 ➝ 1 ➝ 2 ➝ 5 ➝ 6
    - 0 ➝ 1 ➝ 3 ➝ 5 ➝ 6
    

**Example 2:**
    
    
    **Input:** n = 2, roads = [[1,0,10]]
    **Output:** 1
    **Explanation:** There is only one way to go from intersection 0 to intersection 1, and it takes 10 minutes.
    

**Constraints:**

  * `1 <= n <= 200`
  * `n - 1 <= roads.length <= n * (n - 1) / 2`
  * `roads[i].length == 3`
  * `0 <= u_i, v_i <= n - 1`
  * `1 <= time_i <= 10^9`
  * `u_i != v_i`
  * There is at most one road connecting any two intersections.
  * You can reach any intersection from any other intersection.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1976_NumberOfWaysToArriveAtDestination_Approach1_test.py`](../../../../../../test/python/graphs/lc_1976_number_of_ways_to_arrive_at_destination/Solution1976_NumberOfWaysToArriveAtDestination_Approach1_test.py) · [`Solution1976_NumberOfWaysToArriveAtDestination_Approach2_test.py`](../../../../../../test/python/graphs/lc_1976_number_of_ways_to_arrive_at_destination/Solution1976_NumberOfWaysToArriveAtDestination_Approach2_test.py) · [`Solution1976_NumberOfWaysToArriveAtDestination_Approach3_test.py`](../../../../../../test/python/graphs/lc_1976_number_of_ways_to_arrive_at_destination/Solution1976_NumberOfWaysToArriveAtDestination_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1976_NumberOfWaysToArriveAtDestination_Approach1.py`](./Solution1976_NumberOfWaysToArriveAtDestination_Approach1.py)

```python
class Solution1976_NumberOfWaysToArriveAtDestination_Approach1:
    def countPaths(self, n: int, roads: list[list[int]]) -> int:
        MOD = 1_000_000_007

        # Build adjacency list
        graph = [[] for _ in range(n)]
        for start_node, end_node, travel_time in roads:
            graph[start_node].append((end_node, travel_time))
            graph[end_node].append((start_node, travel_time))

        # Min-Heap (priority queue) for Dijkstra
        min_heap = [(0, 0)]  # (time, node)
        # Store shortest time to each node
        shortest_time = [float("inf")] * n
        # Number of ways to reach each node in shortest time
        path_count = [0] * n

        shortest_time[0] = 0  # Distance to source is 0
        path_count[0] = 1  # 1 way to reach node 0

        while min_heap:
            curr_time, curr_node = heapq.heappop(min_heap)
            # Skip outdated distances
            if curr_time > shortest_time[curr_node]:
                continue

            for neighbor_node, road_time in graph[curr_node]:
                # Found a new shortest path → Update shortest time and reset path count
                if curr_time + road_time < shortest_time[neighbor_node]:
                    shortest_time[neighbor_node] = curr_time + road_time
                    path_count[neighbor_node] = path_count[curr_node]
                    heapq.heappush(
                        min_heap, (shortest_time[neighbor_node], neighbor_node)
                    )

                # Found another way with the same shortest time → Add to path count
                elif curr_time + road_time == shortest_time[neighbor_node]:
                    path_count[neighbor_node] = (
                        path_count[neighbor_node] + path_count[curr_node]
                    ) % MOD

        return path_count[n - 1]
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1976_NumberOfWaysToArriveAtDestination_Approach2.py`](./Solution1976_NumberOfWaysToArriveAtDestination_Approach2.py)

```python
class Solution1976_NumberOfWaysToArriveAtDestination_Approach2:
    MOD = 1_000_000_007

    def countPaths(self, n: int, roads: list[list[int]]) -> int:
        # dp[src][dest][0] stores the minimum time between src and dest
        # dp[src][dest][1] stores the number of ways to reach dest from src
        # with the minimum time
        dp = [[[0, 0] for _ in range(n)] for _ in range(n)]

        # Initialize the dp table
        for src in range(n):
            for dest in range(n):
                if src != dest:
                    # Set a large initial time
                    dp[src][dest][0] = int(1e12)
                    # No paths yet
                    dp[src][dest][1] = 0
                else:
                    # Distance from a node to itself is 0
                    dp[src][dest][0] = 0
                    # Only one trivial way (staying at the node)
                    dp[src][dest][1] = 1

        # Initialize direct roads from the input
        for start_node, end_node, travel_time in roads:
            dp[start_node][end_node][0] = travel_time
            dp[end_node][start_node][0] = travel_time
            # There is one direct path
            dp[start_node][end_node][1] = 1
            # Since the roads are bidirectional
            dp[end_node][start_node][1] = 1

        # Apply the Floyd-Warshall algorithm to compute shortest paths
        # Intermediate node
        for mid in range(n):
            # Starting node
            for src in range(n):
                # Destination node
                for dest in range(n):
                    # Avoid self-loops
                    if src != mid and dest != mid:
                        new_time = dp[src][mid][0] + dp[mid][dest][0]

                        if new_time < dp[src][dest][0]:
                            # Found a shorter path
                            dp[src][dest][0] = new_time
                            dp[src][dest][1] = (
                                dp[src][mid][1] * dp[mid][dest][1]
                            ) % self.MOD
                        elif new_time == dp[src][dest][0]:

                            # Another way to achieve the same shortest time
                            dp[src][dest][1] = (
                                dp[src][dest][1]
                                + dp[src][mid][1] * dp[mid][dest][1]
                            ) % self.MOD

        # Return the number of shortest paths from node (n-1) to node 0
        return dp[n - 1][0][1]
```

### 🐍 Python 3: ✔️ DP + Dijkstra | Python | C++ | Java | JS | C# | Go | Rust | Kotlin — [`Solution1976_NumberOfWaysToArriveAtDestination_Approach3.py`](./Solution1976_NumberOfWaysToArriveAtDestination_Approach3.py)

#### 📝 Explanation

**SUPPORT BY UPVOTING THE POST ⬆️**

**Intuition**

This problem combines the shortest path algorithm with counting the number of ways to reach a destination using the shortest path. We use **Dijkstra's algorithm** to find the shortest paths and simultaneously count how many different ways we can reach each node with the current shortest distance.

**Approach**

1. **Build the Graph:** Create an adjacency list representation of the graph where for each node, we store its neighbors and the time to reach them.
2. **Initialize:**
    - Create a `dist` array to store the shortest distance to each node (initially infinity, except dist[0] = 0)
    - Create a `ways` array to count the number of ways to reach each node via the shortest path (initially ways[0] = 1, others = 0)
3. **Dijkstra's Algorithm with DP:**
    - Use a priority queue to explore nodes in order of increasing distance
    - For each node, look at all its neighbors
    - If we find a shorter path to a neighbor, update its distance and reset its count of ways
    - If we find a path of equal length, add the current node's count to the neighbor's count
4. **Result:** After the algorithm completes, `ways[n-1]` contains the number of shortest paths from node 0 to node n-1.

The **dynamic programming** aspect comes from how we update the `ways` array. For each node, the number of ways to reach it is the sum of the ways to reach all its predecessors in the shortest path.

**Complexity**

- Time Complexity: `O(E log V)`, where `E` is the number of edges (roads) and `V` is the number of vertices (intersections).

- Space complexity: `O(V + E)`.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-arrive-at-destination/solutions/6568355/)_

```python
class Solution1976_NumberOfWaysToArriveAtDestination_Approach3:
    def countPaths(self, n: int, roads: List[List[int]]) -> int:
        graph = [[] for _ in range(n)]
        for u, v, time in roads:
            graph[u].append((v, time))
            graph[v].append((u, time))

        dist = [float('inf')] * n
        ways = [0] * n

        dist[0] = 0
        ways[0] = 1

        pq = [(0, 0)]

        MOD = 10**9 + 7

        # Dijkstra's algorithm
        while pq:
            d, node = heapq.heappop(pq)

            if d > dist[node]:
                continue

            for neighbor, time in graph[node]:
                if dist[node] + time < dist[neighbor]:
                    dist[neighbor] = dist[node] + time
                    ways[neighbor] = ways[node]
                    heapq.heappush(pq, (dist[neighbor], neighbor))
                elif dist[node] + time == dist[neighbor]:
                    ways[neighbor] = (ways[neighbor] + ways[node]) % MOD

        return ways[n-1]
```
