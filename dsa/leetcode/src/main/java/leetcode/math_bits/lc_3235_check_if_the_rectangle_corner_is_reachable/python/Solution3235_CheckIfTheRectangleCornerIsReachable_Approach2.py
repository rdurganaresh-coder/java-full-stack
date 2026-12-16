# Problem: Check if the Rectangle Corner Is Reachable
# Approach: [Python] Best DSU Solution here
# Source: https://leetcode.com/problems/check-if-the-rectangle-corner-is-reachable/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3235_CheckIfTheRectangleCornerIsReachable_Approach2:
    def canReachCorner(self, X: int, Y: int, circles: List[List[int]]) -> bool:
        N = len(circles)
        # Node N: left/top (x=0, y=Y)
        # Node N+1: right/bot (x=X, y=0)
        dsu = DSU(N + 2)

        def inter_circles(x1, y1, r1, x2, y2, r2) -> bool:
            # True iff circles have an intersection strictly inside the rectangle.
            d = hypot(x2 - x1, y2 - y1)
            if d == 0 or d < abs(r1 - r2) or d > r1 + r2:
                return 0

            a = (r1**2 - r2**2 + d**2) / (2 * d)
            h = sqrt(r1**2 - a**2)
            x = x1 + a * (x2 - x1) / d
            y = y1 + a * (y2 - y1) / d
            dx = h * (y2 - y1) / d
            dy = h * (x2 - x1) / d
            return 0 < x-dx < X and 0 < y+dy < Y or 0 < x+dx < X and 0 < y-dy < Y

        def inter_circle_seg(xc, yc, rc, x1, y1, x2, y2) -> bool:
            if x1 == x2:
                return (xc - x1)**2 + (yc - min(yc, Y))**2 <= rc**2
            return (xc - min(xc, X))**2 + (yc - y1)**2 <= rc**2

        for i, (x1, y1, r1) in enumerate(circles):
            for j in range(i + 1, N):
                x2, y2, r2 = circles[j]
                if inter_circles(x1, y1, r1, x2, y2, r2):
                    dsu.union(i, j)

            if inter_circle_seg(x1, y1, r1, 0, 0, 0, Y):
                dsu.union(i, N)
            if inter_circle_seg(x1, y1, r1, 0, Y, X, Y):
                dsu.union(i, N)
            if inter_circle_seg(x1, y1, r1, 0, 0, X, 0):
                dsu.union(i, N + 1)
            if inter_circle_seg(x1, y1, r1, X, 0, X, Y):
                dsu.union(i, N + 1)

        return dsu.find(N) != dsu.find(N + 1)

class DSU:
    def __init__(self, N: int):
        self.par = list(range(N))
        self.sz = [1] * N

    def find(self, x: int) -> int:
        if self.par[x] != x:
            self.par[x] = self.find(self.par[x])
        return self.par[x]

    def union(self, x: int, y: int) -> bool:
        xr, yr = self.find(x), self.find(y)
        if xr == yr:
            return False
        if self.sz[xr] < self.sz[yr]:
            xr, yr = yr, xr
        self.par[yr] = xr
        self.sz[xr] += self.sz[yr]
        return True

    def size(self, x: int) -> int:
        return self.sz[self.find(x)]
