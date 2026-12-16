# Problem: Sum of Variable Length Subarrays
# Approach: Prefix Sum with Input Array - O(1) Extra Space | C++, Python, Java
# Source: https://leetcode.com/problems/sum-of-variable-length-subarrays/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3427_SumOfVariableLengthSubarrays_Approach1:
    def subarraySum(self, nums: List[int]) -> int:
        res = nums[0]
        for i in range(1, len(nums)):
            j = i - nums[i] - 1
            nums[i] += nums[i - 1]
            res += nums[i] - (0 if j < 0 else nums[j])
        return res
