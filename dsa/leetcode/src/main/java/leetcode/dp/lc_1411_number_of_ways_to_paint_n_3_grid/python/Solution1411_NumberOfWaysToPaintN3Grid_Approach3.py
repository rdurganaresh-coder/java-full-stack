# Problem: Number of Ways to Paint N × 3 Grid
# Approach: Python 3 || linear transformation on R2  || T/S: 99% / 84%
# Source: https://leetcode.com/problems/number-of-ways-to-paint-n-3-grid/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1411_NumberOfWaysToPaintN3Grid_Approach3:
    def numOfWays(self, n: int, x = 0, y = 3, mod = 1_000_000_007) -> int:

        for _ in range(n):
            x, y = (3*x + 2*y) %mod, (2*x + 2*y)  %mod

        return (x+y) %mod
