# Problem: Maximum Value of an Ordered Triplet I
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximum-value-of-an-ordered-triplet-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2873_MaximumValueOfAnOrderedTripletI_Approach1:
    def maximumTripletValue(self, nums: List[int]) -> int:
        n = len(nums)
        res = 0
        for i in range(n):
            for j in range(i + 1, n):
                for k in range(j + 1, n):
                    res = max(res, (nums[i] - nums[j]) * nums[k])
        return res
