# Problem: Search Insert Position
# Approach: 🚀 Best Optimal Solution | O(log n) | Beats 100% | Java | C++ | Python | JavaScript
# Source: https://leetcode.com/problems/search-insert-position/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0035_SearchInsertPosition_Approach2:
    def searchInsert(self, nums, target):

        start = 0
        end = len(nums) - 1
        mid = 0

        while start <= end:

            mid = start + (end - start) // 2

            if nums[mid] == target:
                return mid

            elif nums[mid] < target:
                start = mid + 1

            else:
                end = mid - 1

        return mid + 1 if target > nums[mid] else mid
