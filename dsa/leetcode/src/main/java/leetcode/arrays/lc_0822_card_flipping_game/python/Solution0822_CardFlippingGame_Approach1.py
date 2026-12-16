# Problem: Card Flipping Game
# Approach: O(N) time, O(N) space
# Source: https://leetcode.com/problems/card-flipping-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0822_CardFlippingGame_Approach1:
    def flipgame(self, fronts: List[int], backs: List[int]) -> int:
        ans = 2001
        cant = set()
        for i in range(len(fronts)):
            if fronts[i] == backs[i]:
                cant.add(fronts[i])

        for i in range(len(fronts)):
            if fronts[i] not in cant:
                ans = min(ans,fronts[i])
            if backs[i] not in cant:
                ans = min(ans,backs[i])
        return ans if ans!=2001 else 0









        up = set()
        down = set()
        for i in range(len(fronts)):
            up.add(fronts[i])
            down.add(backs[i])
        minn  = 2001
        for i in up.union(down):
            if i in up and i in down: continue
            minn = min(minn, i)
        return minn if minn!=2001 else 0
