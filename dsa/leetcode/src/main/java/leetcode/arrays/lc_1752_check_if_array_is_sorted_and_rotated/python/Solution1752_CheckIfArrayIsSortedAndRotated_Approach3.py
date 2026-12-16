# Problem: Check if Array Is Sorted and Rotated
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/check-if-array-is-sorted-and-rotated/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1752_CheckIfArrayIsSortedAndRotated_Approach3:
    def check(self, nums: List[int]) -> bool:
        n = len(nums)
        if n <= 1:
            return True

        inversion_count = 0

        # For every pair, count the number of inversions.
        for index in range(1, n):
            if nums[index] < nums[index - 1]:
                inversion_count += 1
                if inversion_count > 1:
                    return False

        # Also check between the last and the first element due to rotation
        if nums[0] < nums[n - 1]:
            inversion_count += 1

        return inversion_count <= 1
