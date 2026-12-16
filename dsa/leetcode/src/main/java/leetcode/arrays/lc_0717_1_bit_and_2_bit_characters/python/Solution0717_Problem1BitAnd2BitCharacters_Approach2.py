# Problem: 1-bit and 2-bit Characters
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/1-bit-and-2-bit-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0717_Problem1BitAnd2BitCharacters_Approach2(object):
    def isOneBitCharacter(self, bits):
        parity = bits.pop()
        while bits and bits.pop(): parity ^= 1
        return parity == 0
