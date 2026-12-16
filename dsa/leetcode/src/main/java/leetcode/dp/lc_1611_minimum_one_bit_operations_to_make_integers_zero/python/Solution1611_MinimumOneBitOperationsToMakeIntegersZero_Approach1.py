# Problem: Minimum One Bit Operations to Make Integers Zero
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-one-bit-operations-to-make-integers-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach1:
    def minimumOneBitOperations(self, n: int) -> int:
        if n == 0:
            return 0

        k = 0
        curr = 1
        while (curr * 2) <= n:
            curr *= 2
            k += 1

        return 2 ** (k + 1) - 1 - self.minimumOneBitOperations(n ^ curr)
