# Problem: Prime Number of Set Bits in Binary Representation
# Approach: Bits count vs Pascal triangle->1 liner mask|beats 100%
# Source: https://leetcode.com/problems/prime-number-of-set-bits-in-binary-representation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach1:
    def countPrimeSetBits(self, left: int, right: int) -> int:
        return sum((1<<x.bit_count())&((1<<2)|(1<<3)|(1<<5)|(1<<7)|(1<<11)|(1<<13)|(1<<17)|(1<<19))>0 for x in range(left, right+1) )
