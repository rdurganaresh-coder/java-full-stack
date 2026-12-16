# Problem: Maximize Happiness of Selected Children
# Approach: Sorting + Greedy [ Python / C++ ] | Christmas Queue of Joy 🎅🏻 
# Source: https://leetcode.com/problems/maximize-happiness-of-selected-children/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3075_MaximizeHappinessOfSelectedChildren_Approach3:
    def maximumHappinessSum(self, christmasJoy: List[int], gifts: int) -> int:
        # Santa gives gifts to the happiest children first
        christmasJoy.sort(reverse=True)

        totalJoy = 0
        for turn in range(gifts):
            currentJoy = christmasJoy[turn] - turn
            if currentJoy <= 0:
                break
            totalJoy += currentJoy

        return totalJoy
