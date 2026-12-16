# Problem: Watering Plants II
# Approach: Watering plants using two pointers
# Source: https://leetcode.com/problems/watering-plants-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2105_WateringPlantsIi_Approach1:
    def minimumRefill(self, plants: List[int], capacityA: int, capacityB: int) -> int:
        n = len(plants)
        a = 0
        b = n-1
        if n==1:
            return 0

        refillcnt = 0
        cA = capacityA
        cB = capacityB
        while a<b:
            if capacityA>=plants[a]:
                capacityA -= plants[a]
            else:
                refillcnt += 1
                capacityA = cA - plants[a]
            a += 1
            if capacityB>=plants[b]:
                capacityB -= plants[b]
            else:
                refillcnt += 1
                capacityB = cB - plants[b]
            b -= 1
        if a==b:
            if capacityA<plants[a] and capacityB<plants[b]:
                refillcnt +=1
        return refillcnt
