[← Back to Graphs & Shortest Path](../../README.md)

# 🧩 #787 — Cheapest Flights Within K Stops (Python)

## 📖 Problem Statement

There are `n` cities connected by some number of flights. You are given an array `flights` where `flights[i] = [from_i, to_i, price_i]` indicates that there is a flight from city `from_i` to city `to_i` with cost `price_i`.

You are also given three integers `src`, `dst`, and `k`, return _**the cheapest price** from _`src` _to_`dst` _with at most_`k` _stops._ If there is no such route, return __`-1`.

**Example 1:**

![](../java/images/lc_0787_cheapest_flights_within_k_stops_img1.png)
    
    
    **Input:** n = 4, flights = [[0,1,100],[1,2,100],[2,0,100],[1,3,600],[2,3,200]], src = 0, dst = 3, k = 1
    **Output:** 700
    **Explanation:**
    The graph is shown above.
    The optimal path with at most 1 stop from city 0 to 3 is marked in red and has cost 100 + 600 = 700.
    Note that the path through cities [0,1,2,3] is cheaper but is invalid because it uses 2 stops.
    

**Example 2:**

![](../java/images/lc_0787_cheapest_flights_within_k_stops_img2.png)
    
    
    **Input:** n = 3, flights = [[0,1,100],[1,2,100],[0,2,500]], src = 0, dst = 2, k = 1
    **Output:** 200
    **Explanation:**
    The graph is shown above.
    The optimal path with at most 1 stop from city 0 to 2 is marked in red and has cost 100 + 100 = 200.
    

**Example 3:**

![](../java/images/lc_0787_cheapest_flights_within_k_stops_img3.png)
    
    
    **Input:** n = 3, flights = [[0,1,100],[1,2,100],[0,2,500]], src = 0, dst = 2, k = 0
    **Output:** 500
    **Explanation:**
    The graph is shown above.
    The optimal path with no stops from city 0 to 2 is marked in red and has cost 500.
    

**Constraints:**

  * `2 <= n <= 100`
  * `0 <= flights.length <= (n * (n - 1) / 2)`
  * `flights[i].length == 3`
  * `0 <= from_i, to_i < n`
  * `from_i != to_i`
  * `1 <= price_i <= 10^4`
  * There will not be any multiple flights between two cities.
  * `0 <= src, dst, k < n`
  * `src != dst`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0787_CheapestFlightsWithinKStops_Approach1_test.py`](../../../../../../test/python/graphs/lc_0787_cheapest_flights_within_k_stops/Solution0787_CheapestFlightsWithinKStops_Approach1_test.py) · [`Solution0787_CheapestFlightsWithinKStops_Approach2_test.py`](../../../../../../test/python/graphs/lc_0787_cheapest_flights_within_k_stops/Solution0787_CheapestFlightsWithinKStops_Approach2_test.py)

### 🐍 Python 1: [Beats 86%🔥] | BFS with Stop Constraint Explanation🚀 | Java, C++, Python, JavaScript — [`Solution0787_CheapestFlightsWithinKStops_Approach1.py`](./Solution0787_CheapestFlightsWithinKStops_Approach1.py)

#### 📝 Explanation

**🧠 Intuition**

The problem is a variation of the shortest path problem in a weighted graph. However, we have a specific constraint: we must reach the destination within at most  stops (meaning at most  edges).

While Dijkstra's algorithm is typically used for weighted shortest paths, standard Dijkstra prioritizes lower cost over fewer stops. Because every edge increases the stop count by exactly 1, we can use **Breadth-First Search (BFS)**. By processing the graph layer by layer (level = number of stops), we ensure that we only explore paths that satisfy the  stop limit. We maintain a `cost` array to prune paths that are more expensive than one we've already found at the same or fewer stops.

---

**🚀 Approach**

1. **Build Adjacency List:** Convert the `flights` array into a graph representation for efficient neighbor lookup.
2. **Initialize Distance Array:** Create a `cost` array initialized to `Integer.MAX_VALUE`, with `cost[src] = 0`. This will store the minimum cost found to reach each city.
3. **BFS Layer-by-Layer:**
* Use a **Queue** to store `State` objects: `{current_node, current_cost, stops_taken}`.
* Initial state: `{src, 0, 0}`.

4. **Process Queue:**
* For each state, if `stops_taken > k`, do not explore its neighbors (we've hit the limit).
* For each neighbor:
* Calculate `newCost = current_cost + edge_price`.
* **Pruning:** If `newCost < cost[neighbor]`, update `cost[neighbor]` and add the neighbor to the queue with `stops_taken + 1`.

5. **Result:** After the queue is empty, if `cost[dst]` is still infinity, return -1. Otherwise, return the value.

---

**📈 Complexity**

* **Time complexity:** *`O(K * E)`* — In the worst case, we explore each edge  up to  times as we relax the paths.
* **Space complexity:** *`O(V + E)`* — To store the adjacency list and the `cost` array of size  (number of cities).

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/cheapest-flights-within-k-stops/solutions/7505449/)_

```python
class Solution0787_CheapestFlightsWithinKStops_Approach1:
    def findCheapestPrice(self, n: int, flights: List[List[int]], src: int, dst: int, k: int) -> int:
        adj = collections.defaultdict(list)
        for u, v, w in flights:
            adj[u].append((v, w))

        min_cost = [float('inf')] * n
        min_cost[src] = 0

        queue = collections.deque([(0, src, 0)]) # (stops, node, cost)

        while queue:
            stops, u, cost = queue.popleft()
            if stops > k: continue

            for v, w in adj[u]:
                if cost + w < min_cost[v]:
                    min_cost[v] = cost + w
                    queue.append((stops + 1, v, min_cost[v]))

        return min_cost[dst] if min_cost[dst] != float('inf') else -1
```

### 🐍 Python 2: NeetCode Python — [`Solution0787_CheapestFlightsWithinKStops_Approach2.py`](./Solution0787_CheapestFlightsWithinKStops_Approach2.py)

```python
class Solution0787_CheapestFlightsWithinKStops_Approach2:
    def findCheapestPrice(
        self, n: int, flights: List[List[int]], src: int, dst: int, k: int
    ) -> int:
        prices = [float("inf")] * n
        prices[src] = 0

        for i in range(k + 1):
            tmpPrices = prices.copy()

            for s, d, p in flights:  # s=source, d=dest, p=price
                if prices[s] == float("inf"):
                    continue
                if prices[s] + p < tmpPrices[d]:
                    tmpPrices[d] = prices[s] + p
            prices = tmpPrices
        return -1 if prices[dst] == float("inf") else prices[dst]
```
