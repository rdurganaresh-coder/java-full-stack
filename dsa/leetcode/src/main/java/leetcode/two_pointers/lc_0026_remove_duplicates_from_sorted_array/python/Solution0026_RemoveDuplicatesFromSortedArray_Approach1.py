# Problem: Remove Duplicates from Sorted Array
# Approach: 【Video】Use two pointers + Coding Exercise
# Source: https://leetcode.com/problems/remove-duplicates-from-sorted-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0026_RemoveDuplicatesFromSortedArray_Approach1:
    def removeDuplicates(self, nums: List[int]) -> int:
        i = 1

        for j in range(1, len(nums)):
            if nums[j] != nums[i - 1]:
                nums[i] = nums[j]
                i += 1

        return i
