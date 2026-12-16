# Problem: Binary Number with Alternating Bits
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/binary-number-with-alternating-bits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0693_BinaryNumberWithAlternatingBits_Approach1(object):
    def hasAlternatingBits(self, n):
        bits = bin(n)
        return all(bits[i] != bits[i+1]
                   for i in range(len(bits) - 1))
