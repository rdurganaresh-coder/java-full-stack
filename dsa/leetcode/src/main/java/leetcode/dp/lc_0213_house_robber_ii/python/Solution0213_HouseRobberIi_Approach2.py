# Problem: House Robber II
# Approach: ✅Simplified DP Solution | 0ms | 100% Beats | Java | C++ | Python
# Source: https://leetcode.com/problems/house-robber-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from functools import lru_cache

class Solution0213_HouseRobberIi_Approach2:
    def memo(self, i, end, nums, dp):
        if i > end:
            return 0
        if dp[i] != -1:
            return dp[i]
        pick = nums[i] + self.memo(i + 2, end, nums, dp)
        dont = self.memo(i + 1, end, nums, dp)
        dp[i] = max(pick, dont)
        return dp[i]

    def rob(self, nums):
        n = len(nums)
        if n == 1:
            return nums[0]
        dp = [-1] * n
        one = self.memo(0, n - 2, nums, dp)
        dp = [-1] * n
        two = self.memo(1, n - 1, nums, dp)
        return max(one, two)
