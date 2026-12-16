# Problem: Determine if a Cell Is Reachable at a Given Time
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/determine-if-a-cell-is-reachable-at-a-given-time/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2849_DetermineIfACellIsReachableAtAGivenTime:
    def isReachableAtTime(self, sx: int, sy: int, fx: int, fy: int, t: int) -> bool:
        width = abs(sx - fx)
        height = abs(sy - fy)
        if width == 0 and height == 0 and t == 1:
            return False
        return t >= max(width, height)
