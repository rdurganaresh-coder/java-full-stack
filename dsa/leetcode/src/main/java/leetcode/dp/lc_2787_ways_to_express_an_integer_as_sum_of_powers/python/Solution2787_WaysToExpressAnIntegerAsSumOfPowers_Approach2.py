# Problem: Ways to Express an Integer as Sum of Powers
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/ways-to-express-an-integer-as-sum-of-powers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2787_WaysToExpressAnIntegerAsSumOfPowers_Approach2:
    def numberOfWays(self, n: int, x: int) -> int:
        MOD = 10**9 + 7
        dp = [0] * (n + 1)
        dp[0] = 1

        for i in range(1, n + 1):
            val = i**x
            if val > n:
                break
            for j in range(n, val - 1, -1):
                dp[j] = (dp[j] + dp[j - val]) % MOD

        return dp[n]
