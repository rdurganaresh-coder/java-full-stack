# Problem: Number of Ways to Stay in the Same Place After Some Steps
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/number-of-ways-to-stay-in-the-same-place-after-some-steps/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach3:
    def numWays(self, steps: int, arrLen: int) -> int:
        MOD = 10 ** 9 + 7
        arrLen = min(arrLen, steps)
        dp = [0] * (arrLen)
        prevDp = [0] * (arrLen)
        prevDp[0] = 1

        for remain in range(1, steps + 1):
            dp = [0] * (arrLen)

            for curr in range(arrLen - 1, -1, -1):
                ans = prevDp[curr]

                if curr > 0:
                    ans = (ans + prevDp[curr - 1]) % MOD

                if curr < arrLen - 1:
                    ans = (ans + prevDp[curr + 1]) % MOD

                dp[curr] = ans

            prevDp = dp

        return dp[0]
