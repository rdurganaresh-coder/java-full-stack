# Problem: Watering Plants II
# Approach: Water the plants bud
# Source: https://leetcode.com/problems/watering-plants-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2105_WateringPlantsIi_Approach2:
    def minimumRefill(self, plants: List[int], capacityA: int, capacityB: int) -> int:
        i=0
        j= len(plants)-1
        ca= capacityA
        cb= capacityB
        refills=0
        while i<=j:
            if ca<plants[i]:
                ca= capacityA
                refills+=1
            ca-= plants[i]

            if cb<plants[j]:
                cb= capacityB
                refills+=1
            cb-= plants[j]

            i+=1
            j-=1

            if i==j:
                if max(ca,cb)<plants[i]:
                    refills+=1
                    i+=1
                    j-=1
                else:
                    i+=1
                    j-=1
        return refills
