# Problem: Peak Index in a Mountain Array
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/peak-index-in-a-mountain-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0852_PeakIndexInAMountainArray_Approach2:
    def peakIndexInMountainArray(self, arr: List[int]) -> int:
        l = 0
        r = len(arr) - 1
        while l < r:
            mid = (l + r) // 2
            if arr[mid] < arr[mid + 1]:
                l = mid + 1
            else:
                r = mid
        return l
