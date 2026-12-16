# Problem: Find Maximum Removals From Source String
# Approach: Transitions in Optimisation | Concise and Readable Code  | From Recursion | Dynamic Programming
# Source: https://leetcode.com/problems/find-maximum-removals-from-source-string/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3316_FindMaximumRemovalsFromSourceString:
    def maxRemovals(self, source: str, pattern: str, targetIndices: List[int]) -> int:
        INF = 1e4
        S = len(source)
        P = len(pattern)
        indices = set(targetIndices)
        dp = [[-1] * (P + 1) for _ in range(S + 1)]

        def solve(s_ind, p_ind):
            if dp[s_ind][p_ind] != -1:
                return dp[s_ind][p_ind]

            if s_ind == S:
                if p_ind == P:
                    dp[s_ind][p_ind] = 0
                    return 0
                dp[s_ind][p_ind] = -INF
                return -INF

            isTargetIndex = s_ind in indices
            if p_ind == P:
                dp[s_ind][p_ind] = solve(s_ind + 1, p_ind) + isTargetIndex
                return dp[s_ind][p_ind]

            maxi = -INF
            if source[s_ind] == pattern[p_ind]:
                maxi = max(maxi, solve(s_ind + 1, p_ind + 1))

            maxi = max(maxi, solve(s_ind + 1, p_ind) + isTargetIndex)

            dp[s_ind][p_ind] = maxi
            return maxi

        res = solve(0, 0)
        return res
