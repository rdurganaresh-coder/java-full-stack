# Problem: Ways to Express an Integer as Sum of Powers
# Approach: ✅ Simple Trick 💡🚀| 100% Runtime Beat 🚀 | 🧩 Optimal Sum of Powers using 1D DP 💡        
# Source: https://leetcode.com/problems/ways-to-express-an-integer-as-sum-of-powers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


MOD = 1_000_000_007

class Solution2787_WaysToExpressAnIntegerAsSumOfPowers_Approach3:
    def numberOfWays(self, n: int, x: int) -> int:
        # precompute powers
        powers = []
        i = 1
        while True:
            p = pow(i, x)
            if p > n:
                break
            powers.append(p)
            i += 1

        dp = [0] * (n + 1)
        dp[0] = 1
        for p in powers:
            for s in range(n, p - 1, -1):
                dp[s] = (dp[s] + dp[s - p]) % MOD

        return dp[n]
