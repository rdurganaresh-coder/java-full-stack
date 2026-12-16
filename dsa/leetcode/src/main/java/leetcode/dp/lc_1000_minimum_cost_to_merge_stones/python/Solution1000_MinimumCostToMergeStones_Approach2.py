# Problem: Minimum Cost to Merge Stones
# Approach: 🚀 K-way Partitioning: Vectorized Interval Optimization 💰
# Source: https://leetcode.com/problems/minimum-cost-to-merge-stones/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import numpy as np
from functools import lru_cache

class Solution1000_MinimumCostToMergeStones_Approach2:
    def mergeStones(self, stones: List[int], k: int) -> int:
        n = len(stones)
        if (n - 1) % (k - 1) != 0:
            return -1

        # Vectorized Signal Integration
        prefix_sums = np.zeros(n + 1, dtype=int)
        prefix_sums[1:] = np.cumsum(stones)

        @lru_cache(None)
        def optimize(i, j, p):
            """
            i, j: Interval bounds
            p: Target number of piles to reduce to
            """
            # Base Case: Single element can only be 1 pile
            if i == j:
                return 0 if p == 1 else float('inf')

            # Target = 1: Collapse the K-way partition into one
            if p == 1:
                return optimize(i, j, k) + int(prefix_sums[j+1] - prefix_sums[i])

            # Target > 1: Split the interval into (1) pile and (p-1) piles
            # We step by (k-1) to ensure the first split is always "mergeable"
            res = float('inf')
            for m in range(i, j, k - 1):
                res = min(res, optimize(i, m, 1) + optimize(m + 1, j, p - 1))
            return res

        result = optimize(0, n - 1, 1)
        return int(result) if result != float('inf') else -1
