# Problem: Minimum Operations to Make Binary Array Elements Equal to One II
# Approach: greedy
# Source: https://leetcode.com/problems/minimum-operations-to-make-binary-array-elements-equal-to-one-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3192_MinimumOperationsToMakeBinaryArrayElementsEqualToOneIi:
    def minOperations(self, nums: List[int]) -> int:
        n = len(nums)
        i = 0
        flips = 0

        while i < n:
            nums[i] = 1 - nums[i] if flips % 2 == 1 else nums[i]

            if nums[i] == 0:
                flips += 1

            i += 1

        return flips
