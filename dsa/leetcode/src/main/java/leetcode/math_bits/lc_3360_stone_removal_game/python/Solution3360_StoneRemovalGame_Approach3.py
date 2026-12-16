# Problem: Stone Removal Game
# Approach: Bitmasking | Simulation | Mathematics | Bit Optimization | Beats 100%
# Source: https://leetcode.com/problems/stone-removal-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3360_StoneRemovalGame_Approach3:

    def canAliceWin(self, n: int) -> bool:

        return (0x61F03F807FC00 >> n & 1) == 1
