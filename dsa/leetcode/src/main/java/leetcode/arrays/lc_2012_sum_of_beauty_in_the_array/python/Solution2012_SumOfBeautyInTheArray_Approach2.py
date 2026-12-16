# Problem: Sum of Beauty in the Array
# Approach: Prefix and Suffix Approach
# Source: https://leetcode.com/problems/sum-of-beauty-in-the-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2012_SumOfBeautyInTheArray_Approach2:
    def sumOfBeauties(self, nums: List[int]) -> int:
        res = 0
        n = len(nums)
        pm = - float('inf')
        prefix_max = [0] * n
        sm = float('inf')
        suffix_min = [0] * n

        for i in range(len(nums)):
            pm = max(pm, nums[i])
            prefix_max[i] = pm
        for i in range(len(nums)-1,-1,-1):
            sm = min(sm, nums[i])
            suffix_min[i] = sm

        for i in range(1, len(nums)-1):
            if prefix_max[i-1] < nums[i] < suffix_min[i+1]:
                res += 2
            elif nums[i-1] < nums[i] < nums[i+1]:
                res += 1
            else:
                res += 0
        return res
