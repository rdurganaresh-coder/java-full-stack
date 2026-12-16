# Problem: Subarrays Distinct Element Sum of Squares I
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/subarrays-distinct-element-sum-of-squares-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach1:
    def sumCounts(self, nums: List[int]) -> int:
        n = len(nums)
        res = 0
        for i in range(n):
            s = set()
            for j in range(i, n):
                s.add(nums[j])
                res += len(s) * len(s)
        return res
