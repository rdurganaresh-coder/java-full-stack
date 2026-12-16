# Problem: Calculate Amount Paid in Taxes
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/calculate-amount-paid-in-taxes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2303_CalculateAmountPaidInTaxes_Approach3:
    def calculateTax(self, brackets: list[list[int]], income: int) -> float:
        taxes = 0
        start = 0
        for brak in brackets:
            toTax = min(income, brak[0])- start
            taxes += toTax*brak[1]/100
            start = brak[0]
            if start >= income:
                break
        return taxes
