# Problem: Cherry Pickup
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/cherry-pickup/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0741_CherryPickup_Approach1(object):
    def cherryPickup(self, grid):
        def bestpath(grid):
            N = len(grid)
            NINF = float('-inf')
            dp = [[NINF] * N for _ in xrange(N)]
            dp[-1][-1] = grid[-1][-1]
            for i in xrange(N - 1, -1, -1):
                for j in xrange(N - 1, -1, -1):
                    if grid[i][j] >= 0 and (i != N - 1 or j != N - 1):
                        dp[i][j] = max(dp[i + 1][j] if i+1 < N else NINF,
                                       dp[i][j + 1] if j+1 < N else NINF)
                        dp[i][j] += grid[i][j]

            if dp[0][0] < 0:
                return None
            ans = [(0, 0)]
            i = j = 0
            while i != N - 1 or j != N - 1:
                if j + 1 == N or i+1 < N and dp[i + 1][j] >= dp[i][j + 1]:
                    i += 1
                else:
                    j += 1
                ans.append((i, j))
            return ans

        ans = 0
        path = bestpath(grid)
        if path is None:
            return 0

        for i, j in path:
            ans += grid[i][j]
            grid[i][j] = 0

        for i, j in bestpath(grid):
            ans += grid[i][j]

        return ans
