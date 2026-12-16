# Problem: Number of Pairs of Interchangeable Rectangles
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/number-of-pairs-of-interchangeable-rectangles/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter
from math import gcd

class Solution2001_NumberOfPairsOfInterchangeableRectangles_Approach2:
    def interchangeableRectangles(self, rectangles: list[list[int]]) -> int:
        freq = Counter()
        for w, h in rectangles:
            g = gcd(w, h)
            freq[(w // g, h // g)] += 1
        return sum(c * (c - 1) // 2 for c in freq.values())
