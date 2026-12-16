# Problem: Best Time to Buy and Sell Stock III
# Approach: 【Video】Check 4 events in a single loop!
# Source: https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0123_BestTimeToBuyAndSellStockIii_Approach1:
    def maxProfit(self, prices: List[int]) -> int:        
        buy1 = -prices[0]
        sell1 = 0
        buy2 = -prices[0]
        sell2 = 0

        for i in range(1, len(prices)):
            price = prices[i]

            buy1 = max(buy1, -price)
            sell1 = max(sell1, buy1 + price)
            buy2 = max(buy2, sell1 - price)
            sell2 = max(sell2, buy2 + price)

        return sell2
