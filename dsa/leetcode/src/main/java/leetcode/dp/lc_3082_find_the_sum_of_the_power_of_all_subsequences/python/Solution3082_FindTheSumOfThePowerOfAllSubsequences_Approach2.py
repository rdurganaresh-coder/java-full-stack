# Problem: Find the Sum of the Power of All Subsequences
# Approach: Counting Subsets with Target Sum Using Recursive Memoization
# Source: https://leetcode.com/problems/find-the-sum-of-the-power-of-all-subsequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3082_FindTheSumOfThePowerOfAllSubsequences_Approach2:
    def sumOfPower(self, nums: List[int], k: int) -> int:
        n = len(nums)
        mod = 10**9 + 7

        @lru_cache(None)
        def solve(i, lastSum, cnt):
            if lastSum == k:
                # Remaining elements can be freely chosen
                return pow(2, n - cnt, mod)
            if i >= n or lastSum > k:
                return 0
            pick = solve(i + 1, lastSum + nums[i], cnt + 1)
            skip = solve(i + 1, lastSum, cnt)
            return (pick + skip) % mod

        return solve(0, 0, 0)
