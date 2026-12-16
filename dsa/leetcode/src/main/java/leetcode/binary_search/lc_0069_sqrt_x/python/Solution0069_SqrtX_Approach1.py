# Problem: Sqrt(x)
# Approach: 【Video】binary search & bit manipulation solution
# Source: https://leetcode.com/problems/sqrtx/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0069_SqrtX_Approach1(object):
    def mySqrt(self, x):
        if x < 2:
            return x

        i = 2
        while i * i <= x:
            i += 1

        return i - 1
