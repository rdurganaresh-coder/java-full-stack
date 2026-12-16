# Problem: Maximum AND Sum of Array
# Approach: Python (Simple Bitmask DP)
# Source: https://leetcode.com/problems/maximum-and-sum-of-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2172_MaximumAndSumOfArray:
    def maximumANDSum(self, nums, numSlots):
        n = len(nums)

        @lru_cache(None)
        def function(i,mask1,mask2):
            if i == n:
                return 0 

            max_val = float("-inf")

            for j in range(numSlots):
                if (mask1>>j)&1 == 0:
                    max_val = max(max_val,(nums[i]&(j+1)) + function(i+1,mask1|(1<<j),mask2))
                elif (mask2>>j)&1 == 0:
                    max_val = max(max_val,(nums[i]&(j+1)) + function(i+1,mask1,mask2|(1<<j)))

            return max_val 


        return function(0,0,0)
