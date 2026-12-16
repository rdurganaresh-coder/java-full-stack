# Problem: Maximize Win From Two Segments
# Approach: Optimized DP solution 🔥 → Beats 97%
# Source: https://leetcode.com/problems/maximize-win-from-two-segments/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2555_MaximizeWinFromTwoSegments_Approach1:
    def maximizeWin(self, prizePositions: List[int], k: int) -> int:
        n = len(prizePositions)
        dp = [0] * (n + 1)

        if prizePositions[-1] - prizePositions[0] <= 2 * k:
            return n

        res = 0
        left = 0
        for right in range(n):
            while prizePositions[right] - prizePositions[left] > k:
                left += 1
            window = right - left + 1
            res = max(res, dp[left] + window)
            dp[right + 1] = max(dp[right], window)
        return res
