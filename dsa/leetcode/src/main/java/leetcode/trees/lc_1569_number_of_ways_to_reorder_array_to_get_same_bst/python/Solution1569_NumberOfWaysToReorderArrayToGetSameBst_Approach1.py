# Problem: Number of Ways to Reorder Array to Get Same BST
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/number-of-ways-to-reorder-array-to-get-same-bst/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach1:
    def numOfWays(self, nums: List[int]) -> int:
        mod = 10 ** 9 + 7

        def dfs(nums):
            m = len(nums)
            if m < 3: 
                return 1
            left_nodes = [a for a in nums if a < nums[0]]
            right_nodes = [a for a in nums if a > nums[0]]
            return dfs(left_nodes) * dfs(right_nodes) * comb(m - 1, len(left_nodes)) % mod

        return (dfs(nums) - 1) % mod
