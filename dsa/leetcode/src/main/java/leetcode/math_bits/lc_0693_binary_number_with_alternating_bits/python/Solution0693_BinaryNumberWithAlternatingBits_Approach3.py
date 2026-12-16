# Problem: Binary Number with Alternating Bits
# Approach: Bit Manipulation (XOR Trick)
# Source: https://leetcode.com/problems/binary-number-with-alternating-bits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0693_BinaryNumberWithAlternatingBits_Approach3:
    def hasAlternatingBits(self, n: int) -> bool:
        x = n ^ (n >> 1)
        return (x & (x + 1)) == 0
