# Problem: Stone Game VII
# Approach: Simple solution  C++|Python
# Source: https://leetcode.com/problems/stone-game-vii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1690_StoneGameVii_Approach2:
    def stoneGameVII(self, stones: List[int]) -> int:
        n = len(stones)
        prefix = [0] * (n + 1)
        for i in range(n):
            prefix[i + 1] = prefix[i] + stones[i]

        @lru_cache(maxsize=None)
        def solver(i: int, j: int) -> int:
            if i == j:
                return 0

            total = prefix[j + 1] - prefix[i]
            take_left = total - stones[i] - solver(i + 1, j)
            take_right = total - stones[j] - solver(i, j - 1)

            return max(take_left, take_right)

        return solver(0, n - 1)
