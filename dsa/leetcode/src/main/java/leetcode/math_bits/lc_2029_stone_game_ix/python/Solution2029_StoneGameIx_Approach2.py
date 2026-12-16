# Problem: Stone Game IX
# Approach: Greedy | Mod 3 + Remainder | Freq. Array | 2-Cases Explained | Beats 100%
# Source: https://leetcode.com/problems/stone-game-ix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2029_StoneGameIx_Approach2:
    def stoneGameIX(self, stones: List[int]) -> bool:
        f = [0, 0, 0]

        for s in stones:
            f[s % 3] += 1

        if f[0] & 1:
            return abs(f[1] - f[2]) >= 3

        return min(f[1], f[2]) >= 1
