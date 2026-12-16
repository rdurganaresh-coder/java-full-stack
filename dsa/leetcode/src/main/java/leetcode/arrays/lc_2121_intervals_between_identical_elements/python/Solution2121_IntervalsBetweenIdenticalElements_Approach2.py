# Problem: Intervals Between Identical Elements
# Approach: [Python3] Index Lookup + Prefix Sum
# Source: https://leetcode.com/problems/intervals-between-identical-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2121_IntervalsBetweenIdenticalElements_Approach2:
    def distance(self, arr: List[int]) -> List[int]:
        d = defaultdict(list)
        for i, num in enumerate(arr):
            d[num].append(i)
        intervals = [0] * len(arr)
        for idxs in d.values():
            k = len(idxs)
            l = 0          # prefix sum
            r = sum(idxs)  # suffix sum
            for j, idx in enumerate(idxs, start=1):
                r -= idx
                intervals[idx] = r - l + idx * (2 * j - k - 1)
                l += idx
        return intervals
