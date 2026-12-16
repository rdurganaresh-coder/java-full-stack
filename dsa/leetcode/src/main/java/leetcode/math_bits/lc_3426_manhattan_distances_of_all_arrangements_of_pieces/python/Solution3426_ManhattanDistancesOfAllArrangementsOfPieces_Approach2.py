# Problem: Manhattan Distances of All Arrangements of Pieces
# Approach: Python3: Combinations & Series Sum
# Source: https://leetcode.com/problems/manhattan-distances-of-all-arrangements-of-pieces/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3426_ManhattanDistancesOfAllArrangementsOfPieces_Approach2:
    def distanceSum(self, m: int, n: int, k: int) -> int:
        md = int(1e9 + 7)
        fac = math.comb(m*n-2, k-2) % md
        a = (n) * (n) * (m-1) * m * (m+1) // (6)
        b = (m) * (m) * (n-1) * n * (n+1) // (6)
        a %= md
        b %= md
        return ((a + b) * fac) % md
