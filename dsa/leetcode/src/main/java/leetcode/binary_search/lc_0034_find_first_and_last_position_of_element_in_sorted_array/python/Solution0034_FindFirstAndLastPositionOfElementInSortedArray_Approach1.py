# Problem: Find First and Last Position of Element in Sorted Array
# Approach: 【Video】Binary Search Solution
# Source: https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach1:
    def searchRange(self, nums: List[int], target: int) -> List[int]:

        def binary_search(nums, target, is_searching_left):
            left = 0
            right = len(nums) - 1
            idx = -1

            while left <= right:
                mid = (left + right) // 2

                if nums[mid] > target:
                    right = mid - 1
                elif nums[mid] < target:
                    left = mid + 1
                else:
                    idx = mid
                    if is_searching_left:
                        right = mid - 1
                    else:
                        left = mid + 1

            return idx

        left = binary_search(nums, target, True)
        right = binary_search(nums, target, False)

        return [left, right]
