# Problem: Count Ways to Group Overlapping Ranges
# Approach: Simple Solution
# Source: https://leetcode.com/problems/count-ways-to-group-overlapping-ranges/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2580_CountWaysToGroupOverlappingRanges:
    def countWays(self, ranges: List[List[int]]) -> int:
        MOD = 10**9 + 7

        ranges.sort()

        groups = 0
        current_end = -1

        for start, end in ranges:
            if start > current_end:
                groups += 1
                current_end = end
            else:
                current_end = max(current_end, end)

        return pow(2, groups, MOD)
