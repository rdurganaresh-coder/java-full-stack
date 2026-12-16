# Problem: Maximum Score of Non-overlapping Intervals
# Approach: ✅ Interval DP + min for the Tiebreak Explained
# Source: https://leetcode.com/problems/maximum-score-of-non-overlapping-intervals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3414_MaximumScoreOfNonOverlappingIntervals_Approach2:
    def maximumWeight(self, intervals: List[List[int]]) -> List[int]:
        n = len(intervals)
        order = sorted(range(n), key=lambda i: intervals[i][1])  # by right endpoint
        rights = [intervals[i][1] for i in order]

        prev = [(0, ())] * (n + 1)  # k = 0: nothing picked
        for _ in range(4):
            cur = [(0, ())] * (n + 1)
            for p in range(1, n + 1):
                i = order[p - 1]  # take next interval
                l, r, w = intervals[i]
                j = bisect_left(rights, l)  # intervals ending before l
                score, ids = prev[j]
                cur[p] = min((score - w, tuple(sorted(ids + (i,)))), cur[p - 1])
            prev = cur

        return list(prev[n][1])
