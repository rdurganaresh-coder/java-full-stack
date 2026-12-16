# Problem: Minimize the Maximum Edge Weight of Graph
# Approach: Finding Shortest Paths in the Reversed Graph
# Source: https://leetcode.com/problems/minimize-the-maximum-edge-weight-of-graph/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3419_MinimizeTheMaximumEdgeWeightOfGraph_Approach3:
    def minMaxWeight(self, n: int, edges: List[List[int]], threshold: int) -> int:
        adj = defaultdict(list)
        for [a, b, w] in edges:
            adj[b].append((a, w))

        res = 0
        seen = set()
        pq = [(0, 0)]

        while pq:
            w, node = heappop(pq)
            if node in seen:
                continue
            seen.add(node)
            res = max(res, w)
            for nei, wei in adj[node]:
                heappush(pq, (wei, nei))

        return res if len(seen) == n else -1
