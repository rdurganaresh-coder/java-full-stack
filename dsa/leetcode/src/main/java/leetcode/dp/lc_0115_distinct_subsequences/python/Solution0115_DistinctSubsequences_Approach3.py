# Problem: Distinct Subsequences
# Approach: DP, recursive & iterative|beats 100%
# Source: https://leetcode.com/problems/distinct-subsequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0115_DistinctSubsequences_Approach3:
    def numDistinct(self, s: str, t: str) -> int:
        m, n=len(s), len(t)
        dp=[0]*(n+1)
        dp[0]=1
        for i in range(1, m+1):
            for j in range(min(i, n), 0, -1):
                if s[i-1]==t[j-1]: dp[j]+=dp[j-1]
        return dp[n]
