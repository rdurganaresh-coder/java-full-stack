# Problem: Element Appearing More Than 25% In Sorted Array
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/element-appearing-more-than-25-in-sorted-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1287_ElementAppearingMoreThan25InSortedArray_Approach3:
    def findSpecialInteger(self, arr: List[int]) -> int:
        size = len(arr) // 4
        for i in range(len(arr) - size):
            if arr[i] == arr[i + size]:
                return arr[i]

        return -1
