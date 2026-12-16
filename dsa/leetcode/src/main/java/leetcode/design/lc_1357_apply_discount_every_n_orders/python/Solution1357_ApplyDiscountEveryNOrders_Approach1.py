# Problem: Apply Discount Every n Orders
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/apply-discount-every-n-orders/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Cashier:
    def __init__(
        self, n: int, discount: int, products: List[int], prices: List[int]
    ):
        self.price = dict()
        for product, price in zip(products, prices):
            self.price[product] = price
        self.n = n
        self.discount = discount
        self.custom_id = 0

    def getBill(self, product: List[int], amount: List[int]) -> float:
        self.custom_id += 1
        payment = 0.0
        for k, v in zip(product, amount):
            payment += self.price[k] * v
        if self.custom_id % self.n == 0:
            payment -= payment * self.discount / 100
        return payment
