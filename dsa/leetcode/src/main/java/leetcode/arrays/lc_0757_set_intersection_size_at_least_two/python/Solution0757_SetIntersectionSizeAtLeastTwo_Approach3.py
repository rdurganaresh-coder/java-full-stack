# Problem: Set Intersection Size At Least Two
# Approach: 13 Lines With Comments | Sorting TC: O(nlogn) SC: O(n)/O(1) | Tie-Break Trap | Java Python C++ JS Kt
# Source: https://leetcode.com/problems/set-intersection-size-at-least-two/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0757_SetIntersectionSizeAtLeastTwo_Approach3:
    def intersectionSizeTwo(self, intervals: List[List[int]]) -> int:
        intervals.sort(key=lambda x: (x[1], x[0]))         # end asc, then start asc
        res = [intervals[0][1] - 1, intervals[0][1]]       # two largest points of the first interval
        for start, end in intervals[1:]:
            last, second_last = res[-1], res[-2]
            if start > last:                               # 0 points inside: add two fresh points
                res.append(end - 1)
                res.append(end)
            elif start == last:                            # only `last` is inside: add end
                res.append(end)
            elif start > second_last:                      # only `last` is inside: add end
                res.append(end)
        return len(res)
