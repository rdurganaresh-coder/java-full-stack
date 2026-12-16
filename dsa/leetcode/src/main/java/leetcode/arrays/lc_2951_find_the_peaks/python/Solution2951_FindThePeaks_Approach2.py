# Problem: Find the Peaks
# Approach: Aaju Baju Dekh Raju | Simple O(n) Neighbor Check [15 Languages]
# Source: https://leetcode.com/problems/find-the-peaks/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2951_FindThePeaks_Approach2:
    def findPeaks(self, mountain: List[int]) -> List[int]:
        res = []
        for i in range(1, len(mountain) - 1):
            if mountain[i] > mountain[i + 1] and mountain[i] > mountain[i - 1]:
                res.append(i)
        return res
