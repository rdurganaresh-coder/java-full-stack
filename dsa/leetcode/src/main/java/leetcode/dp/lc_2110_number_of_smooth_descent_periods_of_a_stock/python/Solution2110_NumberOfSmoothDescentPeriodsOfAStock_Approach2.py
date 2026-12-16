# Problem: Number of Smooth Descent Periods of a Stock
# Approach: 3 kinds of  branchless codes|beats 100%
# Source: https://leetcode.com/problems/number-of-smooth-descent-periods-of-a-stock/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2110_NumberOfSmoothDescentPeriodsOfAStock_Approach2:
    def getDescentPeriods(self, prices: List[int]) -> int:
        sum, des, prev=0, 0, -1
        for x in prices:
            des=(-((x+1)==prev) & des)+1
            sum+=des
            prev=x
        return sum
