# Problem: Taking Maximum Energy From the Mystic Dungeon
# Approach: Two Pass
# Source: https://leetcode.com/problems/taking-maximum-energy-from-the-mystic-dungeon/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3147_TakingMaximumEnergyFromTheMysticDungeon_Approach3:
    def maximumEnergy(self, energy: List[int], k: int) -> int:
        n = len(energy)
        ans = float('-inf')
        # Merge energy of every kth magician with its predecessor,
        # starting from the end of the line and moving backwards.
        for j in range(n - k - 1, -1, -1):
            energy[j] += energy[j + k]
        # Find the maximum energy accumulated after merging energies
        # and traversing through the line of magicians.
        for i in range(n):
            ans = max(ans, energy[i])
        return ans
