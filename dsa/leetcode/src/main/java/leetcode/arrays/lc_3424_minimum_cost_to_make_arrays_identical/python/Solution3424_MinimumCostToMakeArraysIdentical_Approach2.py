# Problem: Minimum Cost to Make Arrays Identical
# Approach: Most Optimal Solution ✅Beats 100% | C++| Java | Python | JavaScript
# Source: https://leetcode.com/problems/minimum-cost-to-make-arrays-identical/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3424_MinimumCostToMakeArraysIdentical_Approach2:
    def minCost(self, arr, brr, k):
        length = len(arr)

        raw = 0
        for i in range(length):
            raw += abs(arr[i] - brr[i])

        tmp = sorted(arr)
        dst = sorted(brr)

        srt = k
        for i in range(length):
            srt += abs(tmp[i] - dst[i])

        return min(raw, srt)
