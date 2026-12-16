# Problem: Inverse Coin Change
# Approach: Inverse Coin Change - Beats 100% | Simple Tabulation Approach | C++ | Java | Python |
# Source: https://leetcode.com/problems/inverse-coin-change/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3592_InverseCoinChange_Approach1:
    def findCoins(self, numWays):
        n = len(numWays)

        ans = []
        dp = [0] * (n + 1)
        dp[0] = 1

        for i in range(1, n + 1):
            numWays[i - 1] -= dp[i]

            if numWays[i - 1] == 1:
                ans.append(i)
                for j in range(i, n + 1):
                    dp[j] += dp[j - i]
            elif numWays[i - 1] < 0 or numWays[i - 1] > 1:
                return []

        return ans
