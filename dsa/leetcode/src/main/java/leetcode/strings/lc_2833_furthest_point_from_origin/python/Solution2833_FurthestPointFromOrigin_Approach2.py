# Problem: Furthest Point From Origin
# Approach: Switch-case vs branchless vs 1-liner|beats 100%
# Source: https://leetcode.com/problems/furthest-point-from-origin/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2833_FurthestPointFromOrigin_Approach2:
    def furthestDistanceFromOrigin(self, moves: str) -> int:
        x, r=0, 0
        for c in moves:
            x+=(c=='R')-(c=='L')
            r+=c=='_'
        return abs(x)+r
