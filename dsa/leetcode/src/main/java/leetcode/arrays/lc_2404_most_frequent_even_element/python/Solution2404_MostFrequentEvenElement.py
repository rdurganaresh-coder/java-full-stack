# Problem: Most Frequent Even Element
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/most-frequent-even-element/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter

class Solution2404_MostFrequentEvenElement:
    def mostFrequentEven(self, nums: list[int]) -> int:
        freq = Counter(x for x in nums if x % 2 == 0)
        if not freq:
            return -1
        m = max(freq.values())
        res = min(x for x, v in freq.items() if v == m)
        return res
