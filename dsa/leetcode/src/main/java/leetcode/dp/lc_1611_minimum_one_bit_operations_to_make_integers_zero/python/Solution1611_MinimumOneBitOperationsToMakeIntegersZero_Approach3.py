# Problem: Minimum One Bit Operations to Make Integers Zero
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/minimum-one-bit-operations-to-make-integers-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach3:
    def minimumOneBitOperations(self, n: int) -> int:
        ans = n
        ans ^= ans >> 16
        ans ^= ans >> 8
        ans ^= ans >> 4
        ans ^= ans >> 2
        ans ^= ans >> 1
        return ans
