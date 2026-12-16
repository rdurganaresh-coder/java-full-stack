# Problem: Peak Index in a Mountain Array
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/peak-index-in-a-mountain-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0852_PeakIndexInAMountainArray_Approach1:
    def peakIndexInMountainArray(self, arr: List[int]) -> int:
        i = 0
        while arr[i] < arr[i + 1]:
            i += 1
        return i
