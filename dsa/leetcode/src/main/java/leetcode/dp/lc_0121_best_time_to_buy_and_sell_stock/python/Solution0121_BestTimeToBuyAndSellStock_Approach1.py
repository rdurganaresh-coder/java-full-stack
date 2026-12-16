# Problem: Best Time to Buy and Sell Stock
# Approach: 【Video】Keep minimum price solution
# Source: https://leetcode.com/problems/best-time-to-buy-and-sell-stock/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0121_BestTimeToBuyAndSellStock_Approach1:
    def maxProfit(self, prices: List[int]) -> int:
        buy_price = prices[0]
        profit = 0

        for p in prices[1:]:
            if buy_price > p:
                buy_price = p

            profit = max(profit, p - buy_price)

        return profit
