# Problem: Maximum Area of Longest Diagonal Rectangle
# Approach: Python 3   ||   2 lines,  geometry      ||   T/S: 99% / 93%
# Source: https://leetcode.com/problems/maximum-area-of-longest-diagonal-rectangle/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3000_MaximumAreaOfLongestDiagonalRectangle_Approach3:
    def areaOfMaxDiagonal(self, dimensions: List[List[int]]) -> int:

        a,b = max(dimensions, 
                key = lambda x: (x[0]*x[0]+x[1]*x[1], (x[0]*x[1])))

        return a*b
