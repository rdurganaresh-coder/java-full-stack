# Problem: Number of Ways to Buy Pens and Pencils
# Approach:  ✨SUPER EASY FOR BEGINNERS 👏
# Source: https://leetcode.com/problems/number-of-ways-to-buy-pens-and-pencils/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2240_NumberOfWaysToBuyPensAndPencils:
    def waysToBuyPensPencils(self, total: int, cost1: int, cost2: int) -> int:

        c = 0
        ran =  total // cost1
        rem = total % cost1
        for i in range(ran+1):
            num = total - (i * cost1)

            nnum = num // cost2
            c += nnum + 1

        return c
