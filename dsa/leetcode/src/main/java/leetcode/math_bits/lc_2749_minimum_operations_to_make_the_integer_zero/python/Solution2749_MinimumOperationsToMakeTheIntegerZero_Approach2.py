# Problem: Minimum Operations to Make the Integer Zero
# Approach: Minimum Operations to Make the Integer Zero || Beats 100%
# Source: https://leetcode.com/problems/minimum-operations-to-make-the-integer-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach2:
    def makeTheIntegerZero(self, num1: int, num2: int) -> int:
        for k in range(1, 61):
            x = num1 - num2 * k
            if x < k:
                return -1
            if k >= x.bit_count():
                return k
        return -1
