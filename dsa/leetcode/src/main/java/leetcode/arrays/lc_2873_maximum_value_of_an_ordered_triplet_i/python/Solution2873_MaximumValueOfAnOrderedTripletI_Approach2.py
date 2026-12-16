# Problem: Maximum Value of an Ordered Triplet I
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/maximum-value-of-an-ordered-triplet-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2873_MaximumValueOfAnOrderedTripletI_Approach2:
    def maximumTripletValue(self, nums: List[int]) -> int:
        n = len(nums)
        res = 0
        for k in range(2, n):
            maxPrefix = nums[0]
            for j in range(1, k):
                res = max(res, (maxPrefix - nums[j]) * nums[k])
                maxPrefix = max(maxPrefix, nums[j])
        return res
