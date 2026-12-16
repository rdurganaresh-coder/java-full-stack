# Problem: Minimum Operations to Make the Integer Zero
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-operations-to-make-the-integer-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach1:
    def makeTheIntegerZero(self, num1: int, num2: int) -> int:
        k = 1
        while True:
            x = num1 - num2 * k
            if x < k:
                return -1
            if k >= x.bit_count():
                return k
            k += 1
