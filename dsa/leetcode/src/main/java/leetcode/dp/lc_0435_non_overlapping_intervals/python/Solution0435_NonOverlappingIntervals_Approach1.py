# Problem: Non-overlapping Intervals
# Approach: ✅ 🔥 45 ms Runtime Beats 95% User confirm 🔥|| Step By Steps Solution ✅ ||  Beginner Friendly  ✅ |
# Source: https://leetcode.com/problems/non-overlapping-intervals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0435_NonOverlappingIntervals_Approach1:
    def eraseOverlapIntervals(self, intervals):
        rs = 0
        intervals.sort(key=lambda x: x[1])
        end = float('-inf')
        for interval in intervals:
            if interval[0] < end:
                rs += 1
            else:
                end = interval[1]
        return rs
