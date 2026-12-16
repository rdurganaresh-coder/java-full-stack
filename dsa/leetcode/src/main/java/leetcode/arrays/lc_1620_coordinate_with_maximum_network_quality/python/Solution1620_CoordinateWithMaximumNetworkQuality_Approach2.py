# Problem: Coordinate With Maximum Network Quality
# Approach: Python Medium
# Source: https://leetcode.com/problems/coordinate-with-maximum-network-quality/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1620_CoordinateWithMaximumNetworkQuality_Approach2:
    def bestCoordinate(self, towers: List[List[int]], radius: int) -> List[int]:
        '''
        brute force works

        for each coord 0<=x<=50, 0<=y<=50

        for each tower

        '''
        coords = [[0] * 51 for _ in range(51)]

        for i in range(51):
            for j in range(51):
                for x, y, q in towers:
                    d = sqrt(abs(x-i)**2+abs(y-j)**2)
                    if d > radius:
                        continue
                    coords[i][j] += q // (1+d)


        mx = 0
        for row in coords:
            mx = max(mx, max(row))






        for i in range(51):
            for j in range(51):
                if coords[i][j]==mx:
                    return [i, j]
