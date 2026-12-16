# Problem: Element Appearing More Than 25% In Sorted Array
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/element-appearing-more-than-25-in-sorted-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1287_ElementAppearingMoreThan25InSortedArray_Approach1:
    def findSpecialInteger(self, arr: List[int]) -> int:
        counts = defaultdict(int)
        for num in arr:
            counts[num] += 1

        target = len(arr) / 4
        for key, value in counts.items():
            if value > target:
                return key

        return -1
