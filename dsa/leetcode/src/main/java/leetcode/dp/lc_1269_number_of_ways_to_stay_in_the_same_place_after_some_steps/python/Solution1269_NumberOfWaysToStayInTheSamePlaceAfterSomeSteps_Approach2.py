# Problem: Number of Ways to Stay in the Same Place After Some Steps
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/number-of-ways-to-stay-in-the-same-place-after-some-steps/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach2:
    def numWays(self, steps: int, arrLen: int) -> int:
        MOD = 10 ** 9 + 7
        arrLen = min(arrLen, steps)
        dp = [[0] * (steps + 1) for _ in range(arrLen)]
        dp[0][0] = 1

        for remain in range(1, steps + 1):
            for curr in range(arrLen - 1, -1, -1):
                ans = dp[curr][remain - 1]

                if curr > 0:
                    ans = (ans + dp[curr - 1][remain - 1]) % MOD

                if curr < arrLen - 1:
                    ans = (ans + dp[curr + 1][remain - 1]) % MOD

                dp[curr][remain] = ans

        return dp[0][steps]
