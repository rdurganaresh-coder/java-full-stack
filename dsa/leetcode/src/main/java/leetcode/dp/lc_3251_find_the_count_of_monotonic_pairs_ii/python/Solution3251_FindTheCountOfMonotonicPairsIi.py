# Problem: Find the Count of Monotonic Pairs II
# Approach: 100% Beats | (C, C++, Python, Java, JS, Go, Swift, PHP) | Easy Sorting
# Source: https://leetcode.com/problems/find-the-count-of-monotonic-pairs-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3251_FindTheCountOfMonotonicPairsIi(object):
    def countOfPairs(self, nums):
        MOD = 1000000007
        n = len(nums)
        dp = [0] * 1001
        for s in range(nums[0] + 1):
            dp[s] = 1

        for i in range(1, n):
            pref = [0] * 1001
            pref[0] = dp[0]
            for s in range(1, 1001):
                pref[s] = (pref[s - 1] + dp[s]) % MOD

            next_dp = [0] * 1001
            diff = max(0, nums[i] - nums[i - 1])
            for s in range(diff, nums[i] + 1):
                next_dp[s] = pref[s - diff]
            dp = next_dp

        return sum(dp[:nums[-1] + 1]) % MOD
