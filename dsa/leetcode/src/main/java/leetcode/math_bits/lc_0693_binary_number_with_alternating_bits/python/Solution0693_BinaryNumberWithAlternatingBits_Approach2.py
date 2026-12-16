# Problem: Binary Number with Alternating Bits
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/binary-number-with-alternating-bits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0693_BinaryNumberWithAlternatingBits_Approach2(object):
    def hasAlternatingBits(self, n):
        n, cur = divmod(n, 2)
        while n:
            if cur == n % 2: return False
            n, cur = divmod(n, 2)
        return True
