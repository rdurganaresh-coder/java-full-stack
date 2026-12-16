# Problem: 1-bit and 2-bit Characters
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/1-bit-and-2-bit-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0717_Problem1BitAnd2BitCharacters_Approach1(object):
    def isOneBitCharacter(self, bits):
        i = 0
        while i < len(bits) - 1:
            i += bits[i] + 1
        return i == len(bits) - 1
