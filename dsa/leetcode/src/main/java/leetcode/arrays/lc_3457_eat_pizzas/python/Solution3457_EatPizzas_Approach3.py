# Problem: Eat Pizzas!
# Approach: [Python3] somewhat math 
# Source: https://leetcode.com/problems/eat-pizzas/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3457_EatPizzas_Approach3:
    def maxWeight(self, pizzas: List[int]) -> int:
        pizzas.sort()
        k = len(pizzas)//4
        gap = k//2
        ans = 0 
        for i, x in enumerate(reversed(nlargest(k+gap, pizzas))):  
            if i&1 and gap: gap -= 1
            else: ans += x
        return ans
