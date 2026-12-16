# Problem: Furthest Point From Origin
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/furthest-point-from-origin/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2833_FurthestPointFromOrigin_Approach1:
    def furthestDistanceFromOrigin(self, moves: str) -> int:
        return abs(moves.count("R") - moves.count("L")) + moves.count("_")
