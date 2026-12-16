# Problem: Count Collisions of Monkeys on a Polygon
# Approach: Simple Solution
# Source: https://leetcode.com/problems/count-collisions-of-monkeys-on-a-polygon/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2550_CountCollisionsOfMonkeysOnAPolygon_Approach1:
    def monkeyMove(self, n: int) -> int:
        # every monkey can move in 2 directions so 2^n
        # if all monkey move in same direction no collision hence (-2)
        # for clockwise and anticlockwise
        return (pow(2, n, 10**9 + 7) - 2) % (10**9 + 7)
