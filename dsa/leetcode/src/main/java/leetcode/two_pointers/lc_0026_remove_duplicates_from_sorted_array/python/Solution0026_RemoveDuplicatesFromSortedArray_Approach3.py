# Problem: Remove Duplicates from Sorted Array
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/remove-duplicates-from-sorted-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0026_RemoveDuplicatesFromSortedArray_Approach3:
    def removeDuplicates(self, nums: List[int]) -> int:
        L = 1
        
        for R in range(1, len(nums)):
            if nums[R] != nums[R - 1]:
                nums[L] = nums[R]
                L += 1
        return L
