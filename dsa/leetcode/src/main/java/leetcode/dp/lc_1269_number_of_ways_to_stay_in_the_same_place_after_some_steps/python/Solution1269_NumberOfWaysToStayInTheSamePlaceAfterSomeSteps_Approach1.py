# Problem: Number of Ways to Stay in the Same Place After Some Steps
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/number-of-ways-to-stay-in-the-same-place-after-some-steps/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1269_NumberOfWaysToStayInTheSamePlaceAfterSomeSteps_Approach1:
    def numWays(self, steps: int, arrLen: int) -> int:
        @cache
        def dp(curr, remain):
            if remain == 0:
                if curr == 0:
                    return 1

                return 0

            ans = dp(curr, remain - 1)
            if curr > 0:
                ans = (ans + dp(curr - 1, remain - 1)) % MOD

            if curr < arrLen - 1:
                ans = (ans + dp(curr + 1, remain - 1)) % MOD

            return ans

        MOD = 10 ** 9 + 7
        return dp(0, steps)
