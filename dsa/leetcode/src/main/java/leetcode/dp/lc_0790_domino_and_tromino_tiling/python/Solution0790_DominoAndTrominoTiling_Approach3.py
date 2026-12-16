# Problem: Domino and Tromino Tiling
# Approach: easy dp with Math manuscript vs Matrix power|beats 100%
# Source: https://leetcode.com/problems/domino-and-tromino-tiling/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0790_DominoAndTrominoTiling_Approach3:
    def numTilings(self, n: int) -> int:
        a=(1,1,2)
        @cache
        def f(n):
            if n<3: return a[n]
            return (2*f(n-1)+f(n-3))%(10**9+7)
        return f(n)
