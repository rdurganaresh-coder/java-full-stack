# Problem: Best Time to Buy and Sell Stock
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/best-time-to-buy-and-sell-stock/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0121_BestTimeToBuyAndSellStock_Approach2:
    def maxProfit(self, prices: List[int]) -> int:
        res = 0
        
        lowest = prices[0]
        for price in prices:
            if price < lowest:
                lowest = price
            res = max(res, price - lowest)
        return res
