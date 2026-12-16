# Problem: Minimum Operations to Make Binary Array Elements Equal to One I
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/minimum-operations-to-make-binary-array-elements-equal-to-one-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3191_MinimumOperationsToMakeBinaryArrayElementsEqualToOneI_Approach3:
    def minOperations(self, nums):
        n = len(nums)
        count = 0
        for i in range(n - 2):
            if nums[i] == 0:
                nums[i] = 1
                nums[i + 1] = 1 if nums[i + 1] == 0 else 0
                nums[i + 2] = 1 if nums[i + 2] == 0 else 0
                count += 1

        if nums[n - 2] == 0 or nums[n - 1] == 0:
            return -1
        return count
