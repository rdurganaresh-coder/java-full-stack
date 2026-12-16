# Problem: Array of Doubled Pairs
# Approach: python3
# Source: https://leetcode.com/problems/array-of-doubled-pairs/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0954_ArrayOfDoubledPairs_Approach2:
    def canReorderDoubled(self, arr: List[int]) -> bool:
        freq = {}
        for i in arr:
            freq[i] = freq.get(i, 0) + 1

        arr.sort(key=lambda x: abs(x))
        for val in arr:
            if freq[val] == 0:
                continue
            target = val * 2
            if target in freq and freq[target] > 0:
                freq[val] -= 1
                freq[target] -= 1
            else:
                return False
        return True
