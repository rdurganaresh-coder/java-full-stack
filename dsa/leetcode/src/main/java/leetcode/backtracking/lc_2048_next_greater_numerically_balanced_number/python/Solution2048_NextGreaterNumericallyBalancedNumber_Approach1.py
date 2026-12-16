# Problem: Next Greater Numerically Balanced Number
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/next-greater-numerically-balanced-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2048_NextGreaterNumericallyBalancedNumber_Approach1:
    def nextBeautifulNumber(self, n: int) -> int:
        for i in range(n + 1, 1224445):
            count = Counter(str(i))
            if all(count[d] == int(d) for d in count):
                return i
