# Problem: Smallest Integer Divisible by K
# Approach: ☠️Super Duper Easy Solution☠️ Just Remainder Trick 🔥🔥
# Source: https://leetcode.com/problems/smallest-integer-divisible-by-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1015_SmallestIntegerDivisibleByK_Approach2:
    def smallestRepunitDivByK(self, k: int) -> int:
        if k == 1:
            return 1

        # Numbers made of only 1s can never be divisible by 2 or 5
        if k % 2 == 0 or k % 5 == 0:
            return -1

        rem = 0
        for i in range(1, k + 1):
            rem = (rem * 10 + 1) % k
            if rem == 0:
                return i

        return -1
