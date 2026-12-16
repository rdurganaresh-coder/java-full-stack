# Problem: Maximize Y‑Sum by Picking a Triplet of Distinct X‑Values
# Approach: Python3 ||  nlargest ||  T/S: 75% / 85%
# Source: https://leetcode.com/problems/maximize-ysum-by-picking-a-triplet-of-distinct-xvalues/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3572_MaximizeYSumByPickingATripletOfDistinctXValues_Approach1:
    def maxSumDistinctTriplet(self, x: List[int], y: List[int]) -> int:

        d = defaultdict(int)

        for numX, numY in zip(x, y):
            d[numX] = max(d[numX], numY)

        if len(d.values()) < 3: return -1

        return sum(nlargest(3, d.values()))
