# Problem: Successful Pairs of Spells and Potions
# Approach: (Counting)sort then Binary search vs linear||3ms Beats 99.20%
# Source: https://leetcode.com/problems/successful-pairs-of-spells-and-potions/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2300_SuccessfulPairsOfSpellsAndPotions_Approach1:
    def successfulPairs(self, spells: List[int], potions: List[int], success: int) -> List[int]:
        freq=Counter(potions)
        pMax=max(freq)
        F=[0]*(1+pMax)
        for p, f in freq.items():
            F[p]=f
        freq=list(accumulate(F))
        n, m=len(spells), len(potions)
        res=[0]*n
        for i, x in enumerate(spells):
            k=(success+x-1)//x
            if k<=pMax:
                res[i]=m-freq[k-1]
        return res
