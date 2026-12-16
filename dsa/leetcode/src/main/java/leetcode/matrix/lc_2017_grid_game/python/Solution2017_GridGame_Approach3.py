# Problem: Grid Game
# Approach: ✅🔥Beats 100%✅⚜️ || ⚜️CPP, Python, Java and JavaScript✅ ||🤖 Robot Path Optimization 🚶‍♀️
# Source: https://leetcode.com/problems/grid-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2017_GridGame_Approach3:
    def gridGame(self, grid):
        top = sum(grid[0])
        bottom = 0
        res = float('inf')

        for i in range(len(grid[0])):
            top -= grid[0][i]
            res = min(res, max(top, bottom))
            bottom += grid[1][i]

        return res
