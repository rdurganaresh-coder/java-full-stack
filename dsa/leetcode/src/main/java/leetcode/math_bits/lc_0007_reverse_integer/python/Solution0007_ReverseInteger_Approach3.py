# Problem: Reverse Integer
# Approach: [Beats 100%🔥] | Recursive Method in Easy Form 🚀 | C++, Java, Python3, JavaScript
# Source: https://leetcode.com/problems/reverse-integer/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0007_ReverseInteger_Approach3:
    def reverse(self, x: int) -> int:
        def helper(x, rev):
            if x == 0:
                return rev
            if rev > 2**31 // 10 or rev < -2**31 // 10:
                return 0
            rem = x % 10 if x > 0 else x % -10
            x = x // 10
            rev = rev * 10 + rem
            return helper(x, rev)

        return helper(x, 0)
