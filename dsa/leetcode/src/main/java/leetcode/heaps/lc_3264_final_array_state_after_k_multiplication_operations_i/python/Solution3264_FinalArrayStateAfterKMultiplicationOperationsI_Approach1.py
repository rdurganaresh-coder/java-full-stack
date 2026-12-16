# Problem: Final Array State After K Multiplication Operations I
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/final-array-state-after-k-multiplication-operations-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach1:
    def getFinalState(self, nums: List[int], k: int, multiplier: int):
        n = len(nums)

        for _ in range(k):
            # Find the index of the smallest element in the array
            min_index = 0
            for i in range(n):
                if nums[i] < nums[min_index]:
                    min_index = i

            # Multiply the smallest element by the multiplier
            nums[min_index] *= multiplier

        return nums
