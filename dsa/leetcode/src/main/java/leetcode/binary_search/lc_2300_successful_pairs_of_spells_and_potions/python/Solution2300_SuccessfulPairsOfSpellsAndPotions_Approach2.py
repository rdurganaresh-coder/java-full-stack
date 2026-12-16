# Problem: Successful Pairs of Spells and Potions
# Approach: Easy Explanation || Binary Search+Sorting || JAVA,C++,PYTHON
# Source: https://leetcode.com/problems/successful-pairs-of-spells-and-potions/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach2:
    def successfulPairs(self, spells: List[int], potions: List[int], success: int) -> List[int]:
        potions.sort()
        n = len(spells)
        ans = []

        for spell in spells:
            idx = self.bs(potions, spell, success)
            ans.append(len(potions) - idx if idx != -1 else 0)
        return ans

    def bs(self, potions, strength, success):
        low, high = 0, len(potions) - 1
        idx = -1
        while low <= high:
            mid = (low + high) // 2
            if potions[mid] * strength >= success:
                idx = mid
                high = mid - 1
            else:
                low = mid + 1
        return idx
