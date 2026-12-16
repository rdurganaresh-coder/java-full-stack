# Problem: Minimum Money Required Before Transactions
# Approach: Minimum Money Required Before Transactions — Greedy Ordering & Resource Minimization Optimization.
# Source: https://leetcode.com/problems/minimum-money-required-before-transactions/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach1:
    def minimumMoney(self, transactions: List[List[int]]) -> int:
        maxInNegDiff = 0
        maxCashback = 0
        minMoney = 0

        for cost,cashback in transactions:
            if cashback >= cost:
                maxInNegDiff = max(maxInNegDiff,cost)
                continue

            minMoney += cost - cashback
            maxCashback = max(maxCashback, cashback)


        return minMoney + max(maxInNegDiff ,maxCashback)
