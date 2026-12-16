# Problem: Minimum Cost to Make Arrays Identical
# Approach: python easy solution
# Source: https://leetcode.com/problems/minimum-cost-to-make-arrays-identical/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3424_MinimumCostToMakeArraysIdentical_Approach3:
    def minCost(self, arr: List[int], brr: List[int], k: int) -> int:
        if arr == brr:
            return 0
        count_arr = Counter(arr)
        count_brr = Counter(arr)

        count = 0
        for a, b in zip(arr, brr):
            count += abs(a - b)

        with_rearrange = k
        arr.sort()
        brr.sort()
        for a, b in zip(arr, brr):
            with_rearrange += abs(a - b)

        return min(count, with_rearrange)
