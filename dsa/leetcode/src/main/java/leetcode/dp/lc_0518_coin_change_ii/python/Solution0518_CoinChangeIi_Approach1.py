# Problem: Coin Change II
# Approach: 【Video】Dynamic Programming Solution
# Source: https://leetcode.com/problems/coin-change-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0518_CoinChangeIi_Approach1:
    def change(self, amount: int, coins: List[int]) -> int:

        dp = [0] * (amount + 1)
        dp[0] = 1

        for c in coins:
            for a in range(c, amount + 1): # I updated my code here. (start from c and remove if statement. In the video, start from 1).
                dp[a] += dp[a-c]

        return dp[amount]
