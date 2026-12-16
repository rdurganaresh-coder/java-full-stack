# Problem: Minimum Subarrays in a Valid Split
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-subarrays-in-a-valid-split/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2464_MinimumSubarraysInAValidSplit:
    def validSubarraySplit(self, nums: List[int]) -> int:
        n = len(nums)
        dp = [inf] * (n + 1)
        dp[0] = 0
        for i in range(1, n + 1):
            for j in range(1, i + 1):
                if math.gcd(nums[i - 1], nums[j - 1]) > 1:
                    dp[i] = min(dp[i], dp[j - 1] + 1)
        return -1 if dp[n] == inf else dp[n]
