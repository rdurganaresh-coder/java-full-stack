# Problem: Stone Removal Game
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/stone-removal-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3360_StoneRemovalGame_Approach1:
    def canAliceWin(self, n: int) -> bool:
        take, k = 10, 0
        while n >= take:
            n -= take
            take -= 1
            k += 1
        return k % 2 == 1
