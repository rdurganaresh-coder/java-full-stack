# Problem: Escape The Ghosts
# Approach: Python simple code
# Source: https://leetcode.com/problems/escape-the-ghosts/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0789_EscapeTheGhosts_Approach2:
    def escapeGhosts(self, ghosts: List[List[int]], target: List[int]) -> bool:
        dist = abs(target[0]) + abs(target[1])
        for y, x in ghosts:
            if dist >= abs(target[0] - y) + abs(target[1] - x):
                return False

        return True
