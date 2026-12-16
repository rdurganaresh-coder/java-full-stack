# Problem: Minimum Initial Energy to Finish Tasks
# Approach: Simple Logical Explanation | Greedy | Sorting | Binary Search
# Source: https://leetcode.com/problems/minimum-initial-energy-to-finish-tasks/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1665_MinimumInitialEnergyToFinishTasks_Approach3:
    def minimumEffort(self, shop: list[list[int]]) -> int:
        shop.sort(key=lambda x: x[1] - x[0], reverse=True)

        def test(bal):
            for cost, thresh in shop:
                if bal < thresh:
                    return False
                bal -= cost
            return True

        return bisect.bisect_left(range(10**9 + 1), True, key=test)
