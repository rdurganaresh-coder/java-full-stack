# Problem: Power of Three
# Approach: Power of Three - Simple Tricks
# Source: https://leetcode.com/problems/power-of-three/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0326_PowerOfThree_Approach2:
    def isPowerOfThree(self, n: int) -> bool:
        if n <= 0:
            return False
        count1 = 0
        while n > 0:
            digit = n % 3
            if digit == 1:
                count1 += 1
                if count1 > 1:
                    return False
            if digit == 2:
                return False
            n //= 3
        return count1 == 1
