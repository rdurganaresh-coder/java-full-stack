# Problem: Find Minimum Cost to Remove Array Elements
# Approach: Python3 || 10 lines,  recursion  ||  T/S: 75% / 60%
# Source: https://leetcode.com/problems/find-minimum-cost-to-remove-array-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3469_FindMinimumCostToRemoveArrayElements_Approach1:
    def minCost(self, nums: List[int]) -> int:

        @lru_cache(3_000)
        def dp(i, num):

            if i >= n:
                return num
            if i >= n - 1:
                return max(nums[i], num)

            lo, md, hi = sorted([num, nums[i], nums[i+1]])

            return min(hi + dp(i+2,lo), hi + dp(i+2,md), md + dp(i+2, hi))

        n = len(nums)
        return dp(1, nums[0])
