# Problem: Power of Two
# Approach: One simple trick || Beats 100%
# Source: https://leetcode.com/problems/power-of-two/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0231_PowerOfTwo_Approach1:
    def isPowerOfTwo(self, n: int) -> bool:
        return n > 0 and (math.log2(n) % 1 == 0)
