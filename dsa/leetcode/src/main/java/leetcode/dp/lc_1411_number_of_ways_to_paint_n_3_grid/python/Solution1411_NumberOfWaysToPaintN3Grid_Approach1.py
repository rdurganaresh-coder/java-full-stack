# Problem: Number of Ways to Paint N × 3 Grid
# Approach: Just check it out 👀 — you won’t be disappointed 🔥 | Beats 100% 
# Source: https://leetcode.com/problems/number-of-ways-to-paint-n-3-grid/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1411_NumberOfWaysToPaintN3Grid_Approach1:
    def numOfWays(self, n: int) -> int:
        MOD = 1000000007
        x, y = 6, 6

        for i in range(2, n + 1):
            new_x = (3 * x + 2 * y) % MOD
            new_y = (2 * x + 2 * y) % MOD
            x, y = new_x, new_y

        return (x + y) % MOD
