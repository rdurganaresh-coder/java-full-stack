# Problem: Find the Minimum Amount of Time to Brew Potions
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/find-the-minimum-amount-of-time-to-brew-potions/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach1:
    def minTime(self, skill: List[int], mana: List[int]) -> int:
        n, m = len(skill), len(mana)
        times = [0] * n
        for j in range(m):
            cur_time = 0
            for i in range(n):
                cur_time = max(cur_time, times[i]) + skill[i] * mana[j]
            times[n - 1] = cur_time
            for i in range(n - 2, -1, -1):
                times[i] = times[i + 1] - skill[i + 1] * mana[j]
        return times[n - 1]
