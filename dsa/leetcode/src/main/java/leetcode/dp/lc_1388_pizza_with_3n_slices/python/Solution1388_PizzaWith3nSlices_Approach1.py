# Problem: Pizza With 3n Slices
# Approach: python3
# Source: https://leetcode.com/problems/pizza-with-3n-slices/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1388_PizzaWith3nSlices_Approach1:
    def maxSizeSlices(self, slices: list[int]) -> int:
        pick = len(slices) // 3

        @cache
        def dp(i, picked, pickedFirst):
            if picked == pick:
                return 0
            if i >= len(slices):
                return 0
            if i == len(slices) - 1 and pickedFirst:
                return 0
            ifSkip = dp(i + 1, picked, pickedFirst)
            ifTake = slices[i] + dp(i + 2, picked + 1, pickedFirst or i == 0)
            return max(ifSkip, ifTake)

        return dp(0, 0, False)
