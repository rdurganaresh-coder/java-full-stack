# Problem: Sum of Variable Length Subarrays
# Approach: Python Prefix Sum
# Source: https://leetcode.com/problems/sum-of-variable-length-subarrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3427_SumOfVariableLengthSubarrays_Approach2:
    def subarraySum(self, nums: List[int]) -> int:
        pref = [0] * (len(nums) + 1)
        for i in range(1, len(nums) + 1):
            pref[i] += pref[i-1] + nums[i-1]

        res = 0
        for i in range(len(nums)):
            start = max(0, i - nums[i])
            res += pref[i+1] - pref[start]

        return res
