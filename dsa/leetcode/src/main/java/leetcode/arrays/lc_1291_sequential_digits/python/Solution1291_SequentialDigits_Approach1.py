# Problem: Sequential Digits
# Approach:  Sequential Digits Generator | Simple BFS | Global Precomputation |  Beats 100%
# Source: https://leetcode.com/problems/sequential-digits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1291_SequentialDigits_Approach1:
    q = [*range(1, 10)]

    for x in q:
        d = x % 10
        if d < 9:
            q.append(x * 10 + d + 1)

    def sequentialDigits(self, l: int, h: int) -> list[int]:
        return [x for x in self.q if l <= x <= h]
