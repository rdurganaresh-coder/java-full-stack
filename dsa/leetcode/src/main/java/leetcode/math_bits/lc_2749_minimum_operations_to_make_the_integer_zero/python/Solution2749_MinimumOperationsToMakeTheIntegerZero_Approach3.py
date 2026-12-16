# Problem: Minimum Operations to Make the Integer Zero
# Approach: Count bits 35 times|| C, C++, Py3, Rust beats 100%
# Source: https://leetcode.com/problems/minimum-operations-to-make-the-integer-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2749_MinimumOperationsToMakeTheIntegerZero_Approach3:
    def makeTheIntegerZero(self, num1: int, num2: int) -> int:
        x, k=num1, 1
        while True:
            x-=num2
            if x<k: return -1
            if k>=x.bit_count():
                return k
            k+=1
        return -1
