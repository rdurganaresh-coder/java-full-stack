# Problem: Largest Positive Integer That Exists With Its Negative
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/largest-positive-integer-that-exists-with-its-negative/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach2:
    def findMaxK(self, nums: List[int]) -> int:
        # Sort the input list in ascending order
        nums.sort()

        lo = 0
        hi = len(nums) - 1

        while lo < hi:

            # If the negation of the element at lo is equal to the element at hi
            if -nums[lo] == nums[hi]:
                return nums[hi]

            # If the negation of element at lo is greater than element at hi
            elif -nums[lo] > nums[hi]: 
                lo += 1

            # If the negation of element at lo is smaller than element at hi
            else:
                hi -= 1

        return -1
