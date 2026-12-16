# Problem: Split Array With Same Average
# Approach: Average-Based Subset Search | DFS + Memoization | Easy to Understand
# Source: https://leetcode.com/problems/split-array-with-same-average/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0805_SplitArrayWithSameAverage:
    def splitArraySameAverage(self, nums: List[int]) -> bool:

        from functools import lru_cache

        total_sum = sum(nums)
        nums.sort()
        n = len(nums)

        @lru_cache(None)
        def dfs(i,k,target):

            if k==0:
                return target==0

            if i==n or target<0 or k<0 :
                return False

            return dfs(i + 1, k - 1, target - nums[i]) or dfs(i + 1, k, target)


        for k in range(1,n//2+1): 
            if k*(total_sum)%n==0:
                target = k*(total_sum)//n
                if dfs(0,k,target):
                    return (True)


        return False
