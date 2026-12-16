# Problem: Complement of Base 10 Integer
# Approach: Easy Approach | Beats 100% ✨| With Dry Run |
# Source: https://leetcode.com/problems/complement-of-base-10-integer/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# Added using AI
class Solution1009_ComplementOfBase10Integer_Approach1:
    def bitwiseComplement(self, n: int) -> int:
        if n == 0:
            return 1
        bit_length = n.bit_length()
        mask = (1 << bit_length) - 1
        return n ^ mask
