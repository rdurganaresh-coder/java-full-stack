# Problem: Minimum Operations to Make Binary Array Elements Equal to One I
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/minimum-operations-to-make-binary-array-elements-equal-to-one-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach2:
    def minOperations(self, nums: List[int]) -> int:
        count = 0
        for i in range(2, len(nums)):

            # only looking forward to the last element
            if nums[i - 2] == 0:
                count += 1
                # flip i-2 and i-1 and i
                nums[i - 2] = nums[i - 2] ^ 1
                nums[i - 1] = nums[i - 1] ^ 1
                nums[i] = nums[i] ^ 1

        if sum(nums) == len(nums):
            return count
        return -1
