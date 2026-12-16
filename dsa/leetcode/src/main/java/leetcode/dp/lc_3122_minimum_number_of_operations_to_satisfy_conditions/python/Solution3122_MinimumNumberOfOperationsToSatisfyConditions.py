# Problem: Minimum Number of Operations to Satisfy Conditions
# Approach: Easy Pre-Process + Top-Down Memo | Matrix DP 
# Source: https://leetcode.com/problems/minimum-number-of-operations-to-satisfy-conditions/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3122_MinimumNumberOfOperationsToSatisfyConditions:
    def minimumOperations(self, grid: List[List[int]]) -> int:
        rows = len(grid)
        cols = len(grid[0])

        cost = [[rows] * 10 for _ in range(cols)]
        for r in range(rows):
            for c in range(cols):
                num = grid[r][c]
                cost[c][num] -= 1

        memo = {}
        def dp(idx, prev):
            key = (idx, prev)
            if idx >= len(cost):
                return 0
            if key in memo:
                return memo[key]

            res = float('inf')
            for number, count in enumerate(cost[idx]):
                if number == prev: continue
                res = min(res, dp(idx + 1, number) + count)

            memo[key] = res
            return res

        return dp(0, 10)
