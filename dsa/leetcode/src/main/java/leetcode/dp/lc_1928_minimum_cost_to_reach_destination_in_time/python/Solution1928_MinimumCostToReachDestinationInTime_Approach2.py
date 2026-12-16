# Problem: Minimum Cost to Reach Destination in Time
# Approach: [C++ | Python] From 1D to 2D Dijkstra: Eliminating Sub-Optimal States Effortlessly
# Source: https://leetcode.com/problems/minimum-cost-to-reach-destination-in-time/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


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
