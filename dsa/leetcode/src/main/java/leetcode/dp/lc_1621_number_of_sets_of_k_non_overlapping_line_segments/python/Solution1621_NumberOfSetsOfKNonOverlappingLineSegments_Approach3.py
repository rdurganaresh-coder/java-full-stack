# Problem: Number of Sets of K Non-Overlapping Line Segments
# Approach: ᯓ★ Trust me it's not Hard! • (Take/Skip) DP - Visual Flow ⚡︎ • Easy Explanation!✈︎
# Source: https://leetcode.com/problems/number-of-sets-of-k-non-overlapping-line-segments/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach3:
    def numberOfSets(self, n, k):
        MOD = 10**9 + 7
        dp = [[0] * (k + 1) for _ in range(n)]

        # 0 segments → exactly 1 way
        for i in range(n):
            dp[i][0] = 1

        for j in range(1, k + 1):
            total = 0
            for i in range(1, n):
                # Add ways for j-1 segments
                total = (total + dp[i - 1][j - 1]) % MOD
                # Don't use i OR end a segment at i
                dp[i][j] = (dp[i - 1][j] + total) % MOD

        return dp[n - 1][k]
