# Problem: Identify the Largest Outlier in an Array
# Approach: Python3 || 6 lines, sort and check  || T/S: 51% / 58%
# Source: https://leetcode.com/problems/identify-the-largest-outlier-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3371_IdentifyTheLargestOutlierInAnArray:
    def getLargestOutlier(self, nums: List[int]) -> int:

        ctr, sm = Counter(nums), sum(nums)
        cands = sorted(ctr, reverse = True)

        for n in cands:
            d, m = divmod(sm - n, 2)
            if m: continue

            if d in cands and (d != n or ctr[d] > 1): return n
