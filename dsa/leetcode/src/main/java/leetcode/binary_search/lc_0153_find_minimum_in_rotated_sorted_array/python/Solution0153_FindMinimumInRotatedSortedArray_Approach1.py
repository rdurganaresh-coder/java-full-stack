# Problem: Find Minimum in Rotated Sorted Array
# Approach: 【Video】Using part of input array to compare numbers.
# Source: https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0153_FindMinimumInRotatedSortedArray_Approach1:
    def findMin(self, nums: List[int]) -> int:

        left = 0
        right = len(nums) - 1

        while left < right:
            mid = (left + right) // 2

            if nums[mid] <= nums[right]:
                right = mid
            else:
                left = mid + 1

        return nums[left]
