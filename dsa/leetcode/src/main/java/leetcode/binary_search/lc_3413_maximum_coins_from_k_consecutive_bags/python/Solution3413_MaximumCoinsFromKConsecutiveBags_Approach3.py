# Problem: Maximum Coins From K Consecutive Bags
# Approach: Python3 ||  iteration w/ helper       || T/S: 83% / 98%
# Source: https://leetcode.com/problems/maximum-coins-from-k-consecutive-bags/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3413_MaximumCoinsFromKConsecutiveBags_Approach3:
    def maximumCoins(self, coins: List[List[int]], k: int) -> int:

        def helper(left, rght, amnt):
            return max((rght - left + 1) * amnt, 0)


        coins.sort(key = lambda x: x[0])

        i, coinCnt, ans, n = 0, 0, 0, len(coins)
        iLeft, iRght, iAmnt = coins[0]


        for j, (jLeft, jRght, jAmnt) in enumerate(coins):

            while i < n and helper(coins[i][0], jRght, 1) >= k:    
                iLeft, iRght, iAmnt = coins[i]

                iPartial = max(0, helper(jLeft, iLeft + k-1, jAmnt))
                ans = max(coinCnt + iPartial,  ans) 

                coinCnt -= helper(*coins[i])
                i += 1


            coinCnt += helper(*coins[j])

            if i < n and coins[i][0] != iLeft:
                jPartial = max(0, helper(jRght, iRght + k-1, iAmnt))
                ans = max(coinCnt + jPartial, ans) 

        return max(ans, coinCnt)
