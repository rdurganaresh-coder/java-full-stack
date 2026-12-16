# Problem: Distinct Subsequences II
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/distinct-subsequences-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0940_DistinctSubsequencesIi_Approach1:
    def distinctSubseqII(self, s: str) -> int:
        dp = [1]
        last = {}
        for i, x in enumerate(s):
            dp.append(dp[-1] * 2)
            if x in last:
                dp[-1] -= dp[last[x]]
            last[x] = i

        return (dp[-1] - 1) % (10**9 + 7)
