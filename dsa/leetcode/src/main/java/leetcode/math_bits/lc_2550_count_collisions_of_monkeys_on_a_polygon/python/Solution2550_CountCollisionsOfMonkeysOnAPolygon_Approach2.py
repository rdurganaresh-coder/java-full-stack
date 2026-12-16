# Problem: Count Collisions of Monkeys on a Polygon
# Approach: A Clever Mathematical Insight - Very Simple - Beats 100%
# Source: https://leetcode.com/problems/count-collisions-of-monkeys-on-a-polygon/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2550_CountCollisionsOfMonkeysOnAPolygon_Approach2:
    def monkeyMove(self, n: int) -> int:
        res = pow(2, n, 10**9 + 7) - 2
        return res if res >= 0 else res + 10**9 + 7
