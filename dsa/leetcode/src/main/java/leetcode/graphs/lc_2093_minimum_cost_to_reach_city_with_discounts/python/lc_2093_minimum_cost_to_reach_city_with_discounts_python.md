[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #2093 — Minimum Cost to Reach City With Discounts (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/minimum-cost-to-reach-city-with-discounts/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution2093_MinimumCostToReachCityWithDiscounts_Approach1_test.py`](../../../../../../test/python/graphs/lc_2093_minimum_cost_to_reach_city_with_discounts/Solution2093_MinimumCostToReachCityWithDiscounts_Approach1_test.py) · [`Solution2093_MinimumCostToReachCityWithDiscounts_Approach2_test.py`](../../../../../../test/python/graphs/lc_2093_minimum_cost_to_reach_city_with_discounts/Solution2093_MinimumCostToReachCityWithDiscounts_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2093_MinimumCostToReachCityWithDiscounts_Approach1.py`](./Solution2093_MinimumCostToReachCityWithDiscounts_Approach1.py)

```python
class Solution2093_MinimumCostToReachCityWithDiscounts_Approach1:
    def minimumCost(
        self, n: int, highways: List[List[int]], discounts: int
    ) -> int:
        # Construct the graph from the given highways array
        graph = [[] for _ in range(n)]
        for highway in highways:
            u, v, toll = highway
            graph[u].append((v, toll))
            graph[v].append((u, toll))

        # Min-heap priority queue to store tuples of (cost, city, discounts used)
        pq = [(0, 0, 0)]  # Start from city 0 with cost 0 and 0 discounts used

        # 2D array to track minimum distance to each city with a given number of discounts used
        dist = [[float("inf")] * (discounts + 1) for _ in range(n)]
        dist[0][0] = 0

        visited = [[False] * (discounts + 1) for _ in range(n)]

        while pq:
            current_cost, city, discounts_used = heapq.heappop(pq)

            # Skip processing if already visited with the same number of discounts used
            if visited[city][discounts_used]:
                continue
            visited[city][discounts_used] = True

            # Explore all neighbors of the current city
            for neighbor, toll in graph[city]:

                # Case 1: Move to the neighbor without using a discount
                if current_cost + toll < dist[neighbor][discounts_used]:
                    dist[neighbor][discounts_used] = current_cost + toll
                    heapq.heappush(
                        pq,
                        (
                            dist[neighbor][discounts_used],
                            neighbor,
                            discounts_used,
                        ),
                    )

                # Case 2: Move to the neighbor using a discount if available
                if discounts_used < discounts:
                    new_cost_with_discount = current_cost + toll // 2
                    if (
                        new_cost_with_discount
                        < dist[neighbor][discounts_used + 1]
                    ):
                        dist[neighbor][
                            discounts_used + 1
                        ] = new_cost_with_discount
                        heapq.heappush(
                            pq,
                            (
                                new_cost_with_discount,
                                neighbor,
                                discounts_used + 1,
                            ),
                        )

        # Find the minimum cost to reach city n-1 with any number of discounts used
        min_cost = min(dist[n - 1])
        return -1 if min_cost == float("inf") else min_cost
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2093_MinimumCostToReachCityWithDiscounts_Approach2.py`](./Solution2093_MinimumCostToReachCityWithDiscounts_Approach2.py)

```python
class Solution2093_MinimumCostToReachCityWithDiscounts_Approach2:
    def minimumCost(
        self, n: int, highways: List[List[int]], discounts: int
    ) -> int:
        # Construct the graph from the given highways array
        graph = [[] for _ in range(n)]
        for highway in highways:
            u, v, toll = highway
            graph[u].append((v, toll))
            graph[v].append((u, toll))

        # Min-heap priority queue to store tuples of (cost, city, discounts used)
        pq = [(0, 0, 0)]  # Start from city 0 with cost 0 and 0 discounts used

        # 2D array to track minimum distance to each city with a given number of discounts used
        dist = [[float("inf")] * (discounts + 1) for _ in range(n)]
        dist[0][0] = 0

        while pq:
            current_cost, city, discounts_used = heapq.heappop(pq)

            # If this cost is already higher than the known minimum, skip it
            if current_cost > dist[city][discounts_used]:
                continue

            # Explore all neighbors of the current city
            for neighbor, toll in graph[city]:
                # Case 1: Move to the neighbor without using a discount
                if current_cost + toll < dist[neighbor][discounts_used]:
                    dist[neighbor][discounts_used] = current_cost + toll
                    heapq.heappush(
                        pq,
                        (
                            dist[neighbor][discounts_used],
                            neighbor,
                            discounts_used,
                        ),
                    )

                # Case 2: Move to the neighbor using a discount if available
                if discounts_used < discounts:
                    new_cost_with_discount = current_cost + toll // 2
                    if (
                        new_cost_with_discount
                        < dist[neighbor][discounts_used + 1]
                    ):
                        dist[neighbor][
                            discounts_used + 1
                        ] = new_cost_with_discount
                        heapq.heappush(
                            pq,
                            (
                                new_cost_with_discount,
                                neighbor,
                                discounts_used + 1,
                            ),
                        )

        # Find the minimum cost to reach city n-1 with any number of discounts used
        min_cost = min(dist[n - 1])
        return -1 if min_cost == float("inf") else min_cost
```
