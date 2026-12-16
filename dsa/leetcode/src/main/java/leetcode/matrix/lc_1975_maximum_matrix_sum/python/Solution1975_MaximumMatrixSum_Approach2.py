# Problem: Maximum Matrix Sum
# Approach: ✅ CLEAN CODE 💯 ✅ ⚡ TIME: O(n^2) SPACE: O(1) ⚡ GREEDY + PARITY
# Source: https://leetcode.com/problems/maximum-matrix-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1975_MaximumMatrixSum_Approach2(object):
    def maxMatrixSum(self, matrix):
        totalSum = 0
        neg = 0
        minAbs = float('inf')

        for row in matrix:
            for v in row:
                if v < 0:
                    neg += 1
                av = abs(v)
                totalSum += av
                minAbs = min(minAbs, av)

        return totalSum if neg % 2 == 0 else totalSum - 2 * minAbs
