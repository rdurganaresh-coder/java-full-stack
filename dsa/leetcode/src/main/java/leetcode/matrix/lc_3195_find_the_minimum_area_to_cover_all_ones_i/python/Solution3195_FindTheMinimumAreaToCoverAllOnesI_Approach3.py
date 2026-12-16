# Problem: Find the Minimum Area to Cover All Ones I
# Approach: 1 pass O(1) space vs 2-pass using transpose||C++164ms 99.09%|py3 94.24%
# Source: https://leetcode.com/problems/find-the-minimum-area-to-cover-all-ones-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach3:
    def minimumArea(self, grid: List[List[int]]) -> int:
        iMin, iMax, jMin, jMax=1000, -1, 1000, -1
        for i, row in enumerate(grid):
            for j, x in enumerate(row):
                if x==0: continue
                iMin=min(iMin, i)
                iMax=max(iMax, i)
                jMin=min(jMin, j)
                jMax=max(jMax, j)
        return (iMax-iMin+1)*(jMax-jMin+1)
