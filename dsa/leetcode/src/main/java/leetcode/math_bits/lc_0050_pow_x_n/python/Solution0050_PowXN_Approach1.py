# Problem: Pow(x, n)
# Approach: [Python] Fast Pow O(1) in space + Follow up: Find nth root of a number
# Source: https://leetcode.com/problems/powx-n/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0050_PowXN_Approach1:
    def myPow(self, x: float, n: int) -> float:
        if n == 0: return 1
        if n < 0: return self.myPow(1/x, -n)
        half = self.myPow(x, n // 2)
        if n & 1:  # if n is an odd number
            return half * half * x
        return half * half
