# Problem: Move Zeroes
# Approach: 【Video】Two Pointer Solution
# Source: https://leetcode.com/problems/move-zeroes/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0283_MoveZeroes_Approach1:
    def moveZeroes(self, nums: List[int]) -> None:
        left = 0

        for right in range(len(nums)):
            if nums[right] != 0:
                nums[right], nums[left] = nums[left], nums[right]
                left += 1

        return nums
