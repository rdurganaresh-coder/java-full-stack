[← Back to Dynamic Programming](../../README.md)

# 🧩 #1928 — Minimum Cost to Reach Destination in Time (Python)

## 📖 Problem Statement

There is a country of `n` cities numbered from `0` to `n - 1` where **all the cities are connected** by bi-directional roads. The roads are represented as a 2D integer array `edges` where `edges[i] = [x_i, y_i, time_i]` denotes a road between cities `x_i` and `y_i` that takes `time_i` minutes to travel. There may be multiple roads of differing travel times connecting the same two cities, but no road connects a city to itself.

Each time you pass through a city, you must pay a passing fee. This is represented as a **0-indexed** integer array `passingFees` of length `n` where `passingFees[j]` is the amount of dollars you must pay when you pass through city `j`.

In the beginning, you are at city `0` and want to reach city `n - 1` in `maxTime`**minutes or less**. The **cost** of your journey is the **summation of passing fees** for each city that you passed through at some moment of your journey (**including** the source and destination cities).

Given `maxTime`, `edges`, and `passingFees`, return _the**minimum cost** to complete your journey, or _`-1` _if you cannot complete it within_`maxTime` _minutes_.

**Example 1:**

![](../java/images/lc_1928_minimum_cost_to_reach_destination_in_time_img1.png)
    
    
    **Input:** maxTime = 30, edges = [[0,1,10],[1,2,10],[2,5,10],[0,3,1],[3,4,10],[4,5,15]], passingFees = [5,1,2,20,20,3]
    **Output:** 11
    **Explanation:** The path to take is 0 -> 1 -> 2 -> 5, which takes 30 minutes and has $11 worth of passing fees.
    

**Example 2:**

**![](../java/images/lc_1928_minimum_cost_to_reach_destination_in_time_img2.png)**
    
    
    **Input:** maxTime = 29, edges = [[0,1,10],[1,2,10],[2,5,10],[0,3,1],[3,4,10],[4,5,15]], passingFees = [5,1,2,20,20,3]
    **Output:** 48
    **Explanation:** The path to take is 0 -> 3 -> 4 -> 5, which takes 26 minutes and has $48 worth of passing fees.
    You cannot take path 0 -> 1 -> 2 -> 5 since it would take too long.
    

**Example 3:**
    
    
    **Input:** maxTime = 25, edges = [[0,1,10],[1,2,10],[2,5,10],[0,3,1],[3,4,10],[4,5,15]], passingFees = [5,1,2,20,20,3]
    **Output:** -1
    **Explanation:** There is no way to reach city 5 from city 0 within 25 minutes.
    

**Constraints:**

  * `1 <= maxTime <= 1000`
  * `n == passingFees.length`
  * `2 <= n <= 1000`
  * `n - 1 <= edges.length <= 1000`
  * `0 <= x_i, y_i <= n - 1`
  * `1 <= time_i <= 1000`
  * `1 <= passingFees[j] <= 1000`
  * The graph may contain multiple edges between two nodes.
  * The graph does not contain self loops.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1928_MinimumCostToReachDestinationInTime_Approach1_test.py`](../../../../../../test/python/dp/lc_1928_minimum_cost_to_reach_destination_in_time/Solution1928_MinimumCostToReachDestinationInTime_Approach1_test.py) · [`Solution1928_MinimumCostToReachDestinationInTime_Approach2_test.py`](../../../../../../test/python/dp/lc_1928_minimum_cost_to_reach_destination_in_time/Solution1928_MinimumCostToReachDestinationInTime_Approach2_test.py) · [`Solution1928_MinimumCostToReachDestinationInTime_Approach3_test.py`](../../../../../../test/python/dp/lc_1928_minimum_cost_to_reach_destination_in_time/Solution1928_MinimumCostToReachDestinationInTime_Approach3_test.py)

### 🐍 Python 1: Minimum Cost to Complete Journey with Time Constraint Using Dijkstra's Algorithm — [`Solution1928_MinimumCostToReachDestinationInTime_Approach1.py`](./Solution1928_MinimumCostToReachDestinationInTime_Approach1.py)

#### 📝 Explanation

**Intuition**

- The problem is essentially about finding the **shortest path** in a **weighted graph**, where the nodes represent cities, and the edges represent roads connecting these cities with certain travel times. The challenge here is that, in addition to the usual **distance or path cost**, we also have an additional **cost constraint**, i.e., the passing fee for each city you visit. You want to minimize this total cost while respecting the constraint on the total travel time.

- To solve this, we need to explore different paths from the starting city to the destination city, but we must ensure that:
  1. The **time** taken to travel doesn't exceed the `maxTime`.
  2. The **cost** of passing through the cities is minimized.

- This problem can be approached by using **Dijkstra's algorithm** with a slight modification:
  - Instead of just tracking the shortest distance to a node, we also track the **total cost** incurred from passing through the cities.
  - We maintain a priority queue to always process the path that has the minimum **cost** (and within the allowed **time**).

---

**Approach**

1. **Graph Representation**:
   We start by building an adjacency list (graph) where each node (city) is connected to its neighbors via roads (edges). Each edge has a travel time.

2. **Priority Queue**:
   We use a **min-heap (priority queue)** to always expand the node with the minimum total cost and time to reach it. This allows us to efficiently explore paths with lower costs first.

3. **Tracking Costs and Times**:
   - `costs[i]`: Tracks the minimum cost to reach city `i`. We initialize it to infinity for all cities except the starting city (city 0), which has a cost equal to its passing fee.
   - `times[i]`: Tracks the minimum time required to reach city `i`. We initialize it to `maxTime + 1` for all cities, except for city 0, which has a time of 0.

4. **Exploring Neighbors**:
   For each city, we explore all of its neighbors. For each neighboring city, we compute the new time and cost if we were to travel from the current city. If the new time exceeds `maxTime`, we skip that path. Otherwise, if the new cost is lower than the previously recorded cost for that city, we update the cost and time and add the neighbor to the priority queue for further exploration.

5. **Termination**:
   If we reach the destination city (`n - 1`), we return the total cost incurred to reach it. If no valid path exists within the time constraint, return `-1`.

---

**Complexity**

- **Time complexity**:
  The algorithm primarily operates by extracting elements from the priority queue and relaxing edges. The priority queue supports insertions and extractions in **O(log n)** time.
  Since we process each edge and each node at most once, the total time complexity is **O(E log V)**, where:
  - **E** is the number of edges (roads),
  - **V** is the number of vertices (cities).

- **Space complexity**:
  We store the graph in an adjacency list, which requires **O(E)** space. Additionally, we store the `costs`, `times`, and the priority queue, which requires **O(V)** space. Thus, the total space complexity is **O(V + E)**.

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-reach-destination-in-time/solutions/6558945/)_

```python
import heapq
from collections import defaultdict
from typing import List

class Solution1928_MinimumCostToReachDestinationInTime_Approach1:
    def minCost(self, maxTime: int, edges: List[List[int]], passingFees: List[int]) -> int:
        # Number of cities
        n = len(passingFees)

        # Create a graph to store cities and the time required to travel between them
        graph = defaultdict(list)

        # Fill the graph with the roads (edges)
        for u, v, time in edges:
            graph[u].append((v, time))
            graph[v].append((u, time))

        # Initialize cost array: costs[i] will hold the minimum cost to reach city i
        costs = [float("inf")] * n
        # Initialize time array: times[i] will hold the minimum time to reach city i
        times = [maxTime + 1] * n
        # Starting at city 0 with its passing fee
        times[0] = 0
        costs[0] = passingFees[0]

        # Min-heap (priority queue) to always expand the node with the least cost and time
        queue = [(passingFees[0], 0, 0)]  # (current total cost, current time, current city)

        while queue:
            # Pop the city with the smallest cost and time from the priority queue
            curr_cost, curr_time, curr_city = heapq.heappop(queue)

            # If we have reached the destination city (city n - 1), return the cost
            if curr_city == n - 1:
                return curr_cost

            # Explore all the neighboring cities (neighbors and the time to reach them)
            for next_city, travel_time in graph[curr_city]:
                # If traveling to the next city exceeds the maxTime, skip this path
                if curr_time + travel_time > maxTime:
                    continue

                # Calculate the new time and cost after moving to the next city
                new_time = curr_time + travel_time
                new_cost = curr_cost + passingFees[next_city]

                # If we find a cheaper way to reach next_city, update the cost and time
                if new_cost < costs[next_city] or new_time < times[next_city]:
                    costs[next_city] = new_cost
                    times[next_city] = new_time
                    # Push the updated city state into the priority queue
                    heapq.heappush(queue, (new_cost, new_time, next_city))

        # If we cannot reach the destination city within the allowed time, return -1
        return -1
```

### 🐍 Python 2: [C++ | Python] From 1D to 2D Dijkstra: Eliminating Sub-Optimal States Effortlessly — [`Solution1928_MinimumCostToReachDestinationInTime_Approach2.py`](./Solution1928_MinimumCostToReachDestinationInTime_Approach2.py)

#### 📝 Explanation

**Intuition**

Standard Dijkstra computes the shortest path based on a single metric. In this problem, we need to minimize total passing fees (`cost`) while satisfying a strict `maxTime` constraint.

Since `cost` is the primary objective to minimize, we use a min-priority queue ordered by `cost`. When extracting states from the priority queue, any state for a node $u$ with a time greater than or equal to a previously recorded time for $u$ is strictly dominated (it costs more or the same while taking more or equal time). Thus, tracking the minimum time required to reach each node allows us to prune sub-optimal paths efficiently.

---

**Approach**

1. **Graph Construction:** Build an adjacency list storing pairs of `(neighbor, travel_time)` for each node.
2. **Priority Queue:** Initialize a min-heap storing tuples of `(cost, time, node)`. Push the starting state `(passingFees[0], 0, 0)`.
3. **State Tracking:** Maintain an array `min_time` initialized to infinity, where `min_time[u]` stores the minimum time taken to reach node $u$ so far.
4. **Dijkstra Traversal:**
    - Pop `(cost, time, node)` from the min-heap.
    - If `node == n - 1`, return `cost` immediately (guaranteed minimal cost due to min-heap ordering).
    - If `time >= min_time[node]`, skip processing since a faster path with lower or equal cost has already been explored. Otherwise, update `min_time[node] = time`.
    - Iterate over all neighbors: if `time + edge_time <= maxTime`, push the updated `(cost + passingFees[nei], time + edge_time, nei)` into the heap.

5. **Fallback:** Return -1 if the target node is unreachable within `maxTime`.

---

**Complexity**

1. Time Complexity: $O((E \cdot \text{maxTime}) \log(N \cdot \text{maxTime}))$, where $N$ is the number of cities and $E$ is the number of edges. Each node can be pushed into the priority queue at most $\text{maxTime}$ times with different time values.
2. Space Complexity: $O(N \cdot \text{maxTime} + E)$ to store the graph adjacency list, `min_time` array, and priority queue states.

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-reach-destination-in-time/solutions/8480181/)_

```python
import heapq


class Solution1928_MinimumCostToReachDestinationInTime_Approach2:
    def minCost(
        self, maxTime: int, edges: list[list[int]], passingFees: list[int]
    ) -> int:
        length = len(passingFees)
        adj = [[] for _ in range(length)]

        for u, v, w in edges:
            adj[u].append((v, w))
            adj[v].append((u, w))

        minTime = [float("inf")] * length
        heap = [(passingFees[0], 0, 0)]

        while heap:
            cost, d, u = heapq.heappop(heap)

            if u == length - 1:
                return cost

            if d >= minTime[u]:
                continue

            minTime[u] = d

            for v, w in adj[u]:
                if d + w <= maxTime:
                    heapq.heappush(heap, (passingFees[v] + cost, d + w, v))

        return -1
```

### 🐍 Python 3: Minimum Cost to Reach Destination in Time-Dijkstra’s Algorithm & Time-Constrained Path Optimization. — [`Solution1928_MinimumCostToReachDestinationInTime_Approach3.py`](./Solution1928_MinimumCostToReachDestinationInTime_Approach3.py)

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

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-reach-destination-in-time/solutions/8142756/)_

```python
import heapq

class Solution1928_MinimumCostToReachDestinationInTime_Approach3:
    def minCost(self, maxTime: int, edges: List[List[int]], passingFees: List[int]) -> int:
        n = len(passingFees)

        # 1. Build the Sparse Connection Graph
        # Using an adjacency list to represent the sparse matrix W
        adj = [[] for _ in range(n)]
        for u, v, t in edges:
            adj[u].append((v, t))
            adj[v].append((u, t))

        # 2. Priority Queue: (current_cost, current_time, city)
        # We minimize cost first, then time.
        pq = [(passingFees[0], 0, 0)]

        # 3. Time-Boundary Manifold
        # min_time[city] = the best time achieved for THIS city at a 
        # certain cost. Pruning is key for 'Hard' efficiency.
        min_time = {i: float('inf') for i in range(n)}
        min_time[0] = 0

        while pq:
            cost, time, u = heapq.heappop(pq)

            # Pruning: If we reached this city at a worse time, skip.
            if time > maxTime:
                continue

            # Target Sink reached
            if u == n - 1:
                return cost

            for v, travel_time in adj[u]:
                new_time = time + travel_time
                if new_time <= maxTime:
                    # If this new path reaches city v faster than any 
                    # previous path with the same or lower cost.
                    if new_time < min_time[v]:
                        min_time[v] = new_time
                        heapq.heappush(pq, (cost + passingFees[v], new_time, v))

        return -1
```
