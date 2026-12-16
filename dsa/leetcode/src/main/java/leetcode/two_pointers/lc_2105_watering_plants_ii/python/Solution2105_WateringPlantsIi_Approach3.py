# Problem: Watering Plants II
# Approach: 2 pointers, Neat & clean
# Source: https://leetcode.com/problems/watering-plants-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2105_WateringPlantsIi_Approach3:
    def minimumRefill(self, plants: List[int], capacityA: int, capacityB: int) -> int:
        waterA = capacityA
        waterB = capacityB
        i = 0
        total = 0
        j = len(plants) - 1
        flag = True
        while flag:
            if i < j:
                if plants[i] <= waterA:
                    waterA -= plants[i]
                else:
                    total += 1
                    waterA = capacityA - plants[i]
                i += 1

                if plants[j] <= waterB:
                    waterB -= plants[j]

                else:
                    total += 1
                    waterB = capacityB - plants[j]
                j -= 1            
            else:
                if i == j and max(waterA, waterB) < plants[i]:
                    total += 1
                flag = False
        return total
