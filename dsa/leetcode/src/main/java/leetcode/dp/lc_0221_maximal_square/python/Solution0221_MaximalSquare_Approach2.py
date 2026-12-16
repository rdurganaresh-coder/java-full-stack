# Problem: Maximal Square
# Approach: Bottom up DP - Clean & Concise - TC: O(M*N) - SC: O(N)
# Source: https://leetcode.com/problems/maximal-square/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0221_MaximalSquare_Approach2:
    def maximalSquare(self, matrix: List[List[str]]) -> int:
        m, n = len(matrix), len(matrix[0])
        dp = [[0] * n for _ in range(m)]
        ans = 0
        for r in range(m):
            for c in range(n):
                if matrix[r][c] == "0": continue
                if r == 0 or c == 0:
                    dp[r][c] = 1
                else:
                    dp[r][c] = min(dp[r-1][c], dp[r][c-1], dp[r-1][c-1]) + 1
                ans = max(ans, dp[r][c])
        return ans * ans
