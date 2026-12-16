# Problem: Stone Removal Game
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/stone-removal-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from math import sqrt


class Solution3360_StoneRemovalGame_Approach2:
    def canAliceWin(self, n: int) -> bool:
        k = int((21 - sqrt(441 - 8 * n)) / 2)
        return k % 2 == 1
