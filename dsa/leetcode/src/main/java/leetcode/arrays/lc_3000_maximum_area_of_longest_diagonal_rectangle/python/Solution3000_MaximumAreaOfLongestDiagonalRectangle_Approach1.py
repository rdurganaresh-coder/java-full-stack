# Problem: Maximum Area of Longest Diagonal Rectangle
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximum-area-of-longest-diagonal-rectangle/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach1:
    def areaOfMaxDiagonal(self, dimensions: List[List[int]]) -> int:
        max_dia_sq = 0
        max_area = 0
        for l, w in dimensions:
            dia_sq = l * l + w * w
            area = l * w
            if dia_sq > max_dia_sq:
                max_dia_sq = dia_sq
                max_area = area
            elif dia_sq == max_dia_sq:
                max_area = max(max_area, area)
        return max_area
