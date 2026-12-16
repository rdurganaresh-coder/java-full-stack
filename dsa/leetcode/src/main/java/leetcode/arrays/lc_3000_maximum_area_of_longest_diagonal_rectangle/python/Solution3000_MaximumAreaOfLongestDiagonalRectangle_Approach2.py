# Problem: Maximum Area of Longest Diagonal Rectangle
# Approach: Maximum Area | 100% Beat | Most Efficient | Java | C++ | C | C# | Python3 | Go | JS | TS
# Source: https://leetcode.com/problems/maximum-area-of-longest-diagonal-rectangle/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach2:
    def areaOfMaxDiagonal(self, dimensions: list[list[int]]) -> int:
        max_area, max_diag = 0, 0

        for l, w in dimensions:
            curr_diag = l * l + w * w
            if curr_diag > max_diag or (curr_diag == max_diag and l * w > max_area):
                max_diag = curr_diag
                max_area = l * w

        return max_area
