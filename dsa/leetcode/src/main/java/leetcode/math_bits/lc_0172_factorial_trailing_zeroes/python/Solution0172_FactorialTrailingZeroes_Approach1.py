# Problem: Factorial Trailing Zeroes
# Approach: ⌛3-LINES🍨| ✅SUPER SIMPLE SOLUTION🗝️| BEATS 💯 (C++/Java/Python/Javascript)
# Source: https://leetcode.com/problems/factorial-trailing-zeroes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0172_FactorialTrailingZeroes_Approach1:
    def trailingZeroes(self, n: int) -> int:
        res = 0
        while n > 0:
            n //= 5
            res += n
        return res
