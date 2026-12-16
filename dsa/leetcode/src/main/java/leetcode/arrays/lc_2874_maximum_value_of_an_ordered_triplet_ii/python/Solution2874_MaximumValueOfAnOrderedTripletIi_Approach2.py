# Problem: Maximum Value of an Ordered Triplet II
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/maximum-value-of-an-ordered-triplet-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2874_MaximumValueOfAnOrderedTripletIi_Approach2:
    def maximumTripletValue(self, nums: List[int]) -> int:
        n = len(nums)
        res, imax, dmax = 0, 0, 0
        for k in range(n):
            res = max(res, dmax * nums[k])
            dmax = max(dmax, imax - nums[k])
            imax = max(imax, nums[k])
        return res
