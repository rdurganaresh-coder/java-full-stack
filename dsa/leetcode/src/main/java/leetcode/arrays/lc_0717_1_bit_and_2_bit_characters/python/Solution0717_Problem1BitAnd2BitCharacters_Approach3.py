# Problem: 1-bit and 2-bit Characters
# Approach: understanding then solved-> 1-liner|beats 100%
# Source: https://leetcode.com/problems/1-bit-and-2-bit-characters/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0717_Problem1BitAnd2BitCharacters_Approach3:
    def isOneBitCharacter(self, bits: List[int]) -> bool:
        n, i=len(bits), 0
        while i<n-1:
            i+=1+(bits[i]==1)
        return i==n-1
