# Problem: Find First and Last Position of Element in Sorted Array
# Approach: [Beats 100%🔥] | Binary Search Easiest Solution🚀| C++, Java, Python3, JavaScript  
# Source: https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach2:
    def searchRange(self, nums: List[int], target: int) -> List[int]:
        return [self.binary(nums, target, True), self.binary(nums, target, False)]

    def binary(self, nums, target, findFirst):
        s, e = 0, len(nums) - 1
        ans = -1
        while s <= e:
            mid = (s + e) // 2
            if target > nums[mid]:
                s = mid + 1
            elif target < nums[mid]:
                e = mid - 1
            else:
                ans = mid
                if findFirst:
                    e = mid - 1
                else:
                    s = mid + 1
        return ans
