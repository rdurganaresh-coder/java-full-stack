# Problem: Minimum Index of a Valid Split
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/minimum-index-of-a-valid-split/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2780_MinimumIndexOfAValidSplit_Approach2:
    def minimumIndex(self, nums: List[int]) -> int:
        # Find the majority element
        x = nums[0]
        count = 0
        x_count = 0
        n = len(nums)

        for num in nums:
            if num == x:
                count += 1
            else:
                count -= 1
            if count == 0:
                x = num
                count = 1

        # Count frequency of majority element
        for num in nums:
            if num == x:
                x_count += 1

        # Check if valid split is possible
        count = 0
        for index in range(n):
            if nums[index] == x:
                count += 1
            remaining_count = x_count - count
            if count * 2 > index + 1 and remaining_count * 2 > n - index - 1:
                return index

        return -1
