# Problem: Escape The Ghosts
# Approach: 1 key insight needed turns this into an easy problem
# Source: https://leetcode.com/problems/escape-the-ghosts/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0789_EscapeTheGhosts_Approach3:
    def escapeGhosts(self, ghosts: List[List[int]], target: List[int]) -> bool:
        def manhattan_distance(x, y):
            return abs(target[0] - x) + abs(target[1] - y)

        # can the ghosts reach the exit before (or at the same time) as us?
        my_distance = manhattan_distance(0, 0)
        for ghost_x, ghost_y in ghosts:
            if my_distance >= manhattan_distance(ghost_x, ghost_y):
                return False
        return True
