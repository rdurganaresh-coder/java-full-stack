# Problem: Max Increase to Keep City Skyline
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/max-increase-to-keep-city-skyline/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0807_MaxIncreaseToKeepCitySkyline_Approach1(object):
    def maxIncreaseKeepingSkyline(self, grid):
        row_maxes = [max(row) for row in grid]
        col_maxes = [max(col) for col in zip(*grid)]

        return sum(min(row_maxes[r], col_maxes[c]) - val
                   for r, row in enumerate(grid)
                   for c, val in enumerate(row))
