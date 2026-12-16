# Problem: Best Time to Buy and Sell Stock II
# Approach: Greedy Wins Here - Easy Initutive Solution⚡
# Source: https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0122_BestTimeToBuyAndSellStockIi_Approach1:
    def maxProfit(self, prices: List[int]) -> int:
        profit = 0

        # Every upward step can be taken as a separate transaction.
        # Adding all positive day-to-day gains equals the optimal total profit.
        for i in range(1, len(prices)):
            if prices[i] > prices[i - 1]:
                profit += prices[i] - prices[i - 1]

        return profit
