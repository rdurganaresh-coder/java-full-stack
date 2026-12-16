# Problem: Sum of Square Numbers
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/sum-of-square-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0633_SumOfSquareNumbers_Approach3:
    def judgeSquareSum(self, c):
        a = 0
        while a * a <= c:
            b = (c - a * a) ** 0.5
            if b == int(b):
                return True
            a += 1
        return False
