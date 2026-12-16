# Problem: Maximize Area of Square Hole in Grid
# Approach: ✅ Beats 100% | Simple Sort + Scan
# Source: https://leetcode.com/problems/maximize-area-of-square-hole-in-grid/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2943_MaximizeAreaOfSquareHoleInGrid_Approach3:
    def maximizeSquareHoleArea(self, n: int, m: int, hBars: List[int], vBars: List[int]) -> int:
        hBars.sort()
        vBars.sort()

        maxiH, maxiV, maxi = 1, 1, 1

        for i in range(1, len(hBars)):
            if hBars[i] - hBars[i-1] == 1:
                maxi += 1
            else:
                maxiH = max(maxiH, maxi)
                maxi = 1
        maxiH = max(maxiH, maxi)

        maxi = 1
        for i in range(1, len(vBars)):
            if vBars[i] - vBars[i-1] == 1:
                maxi += 1
            else:
                maxiV = max(maxiV, maxi)
                maxi = 1
        maxiV = max(maxiV, maxi)

        side = min(maxiH+1, maxiV+1)
        return side * side
