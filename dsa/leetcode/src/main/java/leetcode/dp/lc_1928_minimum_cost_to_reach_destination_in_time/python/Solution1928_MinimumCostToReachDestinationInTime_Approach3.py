# Problem: Minimum Cost to Reach Destination in Time
# Approach: Minimum Cost to Reach Destination in Time-Dijkstra’s Algorithm & Time-Constrained Path Optimization.
# Source: https://leetcode.com/problems/minimum-cost-to-reach-destination-in-time/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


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
