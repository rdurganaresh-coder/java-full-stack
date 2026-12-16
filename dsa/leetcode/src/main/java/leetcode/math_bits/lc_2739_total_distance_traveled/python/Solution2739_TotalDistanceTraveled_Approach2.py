# Problem: Total Distance Traveled
# Approach: Recurse Four Liters at a Time | C++ Java Python JS
# Source: https://leetcode.com/problems/total-distance-traveled/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2739_TotalDistanceTraveled_Approach2:
    def distanceTraveled(self, mainTank: int, additionalTank: int) -> int:
        if mainTank < 5:
            return mainTank * 10
        if additionalTank == 0:
            return mainTank * 10
        return self.distanceTraveled(mainTank - 4, additionalTank - 1) + 50
