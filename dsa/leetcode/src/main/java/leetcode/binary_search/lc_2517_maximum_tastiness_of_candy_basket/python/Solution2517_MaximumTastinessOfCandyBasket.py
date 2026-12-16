# Problem: Maximum Tastiness of Candy Basket
# Approach: Most Optimal || Binary Search
# Source: https://leetcode.com/problems/maximum-tastiness-of-candy-basket/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2517_MaximumTastinessOfCandyBasket:
    def maximumTastiness(self, price: list[int], k: int) -> int:
        price.sort()
        n = len(price)
        start, end = 1, price[-1] - price[0]
        ans = 0

        while start <= end:
            mid = start + (end - start) // 2
            count, currPrice = 1, price[0]

            for i in range(1, n):
                if price[i] >= currPrice + mid:
                    count += 1
                    currPrice = price[i]

            if count >= k:
                ans = mid
                start = mid + 1
            else:
                end = mid - 1

        return ans
