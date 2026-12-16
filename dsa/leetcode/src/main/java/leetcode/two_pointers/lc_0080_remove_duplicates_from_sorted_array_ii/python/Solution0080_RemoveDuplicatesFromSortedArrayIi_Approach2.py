# Problem: Remove Duplicates from Sorted Array II
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0080_RemoveDuplicatesFromSortedArrayIi_Approach2:
    def removeDuplicates(self, nums: List[int]) -> int:
        l, r = 0, 0

        while r < len(nums):
            count = 1
            while r + 1 < len(nums) and nums[r] == nums[r + 1]:
                r += 1
                count += 1
            
            for i in range(min(2, count)):
                nums[l] = nums[r]
                l += 1
            r += 1
        return l
