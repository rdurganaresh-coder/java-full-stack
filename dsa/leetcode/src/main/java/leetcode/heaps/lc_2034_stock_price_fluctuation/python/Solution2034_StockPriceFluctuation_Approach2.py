# Problem: Stock Price Fluctuation
# Approach: Using SortedList and dictionary(HashMap) || Simple for Beginners to Understand || 😁✌️
# Source: https://leetcode.com/problems/stock-price-fluctuation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from sortedcontainers import SortedList
class StockPrice:

    def __init__(self):
        self.res = defaultdict(int)
        self.prev = float("-inf")
        self.ans = SortedList()

    def update(self, timestamp: int, price: int) -> None:
        if timestamp in self.res:
            temp = self.res[timestamp]
            self.ans.remove(temp)

        self.res[timestamp] = price
        self.prev = max(timestamp, self.prev)
        self.ans.add(price)

    def current(self) -> int:
        return self.res[self.prev]

    def maximum(self) -> int:
        return self.ans[-1]

    def minimum(self) -> int:
        return self.ans[0]



# Your StockPrice object will be instantiated and called as such:
# obj = StockPrice()
# obj.update(timestamp,price)
# param_2 = obj.current()
# param_3 = obj.maximum()
# param_4 = obj.minimum()
