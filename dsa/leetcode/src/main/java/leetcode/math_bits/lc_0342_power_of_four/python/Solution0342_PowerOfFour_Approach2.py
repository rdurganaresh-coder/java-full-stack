# Problem: Power of Four
# Approach: 9 ways of Bit manipulation->1-liner||beats 100%
# Source: https://leetcode.com/problems/power-of-four/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0342_PowerOfFour_Approach2:
    def isPowerOfFour(self, n: int) -> bool:
        return n>0 and n==(n&-n) and (n-1)%3==0
