# Problem: Minimum Operations to Make Columns Strictly Increasing
# Approach: Python3 || 6 lines, mapping  || T/S: 57% / 53%
# Source: https://leetcode.com/problems/minimum-operations-to-make-columns-strictly-increasing/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach1:
    def minimumOperations(self, grid: List[List[int]]) -> int:

        def sm(row: List[int])-> int:
            init = sum(row)

            for i in range(1, len(row)):
                row[i] = max(row[i], row[i-1] + 1)

            return sum(row) - init


        return sum(map(sm, map(list, zip(*grid))))
