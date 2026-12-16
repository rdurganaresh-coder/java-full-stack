# Problem: Best Time to Buy and Sell Stock II
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0122_BestTimeToBuyAndSellStockIi_Approach2:
    def maxProfit(self, prices: List[int]) -> int:
        max_profit = 0
        for i in range(1, len(prices)):
            if prices[i] > prices[i-1]:
                max_profit += prices[i] - prices[i-1]
        return max_profit
