# Problem: Furthest Point From Origin
# Approach: Python 3   ||   just count   ||   T/S: 99% / 85%
# Source: https://leetcode.com/problems/furthest-point-from-origin/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2833_FurthestPointFromOrigin_Approach3:
    def furthestDistanceFromOrigin(self, moves: str) -> int:

        answ, dash = 0, 0

        for ch in moves: 
            if   ch == 'L': answ+= 1
            elif ch == 'R': answ-= 1
            else          : dash+= 1

        return abs(answ) + dash
