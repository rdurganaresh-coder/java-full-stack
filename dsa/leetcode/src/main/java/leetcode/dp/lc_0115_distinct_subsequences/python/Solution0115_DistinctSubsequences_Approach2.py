# Problem: Distinct Subsequences
# Approach:  ᯓ★ Trust me it's not Hard! • (Take/NotTake) 1D DP ⚡︎ Visualization • Easy Explanation! ✈︎
# Source: https://leetcode.com/problems/distinct-subsequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0115_DistinctSubsequences_Approach2:
    def numDistinct(self, s, t):
        n, m = len(s), len(t)
        memo = {}

        def solve(i, j):
            if j == m:
                return 1
            if i == n:
                return 0
            if (i, j) in memo:
                return memo[(i, j)]

            notTake = solve(i + 1, j)
            take = 0

            if s[i] == t[j]:
                take = solve(i + 1, j + 1)

            memo[(i, j)] = take + notTake
            return memo[(i, j)]

        return solve(0, 0)
