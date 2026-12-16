# Problem: Largest Triangle Area
# Approach: Triangle area formula-> convex Hull||beats 100%
# Source: https://leetcode.com/problems/largest-triangle-area/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0812_LargestTriangleArea_Approach2:
    def largestTriangleArea(self, points: List[List[int]]) -> float:
        n=len(points)
        maxA=0
        for i in range(n-2):
            a0, a1=points[i]
            for j in range(i+1, n-1):
                b0, b1=points[j]
                for k in range(j+1, n):
                    c0, c1=points[k]
                    area=(b0-a0)*(c1-a1)-(b1-a1)*(c0-a0)
                    maxA=max(maxA, abs(area))
        return 0.5*maxA
