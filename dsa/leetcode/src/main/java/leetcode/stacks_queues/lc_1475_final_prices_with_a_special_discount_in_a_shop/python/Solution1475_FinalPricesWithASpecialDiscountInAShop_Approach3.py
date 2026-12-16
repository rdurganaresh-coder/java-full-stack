# Problem: Final Prices With a Special Discount in a Shop
# Approach: 😼 O(n) Monotonic Stack; 4 APPROACHES; Beats 💯%; Java | Python | JavaScript | C++
# Source: https://leetcode.com/problems/final-prices-with-a-special-discount-in-a-shop/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach3:
    def finalPrices(self, prices):
        r = [0] * len(prices)
        for i in range(len(prices)):
            newPrice = prices[i]
            for j in range(i+1, len(prices)):
                if prices[j] <= prices[i]:
                    newPrice -= prices[j]
                    break
            r[i] = newPrice
        return r
