# Problem: Longest Turbulent Subarray
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/longest-turbulent-subarray/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0978_LongestTurbulentSubarray_Approach1:
    def maxTurbulenceSize(self, A):
        N = len(A)
        if N < 2:
            return N

        ans = 1
        anchor = 0

        def compare(x, y):
            if x < y:
                return -1
            if x > y:
                return 1
            return 0

        for i in range(1, N):
            c = compare(A[i - 1], A[i])
            if c == 0:
                anchor = i
            else:
                if i == N - 1 or c * compare(A[i], A[i + 1]) != -1:
                    ans = max(ans, i - anchor + 1)
                    anchor = i
        return ans
