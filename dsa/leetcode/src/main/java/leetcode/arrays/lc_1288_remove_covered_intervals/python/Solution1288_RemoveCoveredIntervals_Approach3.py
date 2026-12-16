# Problem: Remove Covered Intervals
# Approach: (Radix)sort & compare intervals|beats 100%
# Source: https://leetcode.com/problems/remove-covered-intervals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1288_RemoveCoveredIntervals_Approach3:
    def removeCoveredIntervals(self, I: List[List[int]]) -> int:
        I.sort()
        a, b, cnt=-1, -1, 0
        for c, d in I:
            if c>a and d>b:
                a=c
                cnt+=1
            b=max(b, d)
        return cnt
