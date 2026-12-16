# Problem: Minimum One Bit Operations to Make Integers Zero
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/minimum-one-bit-operations-to-make-integers-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach2:
    def minimumOneBitOperations(self, n: int) -> int:
        ans = 0
        k = 0
        mask = 1

        while mask <= n:
            if n & mask:
                ans = (1 << (k + 1)) - 1 - ans

            mask <<= 1
            k += 1

        return ans
