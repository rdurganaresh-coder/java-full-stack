# Problem: Minimum Increments for Target Multiples in an Array
# Approach: [Python3] mask dp 
# Source: https://leetcode.com/problems/minimum-increments-for-target-multiples-in-an-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3444_MinimumIncrementsForTargetMultiplesInAnArray_Approach2:
    def minimumIncrements(self, nums: List[int], target: List[int]) -> int:
        n = len(nums)
        t = len(target)

        @cache
        def fn(i, m): 
            """Return """
            if i == n: return 0 if m == 0 else inf 
            ans = fn(i+1, m)
            for mm in range(1<<t): 
                if m & mm == mm: 
                    cand = 1
                    for j in range(t): 
                        if (m ^ mm) & 1<<j: cand = lcm(cand, target[j])
                    r = (cand - nums[i] % cand) % cand 
                    ans = min(ans, r + fn(i+1, mm))
            return ans 

        return fn(0, (1<<t)-1)
