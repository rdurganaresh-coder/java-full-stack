# Problem: Final Prices With a Special Discount in a Shop
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/final-prices-with-a-special-discount-in-a-shop/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach1:
    def finalPrices(self, prices: List[int]) -> List[int]:
        # Create a copy of original prices array to store discounted prices
        result = prices.copy()

        for i in range(len(prices)):
            # Look for first smaller or equal price that comes after current item
            for j in range(i + 1, len(prices)):
                if prices[j] <= prices[i]:
                    # Apply discount by subtracting prices[j] from current price
                    result[i] = prices[i] - prices[j]
                    break

        return result
