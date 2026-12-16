# Problem: Find the Largest Area of Square Inside Two Rectangles
# Approach: Python 3 || 8 lines,  iteration || T/S: 98% / 22%
# Source: https://leetcode.com/problems/find-the-largest-area-of-square-inside-two-rectangles/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3047_FindTheLargestAreaOfSquareInsideTwoRectangles_Approach2:
    def largestSquareArea(self, bottomLeft: List[List[int]], 
              topRight  : List[List[int]], res = 0) -> int:

        arr = list(zip(bottomLeft,topRight))

        for (((xb1, yb1), (xt1, yt1)), 
             ((xb2, yb2), (xt2, yt2))) in combinations(arr, 2):

            if all((xb1 < xt2, xb2 < xt1, 
                    yb1 < yt2, yb2 < yt1)):

                xSide = min(xt1, xt2) - max(xb1, xb2)
                ySide = min(yt1, yt2) - max(yb1, yb2)

                res = max(res, min(xSide, ySide))

        return res*res
