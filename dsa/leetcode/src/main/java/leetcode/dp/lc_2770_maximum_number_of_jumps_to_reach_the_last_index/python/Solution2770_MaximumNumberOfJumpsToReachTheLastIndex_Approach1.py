# Problem: Maximum Number of Jumps to Reach the Last Index
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/maximum-number-of-jumps-to-reach-the-last-index/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach1:
    def maximumJumps(self, nums: List[int], target: int) -> int:
        @cache
        def dfs(i: int):
            if i == len(nums) - 1:
                return 0

            res = -inf
            for j in range(i + 1, len(nums)):
                if abs(nums[i] - nums[j]) <= target:
                    res = max(res, dfs(j) + 1)
            return res

        ans = dfs(0)
        return -1 if ans < 0 else ans
