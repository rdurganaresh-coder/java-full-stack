# Problem: Select K Disjoint Special Substrings
# Approach: Simple DP, Python, O(N)
# Source: https://leetcode.com/problems/select-k-disjoint-special-substrings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3458_SelectKDisjointSpecialSubstrings_Approach1:
    def maxSubstringLength(self, s: str, k: int) -> bool:
        # get first and last position
        first, end = {}, {}
        for i, c in enumerate(s):
            if c not in first:
                first[c] = i
            end[c] = i


        # expand first and end interval for each character, O(26*N)
        for c in first:
            for i in range(first[c], end[c]):
                m = s[i]
                first[c] = min(first[c], first[m])
                end[c] = max(end[c], end[m])

        # dp[i] means maximal disjoint substrings we can form using s[:i]
        n = len(s)
        dp = [0 for _ in range(n + 1)]
        for i, c in enumerate(s):
            dp[i + 1] = dp[i]
            if end[c] == i and (first[c] != 0 or i != n - 1):
                dp[i + 1] = max(dp[i + 1], 1 + dp[first[c]])
        return dp[-1] >= k
