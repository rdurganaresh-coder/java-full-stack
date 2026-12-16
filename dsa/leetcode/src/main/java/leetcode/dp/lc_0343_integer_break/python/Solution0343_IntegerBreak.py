# Problem: Integer Break
# Approach: 【Video】Give me 10 minutes - How we think about a solution - No difficult mathematics
# Source: https://leetcode.com/problems/integer-break/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0343_IntegerBreak:
    def integerBreak(self, n: int) -> int:
        if n == 2:
            return 1
        if n == 3:
            return 2

        # Try to divide n into as many threes as possible
        threes = n // 3
        remainder = n % 3

        if remainder == 1:
            threes -= 1 # remove 3 * 1
            remainder = 4 # create 2 * 2
        elif remainder == 0:
            remainder = 1 # when remainder is 0, set 1 which doesn't affect your answer.

        return (3 ** threes) * remainder
