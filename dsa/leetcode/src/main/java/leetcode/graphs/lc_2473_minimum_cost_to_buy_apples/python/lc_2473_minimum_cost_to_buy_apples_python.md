[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #2473 — Minimum Cost to Buy Apples (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/minimum-cost-to-buy-apples/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution2473_MinimumCostToBuyApples_Approach1_test.py`](../../../../../../test/python/graphs/lc_2473_minimum_cost_to_buy_apples/Solution2473_MinimumCostToBuyApples_Approach1_test.py) · [`Solution2473_MinimumCostToBuyApples_Approach2_test.py`](../../../../../../test/python/graphs/lc_2473_minimum_cost_to_buy_apples/Solution2473_MinimumCostToBuyApples_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2473_MinimumCostToBuyApples_Approach1.py`](./Solution2473_MinimumCostToBuyApples_Approach1.py)

```python
class Solution2473_MinimumCostToBuyApples_Approach1:
    def minCost(
        self, n: int, roads: List[List[int]], appleCost: List[int], k: int
    ) -> List[int]:
        # Store the graph as a list of lists
        # The rows represent the cities (vertices)
        # The columns store an adjacency list of road, cost pairs (edge, weight)
        graph = [[] for _ in range(n)]

        # Add each road to the graph using adjacency lists
        # Store each city at `graph[city - 1]`
        for city_a, city_b, cost in roads:
            graph[city_a - 1].append((city_b - 1, cost))
            graph[city_b - 1].append((city_a - 1, cost))

        # Finds the minimum cost to buy an apple from the start city
        def shortest_path(start_city, graph):
            # Stores the travel cost reach each city from the start city
            travel_costs = [float("inf") for _ in range(n)]
            travel_costs[start_city] = 0

            # Initialize the heap (priority queue) with the starting city
            # Each element of the heap is a tuple with the cost and city
            heap = [(0, start_city)]
            min_cost = float("inf")

            while heap:
                # Remove the city with the minimum cost from the top of the heap
                travel_cost, curr_city = heapq.heappop(heap)

                # Update the min cost if the curr city has a smaller total cost
                min_cost = min(min_cost, 
                               appleCost[curr_city] + (k + 1) * travel_cost)

                # Add each neighboring city to the heap if an apple is cheaper
                for neighbor, cost in graph[curr_city]:
                    next_cost = travel_cost + cost
                    if next_cost < travel_costs[neighbor]:
                        travel_costs[neighbor] = next_cost
                        heapq.heappush(heap, (next_cost, neighbor))

            return min_cost

        # Find the minimum cost to buy an apple starting in each city
        ans = []
        for start_city in range(0, n):
            ans.append(shortest_path(start_city, graph))

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2473_MinimumCostToBuyApples_Approach2.py`](./Solution2473_MinimumCostToBuyApples_Approach2.py)

```python
class Solution2473_MinimumCostToBuyApples_Approach2:
    def minCost(
        self, n: int, roads: List[List[int]], appleCost: List[int], k: int
    ) -> List[int]:
        # Store the graph as a list of lists
        # The rows represent the cities (vertices)
        # The columns store an adjacency list of road, cost pairs (edge, weight)
        graph = [[] for _ in range(n)]

        # Add each road to the graph using adjacency lists
        # Store each city at `graph[city - 1]`
        for city_a, city_b, cost in roads:
            graph[city_a - 1].append((city_b - 1, cost))
            graph[city_b - 1].append((city_a - 1, cost))

        # Store the cost to buy an apple in each city 
        # without traveling in the result
        result = list(appleCost)

        # Initialize the min heap (priority queue) with each starting city
        # Each element of the heap is a tuple with the cost and city
        heap = [(apple_cost, start_city) 
                 for start_city, apple_cost in enumerate(appleCost)]
        heapify(heap)

        # Find the minimum cost to buy an apple starting in each city
        while heap:
            # Remove the city with the minimum cost from the top of the heap
            total_cost, curr_city = heapq.heappop(heap)

            # If we have already found a path to buy an apple
            # for cheaper than the local apple cost, skip this city
            if result[curr_city] < total_cost:
                continue

            # Add each neighboring city to the heap if it is cheaper to
            # start there, travel to the current city and buy an apple 
            # than buy in the neighboring city
            for neighbor, cost in graph[curr_city]:
                if result[neighbor] > result[curr_city] + (k + 1) * cost:
                    result[neighbor] = result[curr_city] + (k + 1) * cost
                    heapq.heappush(heap, (result[neighbor], neighbor))

        return result
```
