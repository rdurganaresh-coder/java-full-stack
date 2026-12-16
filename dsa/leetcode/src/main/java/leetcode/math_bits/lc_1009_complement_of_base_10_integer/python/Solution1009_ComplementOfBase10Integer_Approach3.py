# Problem: Complement of Base 10 Integer
# Approach: 🔥🍥 NARUTO BEATS 100% VIDEO SEE IT IN ACTION 🔥🍥
# Source: https://leetcode.com/problems/complement-of-base-10-integer/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1009_ComplementOfBase10Integer_Approach3:
    def bitwiseComplement(self, n: int) -> int:

        if n == 0:
            return 1

        mask = (1 << n.bit_length()) - 1
        return n ^ mask
