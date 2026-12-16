# Problem: Maximum Product of Three Numbers
# Approach: 1ms | Beats 71.43% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥
# Source: https://leetcode.com/problems/maximum-product-of-three-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0628_MaximumProductOfThreeNumbers_Approach2:
    def maximumProduct(self, nums: List[int]) -> int:

        max1 = float("-inf")
        max2 = float("-inf")
        max3 = float("-inf")

        min1 = float("inf")
        min2 = float("inf")

        for num in nums:

            if num >= max1:
                max3 = max2
                max2 = max1
                max1 = num
            elif num >= max2:
                max3 = max2
                max2 = num
            elif num >= max3:
                max3 = num

            if num <= min1:
                min2 = min1
                min1 = num
            elif num <= min2:
                min2 = num

        product1 = max1 * max2 * max3

        product2 = min1 * min2 * max1

        return max(product1, product2)
