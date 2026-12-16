# Problem: Cheapest Flights Within K Stops
# Approach: [Beats 86%🔥] | BFS with Stop Constraint Explanation🚀 | Java, C++, Python, JavaScript
# Source: https://leetcode.com/problems/cheapest-flights-within-k-stops/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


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
