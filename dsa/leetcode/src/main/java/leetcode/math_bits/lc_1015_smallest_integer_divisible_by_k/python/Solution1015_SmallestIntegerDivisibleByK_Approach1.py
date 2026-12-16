# Problem: Smallest Integer Divisible by K
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/smallest-integer-divisible-by-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1015_SmallestIntegerDivisibleByK_Approach1:
    def smallestRepunitDivByK(self, K: int) -> int:
        remainder = 0
        for length_N in range(1,K+1):
            remainder = (remainder*10+1) % K
            if remainder == 0:
                return length_N
        return -1
