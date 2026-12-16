# Problem: Maximum Area Rectangle With Point Constraints I
# Approach: python solns (1. hashset + brute force check pts inside rect 2. Sweep Line + BIT/Fenwick Tree
# Source: https://leetcode.com/problems/maximum-area-rectangle-with-point-constraints-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3380_MaximumAreaRectangleWithPointConstraintsI_Approach1:
    def maxRectangleArea(self, points: List[List[int]]) -> int:
        res = -inf
        table = set((x, y) for x, y in points)

        for x1, y1 in points:
            for x2, y2 in points:
                if x1 < x2 and y1 < y2:
                    if (x1, y2) in table and (x2, y1) in table:
                        # found a rectangle
                        valid = True
                        # check if any point lies within rectangle
                        for point in table:
                            if point == (x1, y1) or point == (x2, y2) or point == (x1, y2) or point == (x2, y1):
                                continue

                            if x1 <= point[0] <= x2 and y1 <= point[1] <= y2:
                                valid = False
                                break
                        if valid:
                            res = max(res, (x2 - x1)*(y2 - y1))

        return res if res > -inf else -1
