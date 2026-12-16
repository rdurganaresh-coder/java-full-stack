# Problem: Powerful Integers
# Approach: 100 % | Easy | Log(Bound) | HashMap and Enumeration 
# Source: https://leetcode.com/problems/powerful-integers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0970_PowerfulIntegers_Approach2:
    def powerfulIntegers(self, x: int, y: int, bound: int) -> List[int]:
        result = set()
        a = 1
        while a < bound:
            b = 1
            while a + b <= bound:
                result.add(a + b)
                if y == 1:
                    break
                b *= y
            if x == 1:
                break
            a *= x
        return list(result)
