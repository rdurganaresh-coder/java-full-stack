# Problem: Reordered Power of 2
# Approach: Clever trick || Digit Signature Matching || Prime Factorization Hashing
# Source: https://leetcode.com/problems/reordered-power-of-2/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0869_ReorderedPowerOf2_Approach1:
    def reorderedPowerOf2(self, n: int) -> bool:
        def count_digits(x):
            return ''.join(sorted(str(x)))

        target = count_digits(n)

        for i in range(31):
            if count_digits(1 << i) == target:
                return True
        return False
