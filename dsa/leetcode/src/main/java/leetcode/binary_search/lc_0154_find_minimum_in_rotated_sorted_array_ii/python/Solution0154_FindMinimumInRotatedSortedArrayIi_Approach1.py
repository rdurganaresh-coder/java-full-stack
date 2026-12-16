# Problem: Find Minimum in Rotated Sorted Array II
# Approach: beats 100% | Binary Search on Rotated Sorted Array with Duplicates | video solution available
# Source: https://leetcode.com/problems/find-minimum-in-rotated-sorted-array-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0154_FindMinimumInRotatedSortedArrayIi_Approach1:
    def findMin(self, nums: List[int]) -> int:
        l = 0
        r = len(nums) - 1

        while l < r:
            mid = (l + r) // 2

            if nums[mid] < nums[r]:
                r = mid
            elif nums[mid] > nums[r]:
                l = mid + 1
            # duplicates
            else:
                r -= 1

        return nums[l]
