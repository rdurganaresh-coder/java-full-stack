# Problem: Last Stone Weight II
# Approach: Python3 | Optimal Iterative Dynamic Programming Solution🔥🔥🔥
# Source: https://leetcode.com/problems/last-stone-weight-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1049_LastStoneWeightIi_Approach1:
    """Iterative 2D Solution"""
    def lastStoneWeightII(self, stones: list[int]) -> int:
        n = len(stones)
        total = sum(stones)
        target = total // 2
        dp = [[0] * (target+1) for _ in range(n+1)]
        for i in range(n-1, -1, -1):
            for size in range(target+1):
                skip = dp[i+1][size]
                take = dp[i+1][size - stones[i]] + stones[i] if size >= stones[i] else float('-inf')
                dp[i][size] = max(skip, take)
        return total - 2 * dp[0][target]
