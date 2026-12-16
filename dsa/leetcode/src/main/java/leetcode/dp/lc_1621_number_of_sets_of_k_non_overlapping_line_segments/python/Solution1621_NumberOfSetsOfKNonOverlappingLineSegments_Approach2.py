# Problem: Number of Sets of K Non-Overlapping Line Segments
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/number-of-sets-of-k-non-overlapping-line-segments/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach2:
    def numberOfSets(self, n: int, k: int) -> int:
        return math.comb(n + k - 1, k * 2) % (10**9 + 7)
