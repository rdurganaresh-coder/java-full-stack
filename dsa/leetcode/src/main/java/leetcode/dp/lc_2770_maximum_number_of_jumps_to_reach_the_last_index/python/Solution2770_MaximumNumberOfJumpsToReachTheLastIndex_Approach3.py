# Problem: Maximum Number of Jumps to Reach the Last Index
# Approach: Dp | Segment tree + coordinate compression | Video solution available
# Source: https://leetcode.com/problems/maximum-number-of-jumps-to-reach-the-last-index/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach3:
    def maximumJumps(self, nums: List[int], target: int) -> int:
        n = len(nums)

        dp = [-1] * n

        # base case
        dp[0] = 0

        for i in range(n):

            # unreachable index
            if dp[i] == -1:
                continue

            for j in range(i + 1, n):

                diff = nums[j] - nums[i]

                if -target <= diff <= target:

                    dp[j] = max(dp[j], dp[i] + 1)

        return dp[-1]
