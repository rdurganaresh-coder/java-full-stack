# Problem: Find the Minimum Amount of Time to Brew Potions
# Approach: Minimum Amount of Time Brew Potions | Most Efficient | Java | C++ | C | C# | Python3 | Go | JS | TS
# Source: https://leetcode.com/problems/find-the-minimum-amount-of-time-to-brew-potions/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3494_FindTheMinimumAmountOfTimeToBrewPotions_Approach2:
    def minTime(self, skill: List[int], mana: List[int]) -> int:
        n, m = len(skill), len(mana)
        done = [0] * (n + 1)

        for j in range(m):
            for i in range(n):
                done[i + 1] = max(done[i + 1], done[i]) + mana[j] * skill[i]
            for i in range(n - 1, 0, -1):
                done[i] = done[i + 1] - mana[j] * skill[i]

        return done[n]
