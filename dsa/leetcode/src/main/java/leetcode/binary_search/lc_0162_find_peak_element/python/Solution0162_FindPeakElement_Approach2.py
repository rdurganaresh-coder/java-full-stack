# Problem: Find Peak Element
# Approach: Best Solution for Arrays 🚀 in C++, Python and Java || 100% working
# Source: https://leetcode.com/problems/find-peak-element/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0162_FindPeakElement_Approach2:
    def findPeakElement(self, nums: List[int]) -> int:
        l, r = 0, len(nums) - 1
        while l < r:
            mid = (l + r) // 2
            if nums[mid] > nums[mid + 1]:
                r = mid
            else:
                l = mid + 1
        return l
