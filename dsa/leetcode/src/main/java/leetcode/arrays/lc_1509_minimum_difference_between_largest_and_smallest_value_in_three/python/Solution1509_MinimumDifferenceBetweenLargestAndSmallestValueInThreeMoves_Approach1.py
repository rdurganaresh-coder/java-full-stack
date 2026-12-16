# Problem: Minimum Difference Between Largest and Smallest Value in Three Moves
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-difference-between-largest-and-smallest-value-in-three-moves/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach1:
    def minDifference(self, nums: List[int]) -> int:
        nums_size = len(nums)

        # If the array has 4 or fewer elements, return 0
        if nums_size <= 4:
            return 0

        nums.sort()

        min_diff = float("inf")

        # Four scenarios to compute the minimum difference
        for left in range(4):
            right = nums_size - 4 + left
            min_diff = min(min_diff, nums[right] - nums[left])

        return min_diff
