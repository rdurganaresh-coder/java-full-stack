# Problem: Sum of Square Numbers
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/sum-of-square-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0633_SumOfSquareNumbers_Approach1:
    def judgeSquareSum(self, c: int) -> bool:
        a = 0
        while a * a <= c:
            b = 0
            while b * b <= c:
                if a * a + b * b == c:
                    return True
                b += 1
            a += 1
        return False
