# Problem: Removing Minimum and Maximum From Array
# Approach: Easy solution | Just think of 3 ways to delete | Java/C++/Python/Go
# Source: https://leetcode.com/problems/removing-minimum-and-maximum-from-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2091_RemovingMinimumAndMaximumFromArray_Approach2:
    def minimumDeletions(self, nums: List[int]) -> int:
        n = len(nums)
        left = 0
        right = 0

        for i in range(1, n):
            if nums[i] < nums[left]:
                left = i

            if nums[i] > nums[right]:
                right = i

        if left < right:
            left, right = right, left

        ans = n

        for i in range(n + 1):
            extra = 0

            if right >= i:
                extra = n - right
            elif left >= i:
                extra = n - left

            ans = min(ans, i + extra)

        return ans
