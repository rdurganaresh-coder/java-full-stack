# Problem: Delete and Earn
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/delete-and-earn/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# House Robber Style
# Time Complexity O(n)
# Space Complexity O(n)
class Solution0740_DeleteAndEarn(object):
    def deleteAndEarn(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """

        upperLimit = max(nums) + 1 
        store = [0] * upperLimit

        for num in nums:
            store[num] += num

        dp = [0] * upperLimit

        dp[1] = 1 * store[1]
        for i in range(2, upperLimit):
            dp[i] = max(dp[i - 2] + store[i], dp[i - 1])

        return dp[-1]
