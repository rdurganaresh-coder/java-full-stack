# Problem: Zigzag Grid Traversal With Skip
# Approach: Python3 || 2 lines, reverse, chain  || T/S: 99% / 84%
# Source: https://leetcode.com/problems/zigzag-grid-traversal-with-skip/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3417_ZigzagGridTraversalWithSkip_Approach2:
    def zigzagTraversal(self, grid: List[List[int]]) -> List[int]:

        for row in grid[1::2]: row.reverse()        # <-- 1)

        return list(chain(*grid))[::2]              # <-- 2) & 3)
