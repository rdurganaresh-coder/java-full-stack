# Problem: Remove Covered Intervals
# Approach: Why Sorting Works? | 100% Runtime | Easy Explanation + C++, Java & Python
# Source: https://leetcode.com/problems/remove-covered-intervals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1288_RemoveCoveredIntervals_Approach2:
    def removeCoveredIntervals(self, intervals: List[List[int]]) -> int:

        intervals.sort(key=lambda x: (x[0], -x[1]))

        ans = len(intervals)

        low = intervals[0][0]
        high = intervals[0][1]

        for i in range(1, len(intervals)):

            if intervals[i][0] == low or intervals[i][1] <= high:
                ans -= 1
            else:
                low = intervals[i][0]
                high = intervals[i][1]

        return ans
