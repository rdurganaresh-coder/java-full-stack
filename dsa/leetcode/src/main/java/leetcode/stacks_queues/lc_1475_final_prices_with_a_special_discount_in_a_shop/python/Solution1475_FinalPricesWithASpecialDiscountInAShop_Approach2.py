# Problem: Final Prices With a Special Discount in a Shop
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/final-prices-with-a-special-discount-in-a-shop/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach2:
    def finalPrices(self, prices: List[int]) -> List[int]:
        # Create a copy of prices array to store discounted prices
        result = prices.copy()

        stack = deque()

        for i in range(len(prices)):
            # Process items that can be discounted by current price
            while stack and prices[stack[-1]] >= prices[i]:
                # Apply discount to previous item using current price
                result[stack.pop()] -= prices[i]
            # Add current index to stack
            stack.append(i)

        return result
