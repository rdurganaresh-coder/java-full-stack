# Problem: Removing Minimum and Maximum From Array
# Approach: ᯓ★ 100% beats | Only 3 Ways! | Simple Approach with Visualization ✈︎
# Source: https://leetcode.com/problems/removing-minimum-and-maximum-from-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2091_RemovingMinimumAndMaximumFromArray_Approach3:
    def minimumDeletions(self, nums):
        n = len(nums)

        minIndex = nums.index(min(nums))
        maxIndex = nums.index(max(nums))

        left = min(minIndex, maxIndex)
        right = max(minIndex, maxIndex)

        # Remove both from the front
        front = right + 1

        # Remove both from the back
        back = n - left

        # Remove one from each side
        frontBack = (left + 1) + (n - right)

        return min(front, back, frontBack)
