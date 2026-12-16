# Problem: Taking Maximum Energy From the Mystic Dungeon
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/taking-maximum-energy-from-the-mystic-dungeon/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach1:
    def maximumEnergy(self, energy: List[int], k: int) -> int:
        n = len(energy)
        ans = -inf

        for i in range(n - k, n):
            total = 0
            j = i
            while j >= 0:
                total += energy[j]
                ans = max(ans, total)
                j -= k

        return ans
