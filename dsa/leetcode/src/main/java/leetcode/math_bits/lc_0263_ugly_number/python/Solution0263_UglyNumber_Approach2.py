# Problem: Ugly Number
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/ugly-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0263_UglyNumber_Approach2:
    def isUgly(self, n: int) -> bool:
        if n <= 0:
            return False
        
        for p in [2, 3, 5]:
            while n % p == 0:
                n = n // p
        return n == 1
