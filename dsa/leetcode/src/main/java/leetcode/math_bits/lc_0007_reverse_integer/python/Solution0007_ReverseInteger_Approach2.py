# Problem: Reverse Integer
# Approach: 【Video】Using remainder
# Source: https://leetcode.com/problems/reverse-integer/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0007_ReverseInteger_Approach2:
    def reverse(self, x: int) -> int:
        res = 0
        if x < 0:
            res = int(str(x)[1:][::-1]) * -1
        else:
            res = int(str(x)[::-1])

        if res > 2 ** 31 - 1 or res < -2 ** 31:
            return 0

        return res
