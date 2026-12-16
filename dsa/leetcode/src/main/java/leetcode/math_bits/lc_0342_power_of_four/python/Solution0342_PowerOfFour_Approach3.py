# Problem: Power of Four
# Approach: One Simple Trick || Power of 4 || with detailed proof 
# Source: https://leetcode.com/problems/power-of-four/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0342_PowerOfFour_Approach3:
    def isPowerOfFour(self, n: int) -> bool:
        return (n & (n - 1)) == 0 and n % 3 == 1
