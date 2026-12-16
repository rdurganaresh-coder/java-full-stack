# Problem: Closest Divisors
# Approach: python3
# Source: https://leetcode.com/problems/closest-divisors/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1362_ClosestDivisors_Approach1:
    def closestDivisors(self, num):
        def check(x):
            for i in range(1, int(x**0.5)+1):
                if x % i == 0:
                    j = x // i
                    if abs(i - j) < self.minDiff:
                        self.minDiff = abs(i - j)
                        self.ans = [i, j]

        self.minDiff = float('inf')
        self.ans = [0,0]
        check(num+1)
        check(num+2)
        return self.ans
