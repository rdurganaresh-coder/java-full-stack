# Problem: Number of Bit Changes to Make Two Integers Equal
# Approach: Easy-Peasy O(1) ✅bit-manipulation✅
# Source: https://leetcode.com/problems/number-of-bit-changes-to-make-two-integers-equal/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3226_NumberOfBitChangesToMakeTwoIntegersEqual:
    def minChanges(self, n: int, k: int) -> int:
        for i in range(21):
            if k & (1 << i):
                if not (n & (1 << i)):
                    return -1
        return bin(n ^ k).count('1')
