# Problem: Check if All the Integers in a Range Are Covered
# Approach: 100% Easy code
# Source: https://leetcode.com/problems/check-if-all-the-integers-in-a-range-are-covered/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1893_CheckIfAllTheIntegersInARangeAreCovered_Approach2:
    def isCovered(self, ranges: List[List[int]], left: int, right: int) -> bool:
        for x in range(left, right + 1):
            for start, end in ranges:
                if start <= x <= end:
                    break
            else:
                return False

        return True
