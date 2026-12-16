# Problem: Minimum Cost to Cut a Stick
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/minimum-cost-to-cut-a-stick/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1547_MinimumCostToCutAStick_Approach2:
    def minCost(self, n: int, cuts: List[int]) -> int:
        m = len(cuts)
        cuts = [0] + sorted(cuts) + [n]

        dp = [[0] * (m + 2) for _ in range(m + 2)]

        for diff in range(2, m + 2):
            for left in range(m + 2 - diff):
                right = left + diff
                ans = float('inf')
                for mid in range(left + 1, right):
                    ans = min(ans, dp[left][mid] + dp[mid][right] + cuts[right] - cuts[left])
                dp[left][right] = ans

        return dp[0][m + 1]
