# Problem: Number of Smooth Descent Periods of a Stock
# Approach: Python3 || Triangle numbers   || T/S: 85% / 90%
# Source: https://leetcode.com/problems/number-of-smooth-descent-periods-of-a-stock/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach3:
    def getDescentPeriods(self, prices: List[int]) -> int:

        tally, ans = 1, 0
        triangle = lambda x: x * (x + 1)//2

        for p1, p2 in pairwise(prices):
            if p1 - p2 == 1:
                tally+= 1
            else:
                ans+= triangle(tally)
                tally = 1

        ans+= triangle(tally)

        return  ans
