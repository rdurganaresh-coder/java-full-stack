# Problem: Find the Peaks
# Approach: Python 3   ||   sliding window   ||   T/S: 99% / 57%
# Source: https://leetcode.com/problems/find-the-peaks/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2951_FindThePeaks_Approach1:
    def findPeaks(self, mountain: List[int]) -> List[int]:

        res = []
        lft, mid = mountain[:2]

        for i in range(2, len(mountain)):
            if lft < mid > mountain[i]:
                res.append(i - 1)

            lft, mid = mid, mountain[i]

        return res
