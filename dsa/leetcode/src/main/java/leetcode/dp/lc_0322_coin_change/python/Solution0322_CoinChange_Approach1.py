# Problem: Coin Change
# Approach: 3 Methods | Beginner Friendly | DP 🔥 | Easy to Understand
# Source: https://leetcode.com/problems/coin-change/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0322_CoinChange_Approach1(object):
    def coinChange(self, coins, amount):
        """
        :type coins: List[int]
        :type amount: int
        :rtype: int
        """
        if amount < 0:
            return -1
        if amount == 0:
            return 0

        min_count = float('inf')

        for coin in coins:
            res = self.coinChange(coins, amount - coin)
            if res != -1:
                min_count = min(min_count, 1 + res)

        return min_count if min_count != float('inf') else -1
