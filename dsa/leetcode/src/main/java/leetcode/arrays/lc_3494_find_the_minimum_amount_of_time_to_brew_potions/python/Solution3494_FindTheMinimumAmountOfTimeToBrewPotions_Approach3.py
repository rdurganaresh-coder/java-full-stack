# Problem: Find the Minimum Amount of Time to Brew Potions
# Approach: Very Easy Intuitive Approach✅✅ || C++ || Java || Python
# Source: https://leetcode.com/problems/find-the-minimum-amount-of-time-to-brew-potions/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach3:
    def minTime(self, skill: list[int], mana: list[int]) -> int:
        n = len(skill)
        time = [0] * n

        for x in mana:
            time[0] = time[0] + skill[0] * x
            for i in range(1, n):
                time[i] = max(time[i], time[i - 1]) + skill[i] * x
            for i in range(n - 2, -1, -1):
                time[i] = time[i + 1] - skill[i + 1] * x

        return time[-1]
