# Problem: Apply Discount Every n Orders
# Approach: ✅ Cashier Remembers Two Things | Price Table + Counter
# Source: https://leetcode.com/problems/apply-discount-every-n-orders/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Cashier:
    def __init__(self, n: int, discount: int, products: list[int], prices: list[int]):
        self.n, self.discount = n, discount
        self.price = dict(zip(products, prices))
        self.customers = 0

    def getBill(self, product: list[int], amount: list[int]) -> float:
        self.customers += 1
        bill = sum(self.price[p] * a for p, a in zip(product, amount))
        if self.customers % self.n == 0:
            bill = bill * (100 - self.discount) / 100
        return bill
