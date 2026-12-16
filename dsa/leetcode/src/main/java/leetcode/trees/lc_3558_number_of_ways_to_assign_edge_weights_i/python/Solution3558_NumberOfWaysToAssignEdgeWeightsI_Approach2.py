# Problem: Number of Ways to Assign Edge Weights I
# Approach: Number of Ways to Assign Edge Weights I | DFS Math | Beats 100%
# Source: https://leetcode.com/problems/number-of-ways-to-assign-edge-weights-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach2:
    def assignEdgeWeights(self, edges: List[List[int]]) -> int:
        mod = 1_000_000_007
        n = len(edges) + 1
        graph = [[] for _ in range(n + 1)]
        for u, v in edges:
            graph[u].append(v)
            graph[v].append(u)

        def dfs(node: int, prev: int) -> int:
            d = 0
            for c in graph[node]:
                if c != prev:
                    d = max(d, dfs(c, node) + 1)
            return d

        return pow(2, dfs(1, 0) - 1, mod)
