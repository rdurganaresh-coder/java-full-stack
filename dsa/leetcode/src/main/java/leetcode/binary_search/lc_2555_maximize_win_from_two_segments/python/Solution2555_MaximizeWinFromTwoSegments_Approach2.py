# Problem: Maximize Win From Two Segments
# Approach: Sliding window + memoize best segment to left (dp)
# Source: https://leetcode.com/problems/maximize-win-from-two-segments/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2555_MaximizeWinFromTwoSegments_Approach2:
    def maximizeWin(self, prizePositions: List[int], k: int) -> int:
        maximal = 0
        n = len(prizePositions)

        dp = [0] * n # dp[n] => max segment ending at or before n

        start = 0
        for end in range(n):
            while prizePositions[end] - prizePositions[start] > k:
                start += 1 # fit segment to width <= k

            segment_reward = end - start + 1
            dp[end] = max(dp[end-1], segment_reward)

            best_left = 0 if start == 0 else dp[start-1]
            maximal = max(maximal, best_left + segment_reward)

        return maximal
