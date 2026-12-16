# Problem: Coordinate With Maximum Network Quality
# Approach: Simple Python Solution - Beginner Friendly 
# Source: https://leetcode.com/problems/coordinate-with-maximum-network-quality/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import math 
from itertools import product 
class Solution1620_CoordinateWithMaximumNetworkQuality_Approach1:
    def bestCoordinate(self, towers: list[list[int]], radius: int) -> list[int]:
        best, highest = [0, 0], -1

        for i, j in product(range(51), range(51)): 
            score = 0 
            for x, y, q in towers: 
                dist = ((i - x) ** 2 + (j - y) ** 2) ** 0.5
                if dist > radius: continue 
                score += math.floor(q / (1 + dist))

            if score > highest:
                  highest, best = score, [i, j]


        return best
