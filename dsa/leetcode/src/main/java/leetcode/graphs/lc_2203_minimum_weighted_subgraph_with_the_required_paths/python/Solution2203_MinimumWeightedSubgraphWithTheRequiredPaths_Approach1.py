# Problem: Minimum Weighted Subgraph With the Required Paths
# Approach: Concise Python Solution that takes 5mins  
# Source: https://leetcode.com/problems/minimum-weighted-subgraph-with-the-required-paths/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach1:
    def minimumWeight(self, n: int, edges: list[list[int]], src1: int, src2: int, dest: int) -> int:
        g1 = defaultdict(list)
        g2 = defaultdict(list)

        for f, t, w in edges:
            g1[f].append((t, w))
            g2[t].append((f, w))

        def helper(s, g):
            heap = [(0, s)]
            dp = {}
            while heap:
                d, u = heapq.heappop(heap)
                if u not in dp:
                    dp[u] = d
                    for v, w in g[u]:
                        heapq.heappush(heap, (d + w, v))

            return dp

        dp1, dp2, dp3 = helper(src1, g1), helper(src2, g1), helper(dest, g2)

        res = [dp1[i] + dp2[i] + dp3[i] for i in range(n) if i in dp1 and i in dp2 and i in dp3]

        return min(res, default=-1)
