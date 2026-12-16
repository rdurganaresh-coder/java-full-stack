# Problem: Complement of Base 10 Integer
# Approach: Several 1 liners|beats 100%
# Source: https://leetcode.com/problems/complement-of-base-10-integer/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1009_ComplementOfBase10Integer_Approach2:
    def bitwiseComplement(self, n: int) -> int:
        return 1 if n==0 else n^((1<<n.bit_length())-1)
