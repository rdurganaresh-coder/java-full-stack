# Problem: Maximum Number That Sum of the Prices Is Less Than or Equal to K
# Approach: [Python3] Binary search with explaination
# Source: https://leetcode.com/problems/maximum-number-that-sum-of-the-prices-is-less-than-or-equal-to-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3007_MaximumNumberThatSumOfThePricesIsLessThanOrEqualToK:
    def findMaximumNumber(self, k: int, x: int) -> int:
        def priceSum(num, x):
            left_most_bit = int(log(num, 2) + 1)
            num += 1
            result = 0

            for i in range(x, left_most_bit+1, x):
                block_size = 2 ** i
                number_of_full_block = num // block_size
                full_blocks_ones = number_of_full_block * (block_size // 2)
                rest_ones = max(0, (num % block_size) - (block_size // 2))
                result += full_blocks_ones + rest_ones
            return result

        l = 1
        r = 10 ** 15

        while l <= r:
            mid = (l + r) // 2
            cur_cost = priceSum(mid, x)
            if cur_cost <= k:
                l = mid + 1
            elif cur_cost > k:
                r = mid - 1
        return l - 1
