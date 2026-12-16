# Problem: Account Balance After Rounded Purchase
# Approach: easy aF.
# Source: https://leetcode.com/problems/account-balance-after-rounded-purchase/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2806_AccountBalanceAfterRoundedPurchase:
    def accountBalanceAfterPurchase(self, purchaseAmount: int) -> int:

        remainder = purchaseAmount % 10

        if remainder >= 5:
            purchaseAmount += (10 - remainder)
        else:
            purchaseAmount -= remainder

        return 100 - purchaseAmount
