# Problem: Calculate Amount Paid in Taxes
# Approach: Linear Solution
# Source: https://leetcode.com/problems/calculate-amount-paid-in-taxes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2303_CalculateAmountPaidInTaxes_Approach2:
    def calculateTax(self, brackets: List[List[int]], income: int) -> float:
        res = prev = 0
        for upper, precent in brackets:
            curr = min(income, upper) - prev
            res += curr * precent / 100
            prev += curr
            if prev >= income:
                break
        return res
