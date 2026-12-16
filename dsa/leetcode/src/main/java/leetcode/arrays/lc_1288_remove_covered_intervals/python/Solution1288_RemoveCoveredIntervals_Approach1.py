# Problem: Remove Covered Intervals
# Approach: Remove Covered Intervals | Custom Sort | Simple Explanation
# Source: https://leetcode.com/problems/remove-covered-intervals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1288_RemoveCoveredIntervals_Approach1:
    def removeCoveredIntervals(self, A: List[List[int]]) -> int:
        A.sort(key=lambda x: (x[0], -x[1]))
        res = r = 0

        for st, end in A:
            res += end > r
            r = max(r, end)

        return res
