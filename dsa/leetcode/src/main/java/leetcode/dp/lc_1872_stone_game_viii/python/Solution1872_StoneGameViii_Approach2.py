# Problem: Stone Game VIII
# Approach: Full Explanation | Top Down → Bottom-UP | Dynamic Programming || Beats 100%
# Source: https://leetcode.com/problems/stone-game-viii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1872_StoneGameViii_Approach2:

    def stoneGameVIII(self, A: List[int]) -> int:

        n = len(A)

        s = list(accumulate(A))


        @cache

        def maxDiff(i):

            if i == n - 1: return s[n - 1]

            return max(maxDiff(i + 1), s[i] - maxDiff(i + 1))


        return maxDiff(1)
