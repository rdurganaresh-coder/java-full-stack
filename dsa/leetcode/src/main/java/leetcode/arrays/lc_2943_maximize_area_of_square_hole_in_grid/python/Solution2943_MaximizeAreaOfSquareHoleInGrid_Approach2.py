# Problem: Maximize Area of Square Hole in Grid
# Approach: B K's Solution (Happy Pongal Tamil Nanbargale❤️)
# Source: https://leetcode.com/problems/maximize-area-of-square-hole-in-grid/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach2:
    def maximizeSquareHoleArea(self, n: int, m: int, hBars: List[int], vBars: List[int]) -> int:
        def maxLen(Bars: List[int]):
            count,length = 2,2
            for i in range(1,len(Bars)):
                if Bars[i] - Bars[i-1] == 1: count += 1
                else: count = 2
                length = max(length, count)
            return length
        hBars.sort(), vBars.sort()
        side = min(maxLen(hBars), maxLen(vBars))
        return side * side
