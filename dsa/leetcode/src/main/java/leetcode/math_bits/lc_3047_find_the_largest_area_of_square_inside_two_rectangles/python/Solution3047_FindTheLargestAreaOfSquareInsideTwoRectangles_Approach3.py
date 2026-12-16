# Problem: Find the Largest Area of Square Inside Two Rectangles
# Approach: ✅ Two Simple Lines of Code
# Source: https://leetcode.com/problems/find-the-largest-area-of-square-inside-two-rectangles/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach3:
    def largestSquareArea(self, a: List[List[int]], b: List[List[int]]) -> int:
        return max(0,max(min(min(x2,i2)-max(x1,i1),min(y2,j2)-max(y1,j1))
            for ((x1,y1),(x2,y2)),((i1,j1),(i2,j2)) in combinations(zip(a,b),2)))**2
