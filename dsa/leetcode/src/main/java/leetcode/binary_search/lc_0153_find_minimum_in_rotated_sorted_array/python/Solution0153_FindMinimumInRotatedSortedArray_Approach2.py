# Problem: Find Minimum in Rotated Sorted Array
# Approach: beats 100% | Binary Search on Rotated Sorted Array | video solution available
# Source: https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0153_FindMinimumInRotatedSortedArray_Approach2:
    def findMin(self, nums: List[int]) -> int:
        l = 0
        r = len(nums) - 1

        while l < r:

            mid = (l + r) // 2

            if nums[mid] < nums[r]:
                r = mid
            else:
                l = mid + 1

        return nums[l]
