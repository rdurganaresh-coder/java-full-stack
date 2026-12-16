# Problem: Check if All the Integers in a Range Are Covered
# Approach: Beats 100% 🚀 | O(51) prefix‑sum sweep (diff array)
# Source: https://leetcode.com/problems/check-if-all-the-integers-in-a-range-are-covered/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1893_CheckIfAllTheIntegersInARangeAreCovered_Approach1:
    def isCovered(self, ranges: List[List[int]], left: int, right: int) -> bool:
        diff = [0] * 52                         # 1..50 domain
        for l, r in ranges:
            diff[l] += 1
            diff[r + 1] -= 1
        cover = 0
        for x in range(1, 51):
            cover += diff[x]
            if left <= x <= right and cover == 0:
                return False
            if x == right:
                return True
        return True
