# Problem: Stone Game IV
# Approach: Recursion → Tabulation | Global Precomputation | 0 ms | Beats 100%
# Source: https://leetcode.com/problems/stone-game-iv/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1510_StoneGameIv_Approach1:
    def winnerSquareGame(self, n: int) -> bool:
        @cache
        def dfs(i):
            if i == 0: return False

            for j in range(1, isqrt(i) + 1):
                if not dfs(i - j ** 2): return True

            return False

        return dfs(n)
