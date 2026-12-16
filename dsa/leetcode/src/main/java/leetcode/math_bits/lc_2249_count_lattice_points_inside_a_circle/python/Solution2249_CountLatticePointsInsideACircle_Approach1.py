# Problem: Count Lattice Points Inside a Circle
# Approach: ✅ Don't Test Points, Paint Columns | One Bitset per Column | O(nR) | Beats 100%
# Source: https://leetcode.com/problems/count-lattice-points-inside-a-circle/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2249_CountLatticePointsInsideACircle_Approach1:
    def countLatticePoints(self, circles: list[list[int]]) -> int:
        columns = defaultdict(int)  # columns[x]: bit y is set if (x, y) is inside some circle
        for cx, cy, r in set(map(tuple, circles)):
            for dx in range(-r, r + 1):
                h = isqrt(r * r - dx * dx)  # this column reaches from cy - h to cy + h
                columns[cx + dx] |= (2 << 2 * h) - 1 << cy - h
        return sum(map(int.bit_count, columns.values()))
