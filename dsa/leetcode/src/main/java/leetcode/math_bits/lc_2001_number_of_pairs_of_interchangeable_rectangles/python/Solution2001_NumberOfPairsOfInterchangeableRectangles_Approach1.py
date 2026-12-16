# Problem: Number of Pairs of Interchangeable Rectangles
# Approach: Python | C++ Combinatorics
# Source: https://leetcode.com/problems/number-of-pairs-of-interchangeable-rectangles/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach1:
    def interchangeableRectangles(self, rectangles: List[List[int]]) -> int:
        hashmap: dict[float, int] = defaultdict(int)
        for w, h in rectangles:
            hashmap[w / h] += 1
        output: int = 0
        for ratio, freq in hashmap.items():
            output += freq * (freq - 1) // 2
        return output
