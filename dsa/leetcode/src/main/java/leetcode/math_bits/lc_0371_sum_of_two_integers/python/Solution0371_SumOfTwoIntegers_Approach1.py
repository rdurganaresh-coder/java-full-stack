# Problem: Sum of Two Integers
# Approach: [Python3] Math solution with explanation
# Source: https://leetcode.com/problems/sum-of-two-integers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0371_SumOfTwoIntegers_Approach1:
    def getSum(self, a: int, b: int) -> int:
        if a == 0 and b != 0:
            return b
        elif b == 0 and a != 0:
            return a

        return int(log(exp(a) * exp(b)))
