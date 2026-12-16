# Problem: Find the Sum of the Power of All Subsequences
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/find-the-sum-of-the-power-of-all-subsequences/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3082_FindTheSumOfThePowerOfAllSubsequences_Approach1:
    def sumOfPower(self, nums: list[int], k: int) -> int:
        n = len(nums)
        dp = [[0] * (n + 1) for _ in range(k + 1)]
        dp[0][0] = 1
        for v in nums:
            for s in range(k, v - 1, -1):
                for l in range(n, 0, -1):
                    dp[s][l] = (dp[s][l] + dp[s - v][l - 1]) % (10**9 + 7)
        pow2 = [1] * (n + 1)
        for i in range(1, n + 1):
            pow2[i] = (pow2[i - 1] * 2) % (10**9 + 7)
        ans = 0
        for l in range(1, n + 1):
            ans = (ans + dp[k][l] * pow2[n - l]) % (10**9 + 7)
        return ans
