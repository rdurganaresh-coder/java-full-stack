[← Back to Arrays, Hashing & Greedy](../../README.md)

# 🧩 #3243 — Shortest Distance After Road Addition Queries I (Python)

## 📖 Problem Statement

You are given an integer `n` and a 2D integer array `queries`.

There are `n` cities numbered from `0` to `n - 1`. Initially, there is a **unidirectional** road from city `i` to city `i + 1` for all `0 <= i < n - 1`.

`queries[i] = [u_i, v_i]` represents the addition of a new **unidirectional** road from city `u_i` to city `v_i`. After each query, you need to find the **length** of the **shortest path** from city `0` to city `n - 1`.

Return an array `answer` where for each `i` in the range `[0, queries.length - 1]`, `answer[i]` is the _length of the shortest path_ from city `0` to city `n - 1` after processing the **first**`i + 1` queries.

**Example 1:**

**Input:** n = 5, queries = [[2,4],[0,2],[0,4]]

**Output:** [3,2,1]

**Explanation:**

![](../java/images/lc_3243_shortest_distance_after_road_addition_queries_i_img1.jpg)

After the addition of the road from 2 to 4, the length of the shortest path from 0 to 4 is 3.

![](../java/images/lc_3243_shortest_distance_after_road_addition_queries_i_img2.jpg)

After the addition of the road from 0 to 2, the length of the shortest path from 0 to 4 is 2.

![](../java/images/lc_3243_shortest_distance_after_road_addition_queries_i_img3.jpg)

After the addition of the road from 0 to 4, the length of the shortest path from 0 to 4 is 1.

**Example 2:**

**Input:** n = 4, queries = [[0,3],[0,2]]

**Output:** [1,1]

**Explanation:**

![](../java/images/lc_3243_shortest_distance_after_road_addition_queries_i_img4.jpg)

After the addition of the road from 0 to 3, the length of the shortest path from 0 to 3 is 1.

![](../java/images/lc_3243_shortest_distance_after_road_addition_queries_i_img5.jpg)

After the addition of the road from 0 to 2, the length of the shortest path remains 1.

**Constraints:**

  * `3 <= n <= 500`
  * `1 <= queries.length <= 500`
  * `queries[i].length == 2`
  * `0 <= queries[i][0] < queries[i][1] < n`
  * `1 < queries[i][1] - queries[i][0]`
  * There are no repeated roads among the queries.

---

## 🐍 Python Solutions

**Python tests:** [`Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach1_test.py`](../../../../../../test/python/arrays/lc_3243_shortest_distance_after_road_addition_queries_i/Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach1_test.py) · [`Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach2_test.py`](../../../../../../test/python/arrays/lc_3243_shortest_distance_after_road_addition_queries_i/Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach2_test.py) · [`Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach3_test.py`](../../../../../../test/python/arrays/lc_3243_shortest_distance_after_road_addition_queries_i/Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach1.py`](./Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach1.py)

```python
class Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach1:

    # Helper function to perform BFS and find the number of edges in the shortest path from node 0 to node n-1
    def bfs(self, n: int, adj_list: List[List[int]]) -> int:
        visited = [False] * n
        node_queue = deque()

        # Start BFS from node 0
        node_queue.append(0)
        visited[0] = True

        # Track the number of nodes in the current layer and the next layer
        current_layer_node_count = 1
        next_layer_node_count = 0
        # Initialize layers explored count
        layers_explored = 0

        # Perform BFS until the queue is empty
        while node_queue:
            # Process nodes in the current layer
            for _ in range(current_layer_node_count):
                current_node = node_queue.popleft()

                # Check if we reached the destination node
                if current_node == n - 1:
                    return layers_explored  # Return the number of edges in the shortest path

                # Explore all adjacent nodes
                for neighbor in adj_list[current_node]:
                    if visited[neighbor]:
                        continue
                    node_queue.append(
                        neighbor
                    )  # Add neighbor to the queue for exploration
                    next_layer_node_count += (
                        1  # Increment the count of nodes in the next layer
                    )
                    visited[neighbor] = True

            # Move to the next layer
            current_layer_node_count = next_layer_node_count
            next_layer_node_count = 0  # Reset next layer count
            layers_explored += 1  # Increment the layer count after processing the current layer

        return -1  # Algorithm will never reach this point

    def shortestDistanceAfterQueries(
        self, n: int, queries: List[List[int]]
    ) -> List[int]:
        answer = []
        adj_list = [[] for _ in range(n)]

        # Initialize the graph with edges between consecutive nodes
        for i in range(n - 1):
            adj_list[i].append(i + 1)

        # Process each query to add new roads
        for road in queries:
            u, v = road
            adj_list[u].append(v)  # Add road from u to v
            # Perform BFS to find the shortest path after adding the new road
            answer.append(self.bfs(n, adj_list))

        return answer
```

### 🐍 Python 2: Official Editorial #2 — [`Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach2.py`](./Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach2.py)

```python
class Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach2:
    # Recursive function to find the minimum distance from the current node to
    # the destination node (n-1)
    def find_min_distance(self, adj_list, n, current_node, dp):
        # We've reached the destination node
        if current_node == n - 1:
            return 0

        # If this node has already been computed, return the stored value
        if dp[current_node] != -1:
            return dp[current_node]

        min_distance = n

        for neighbor in adj_list[current_node]:
            # Recursively find the minimum distance from the neighbor to the destination
            min_distance = min(
                min_distance,
                self.find_min_distance(adj_list, n, neighbor, dp) + 1,
            )

        # Store the computed minimum distance in the dp array and return it
        dp[current_node] = min_distance
        return min_distance

    def shortestDistanceAfterQueries(self, n, queries):
        dp = [-1] * n  # DP array to store minimum distances from each node
        adj_list = [[] for _ in range(n)]

        # Initialize the graph with edges between consecutive nodes
        for i in range(n - 1):
            adj_list[i].append(i + 1)

        answer = []

        # Process each query to add new edges
        for road in queries:
            u = road[0]
            v = road[1]

            # Add the directed edge from u to v
            adj_list[u].append(v)

            # Find the minimum distance from the starting node (0) to the destination (n-1)
            answer.append(self.find_min_distance(adj_list, n, 0, dp))

            # Clear and reset the dp array
            dp = [-1] * n

        return answer  # Return the results for each query
```

### 🐍 Python 3: Official Editorial #3 — [`Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach3.py`](./Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach3.py)

```python
class Solution3243_ShortestDistanceAfterRoadAdditionQueriesI_Approach3:
    # Function to find the minimum distance from node 0 to node n-1
    def find_min_distance(self, adj_list, n):
        dp = [0] * n
        dp[n - 1] = 0  # Base case: distance to destination (n-1) is 0

        # Iterate from the second last node down to the first node
        for current_node in range(n - 2, -1, -1):
            min_distance = n
            # Explore neighbors to find the minimum distance
            for neighbor in adj_list[current_node]:
                min_distance = min(min_distance, dp[neighbor] + 1)
            # Store the calculated distance for the current node
            dp[current_node] = min_distance

        return dp[0]

    def shortestDistanceAfterQueries(self, n, queries):
        answer = []
        adj_list = [[] for _ in range(n)]

        # Initialize edges between consecutive nodes
        for i in range(n - 1):
            adj_list[i].append(i + 1)

        # Process each query to add new edges
        for road in queries:
            u, v = road[0], road[1]
            adj_list[u].append(v)  # Add the directed edge from u to v

            # Calculate the minimum distance after adding the new edge
            answer.append(self.find_min_distance(adj_list, n))

        return answer
```
