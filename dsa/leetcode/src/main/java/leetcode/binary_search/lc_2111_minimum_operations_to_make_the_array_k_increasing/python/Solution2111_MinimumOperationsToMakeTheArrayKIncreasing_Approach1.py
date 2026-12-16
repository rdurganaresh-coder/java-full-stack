# Problem: Minimum Operations to Make the Array K-Increasing
# Approach: Minimum Operations to Make the Array K-Increasing — LIS-Based Sequence Transformation Optimization.
# Source: https://leetcode.com/problems/minimum-operations-to-make-the-array-k-increasing/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2111_MinimumOperationsToMakeTheArrayKIncreasing_Approach1:
    def kIncreasing(self, arr: List[int], k: int) -> int:

        n = len(arr)
        keep = 0

        for i in range(k):
            g = []
            for j in range(i, n, k):
                x = arr[j]
                idx = bisect_right(g, x)
                if idx == len(g):
                    g.append(x)
                else:
                    g[idx] = x
            keep += len(g)

        return n - keep
