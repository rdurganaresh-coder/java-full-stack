# Problem: Water Bottles II
# Approach: Easy Solution || Beats 100% || JAVA,C++,PYTHON
# Source: https://leetcode.com/problems/water-bottles-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3100_WaterBottlesIi_Approach3:
    def maxBottlesDrunk(self, numBottles: int, numExchange: int) -> int:
        bottleDrunk = numBottles
        emptyBottles = numBottles

        while emptyBottles >= numExchange:
            emptyBottles -= numExchange
            numExchange += 1
            bottleDrunk += 1
            emptyBottles += 1
        return bottleDrunk
