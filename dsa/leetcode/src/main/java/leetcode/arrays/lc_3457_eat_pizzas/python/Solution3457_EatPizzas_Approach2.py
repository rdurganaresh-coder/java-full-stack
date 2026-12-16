# Problem: Eat Pizzas!
# Approach: Python3 || 9 lines,  odds then evens     || T/S: 78% / 82%
# Source: https://leetcode.com/problems/eat-pizzas/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3457_EatPizzas_Approach2:
    def maxWeight(self, pizzas: List[int]) -> int:

        pizzas.sort()

        n = len(pizzas)
        odds, evens, ans = n//4 - n//8, n//8, 0

        for _ in range(odds): 
            ans+= pizzas.pop()

        for _ in range(evens):
            pizzas.pop()
            ans+= pizzas.pop()

        return ans
