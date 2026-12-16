# Problem: Minimum Right Shifts to Sort the Array
# Approach: Python 3 || 6 lines,  slice once & check   ||   T/S: 99% / 99%
# Source: https://leetcode.com/problems/minimum-right-shifts-to-sort-the-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2855_MinimumRightShiftsToSortTheArray:
    def minimumRightShifts(self, nums: List[int]) -> int:

        n = len(nums)

        for i in range(1, n):
            if nums[i] < nums[i-1]:

                    nums = nums[i:]+nums[:i]
                    return n-i if nums == sorted(nums) else -1

        return 0
