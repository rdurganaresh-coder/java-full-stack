# Problem: Maximum Number of Jumps to Reach the Last Index
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/maximum-number-of-jumps-to-reach-the-last-index/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from typing import List


class Solution2770_MaximumNumberOfJumpsToReachTheLastIndex_Approach2:
    def maximumJumps(self, nums: List[int], target: int) -> int:
        n = len(nums)
        dp = [float("-inf")] * n
        dp[0] = 0

        for i in range(1, n):
            for j in range(i):
                if abs(nums[j] - nums[i]) <= target:
                    dp[i] = max(dp[i], dp[j] + 1)

        return -1 if dp[n - 1] < 0 else dp[n - 1]
