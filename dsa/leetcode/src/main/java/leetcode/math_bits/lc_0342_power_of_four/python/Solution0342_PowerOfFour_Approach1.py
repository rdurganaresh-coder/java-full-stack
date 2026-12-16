# Problem: Power of Four
# Approach: 【Video】Give me 3 minutes - without bitwise operations - Python, JavaScript, Java, C++
# Source: https://leetcode.com/problems/power-of-four/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0342_PowerOfFour_Approach1:
    def isPowerOfFour(self, n: int) -> bool:
        return n > 0 and (n & (n - 1)) == 0 and (n & 0x55555555) != 0
