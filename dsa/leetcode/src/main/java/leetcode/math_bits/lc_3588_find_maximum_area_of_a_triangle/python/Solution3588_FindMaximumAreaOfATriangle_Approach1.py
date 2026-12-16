# Problem: Find Maximum Area of a Triangle
# Approach: Simple Geometry + Hash Map Solution for Max Triangle Area
# Source: https://leetcode.com/problems/find-maximum-area-of-a-triangle/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3588_FindMaximumAreaOfATriangle_Approach1:
    def maxArea(self, coords):
        coords.sort()
        from collections import defaultdict

        def area(p1, p2, p3):
            x1, y1 = p1
            x2, y2 = p2
            x3, y3 = p3
            return abs(x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2))

        d = defaultdict(list)
        for x, y in coords:
            d[x].append(y)
        key = sorted(d.keys())
        max_value = float('-inf')

        for i in key:
            if len(d[i]) >= 2:
                d[i].sort()
                a1 = area([i, d[i][0]], [i, d[i][-1]], [key[-1], d[key[-1]][-1]])
                if a1 > 0:
                    max_value = max(max_value, a1)
                if i != key[0]:
                    a2 = area([i, d[i][0]], [i, d[i][-1]], [key[0], d[key[0]][0]])
                    if a2 > 0:
                        max_value = max(max_value, a2)

        dy = defaultdict(list)
        for x, y in coords:
            dy[y].append(x)
        key_y = sorted(dy.keys())

        for j in key_y:
            if len(dy[j]) >= 2:
                dy[j].sort()
                if j != key_y[-1]:
                    a3 = area([dy[j][0], j], [dy[j][-1], j], [dy[key_y[-1]][-1], key_y[-1]])
                    if a3 > 0:
                        max_value = max(max_value, a3)
                if j != key_y[0]:
                    a4 = area([dy[j][0], j], [dy[j][-1], j], [dy[key_y[0]][0], key_y[0]])
                    if a4 > 0:
                        max_value = max(max_value, a4)
        return max_value if max_value != float('-inf') else -1
