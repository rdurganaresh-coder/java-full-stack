# Problem: Find Beautiful Indices in the Given Array I
# Approach: Easy | Two Pointers + Smart Skipping | O(n) | Beats 100%
# Source: https://leetcode.com/problems/find-beautiful-indices-in-the-given-array-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3006_FindBeautifulIndicesInTheGivenArrayI:
    def beautifulIndices(self, s: str, a: str, b: str, k: int) -> List[int]:
        i, j = s.find(a), s.find(b)
        res = []
        while i != -1 and j != -1:
            if abs(i - j) <= k:
                res.append(i)
                i = s.find(a, i + 1)
            elif i > j:
                j = s.find(b, i - k)
            else:
                i = s.find(a, j - k)
        return res
