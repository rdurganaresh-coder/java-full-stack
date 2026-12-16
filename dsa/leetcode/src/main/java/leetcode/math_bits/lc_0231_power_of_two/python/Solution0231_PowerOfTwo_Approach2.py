# Problem: Power of Two
# Approach: 9 ways of 1-liner||0ms
# Source: https://leetcode.com/problems/power-of-two/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0231_PowerOfTwo_Approach2:
    def isPowerOfTwo(self, n: int) -> bool:
        return n>0 and (1<<30)%n==0
