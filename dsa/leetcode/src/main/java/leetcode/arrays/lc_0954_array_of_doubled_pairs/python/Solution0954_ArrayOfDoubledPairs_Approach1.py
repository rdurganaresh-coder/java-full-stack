# Problem: Array of Doubled Pairs
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/array-of-doubled-pairs/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0954_ArrayOfDoubledPairs_Approach1(object):
    def canReorderDoubled(self, A):
        count = collections.Counter(A)
        for x in sorted(A, key = abs):
            if count[x] == 0: continue
            if count[2*x] == 0: return False
            count[x] -= 1
            count[2*x] -= 1

        return True
