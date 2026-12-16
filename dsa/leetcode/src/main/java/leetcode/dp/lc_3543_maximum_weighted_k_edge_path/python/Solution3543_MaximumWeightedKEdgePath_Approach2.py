# Problem: Maximum Weighted K-Edge Path
# Approach: Python 3 || 5-line Short DP, Bit Manipulation
# Source: https://leetcode.com/problems/maximum-weighted-k-edge-path/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3543_MaximumWeightedKEdgePath_Approach2:
    def maxWeight(self, n: int, edges: List[List[int]], k: int, t: int) -> int:
        dp, mask = [[0]*n for _ in range(k)] + [[1]*n], (1<<t) - 1
        for i in range(k):
            for u,v,w in edges:
                dp[i][v] |= dp[i-1][u] << w & mask

        return max(map(int.bit_length, dp[k-1])) - 1
