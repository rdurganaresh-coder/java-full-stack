# Problem: Stone Game III
# Approach: Full Explanation | Top-Down → Bottom-Up DP | O(1) Space || Beats 100%
# Source: https://leetcode.com/problems/stone-game-iii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1406_StoneGameIii_Approach1:
    s = ["Bob", "Tie", "Alice"]
    def stoneGameIII(self, A: List[int]) -> str:
        n = len(A)

        @cache
        def maxDiff(i: int) -> int:
            if i == n: return 0
            a = b = c = -5e7

            if i < n:
                a = A[i] - maxDiff(i + 1)
            if i + 1 < n:
                b = A[i] + A[i + 1] - maxDiff(i + 2)
            if i + 2 < n:
                c = A[i] + A[i + 1] + A[i + 2] - maxDiff(i + 3)

            return max(a, b, c)

        d = maxDiff(0)
        return self.s[(d > 0) - (d < 0) + 1]
