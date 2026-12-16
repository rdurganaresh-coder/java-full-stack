# Problem: Minimum White Tiles After Covering With Carpets
# Approach: Minimum White Tiles After Covering With Carpets — DP & Interval Coverage Optimization.
# Source: https://leetcode.com/problems/minimum-white-tiles-after-covering-with-carpets/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets_Approach1:
    def minimumWhiteTiles(self, floor: str, numCarpets: int, carpetLen: int) -> int:

        @cache
        def fn(i, n):
            """Return min while tiles at k with n carpets left."""
            if n < 0: return inf 
            if i >= len(floor): return 0 
            if floor[i] == '1': return min(fn(i+carpetLen, n-1), 1 + fn(i+1, n))
            return fn(i+1, n)

        return fn(0, numCarpets)
