# Problem: Minimum Operations to Exceed Threshold Value II
# Approach: Better than Queue(Heap). Beats 100.00% runtime, 100.00% memory
# Source: https://leetcode.com/problems/minimum-operations-to-exceed-threshold-value-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach2:
    def minOperations(self, a: List[int], k: int) -> int:
        a.sort()
        i = j = count = 0

        while True:
            if i < len(a) and (j >= count or a[i] <= a[j]):
                x = a[i]
                i += 1
            else:
                x = a[j]
                j += 1

            if x >= k:
                return count

            if i < len(a) and (j >= count or a[i] <= a[j]):
                y = a[i]
                i += 1
            else:
                y = a[j]
                j += 1

            a[count] = 2 * x + y
            count += 1
        return -1
