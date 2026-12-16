# Problem: Rings and Rods
# Approach: 10 Sets
# Source: https://leetcode.com/problems/rings-and-rods/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2103_RingsAndRods:
    def countPoints(self, rings: str) -> int:
        sets = [set() for _ in range(10)]
        for i in range(0, len(rings), 2):
            sets[int(rings[i + 1])].add(rings[i])
        return sum(len(s) == 3 for s in sets)
