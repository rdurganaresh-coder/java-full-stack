# Problem: Detect Squares
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/detect-squares/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import defaultdict, Counter

class DetectSquares:

    def __init__(self):
        self.rows = defaultdict(Counter)

    def add(self, point: List[int]) -> None:
        x, y = point
        self.rows[y][x] += 1

    def count(self, point: List[int]) -> int:
        qx, qy = point
        cnt = 0
        row = self.rows[qy]
        for x2, c in row.items():
            if x2 == qx:
                continue
            d = x2 - qx
            cnt += c * self.rows[qy + d][qx] * self.rows[qy + d][x2]
            cnt += c * self.rows[qy - d][qx] * self.rows[qy - d][x2]
        return cnt
