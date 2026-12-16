# Problem: Calculate Amount Paid in Taxes
# Approach: Tax Each Slice Between Bounds | C++ Java Python JS
# Source: https://leetcode.com/problems/calculate-amount-paid-in-taxes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2303_CalculateAmountPaidInTaxes_Approach1:
    def calculateTax(self, brackets: List[List[int]], income: int) -> float:
        n = len(brackets)
        t = 0.0
        x = 0.0
        for i in range(n):
            if brackets[i][0] > income:
                brackets[i][0] = income
            total = brackets[i][0] - x
            t += (total * brackets[i][1]) / 100
            if brackets[i][0] == income:
                break
            x = brackets[i][0]
        return t
