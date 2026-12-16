# Problem: Zigzag Grid Traversal With Skip
# Approach: Python Solution
# Source: https://leetcode.com/problems/zigzag-grid-traversal-with-skip/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3417_ZigzagGridTraversalWithSkip_Approach1:
    def zigzagTraversal(self, grid: List[List[int]]) -> List[int]:
        res = []
        for i, r in enumerate(grid):
            res += r[::-1] if i % 2 else r
        return res[::2]
