# Problem: Stone Game VIII
# Approach: 100% - [Hard Problem with Easy Approach] 6 Languages | C++ | C | Python3 | Java | JS | TS 
# Source: https://leetcode.com/problems/stone-game-viii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1872_StoneGameViii_Approach3:
    def stoneGameVIII(self, stones: List[int]) -> int:
        n = len(stones)
        for i in range(1, n):
            stones[i] += stones[i - 1]
        best = stones[-1]
        for i in range(n - 2, 0, -1):
            best = max(best, stones[i] - best)
        return best
