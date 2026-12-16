# Problem: Minimum Difference Between Largest and Smallest Value in Three Moves
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/minimum-difference-between-largest-and-smallest-value-in-three-moves/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1509_MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves_Approach2:
    def minDifference(self, nums: List[int]) -> int:
        nums_size = len(nums)
        if nums_size <= 4:
            return 0

        # Find the four smallest elements
        smallest_four = sorted(heapq.nsmallest(4, nums))

        # Find the four largest elements
        largest_four = sorted(heapq.nlargest(4, nums))

        min_diff = float("inf")
        # Four scenarios to compute the minimum difference
        for i in range(4):
            min_diff = min(min_diff, largest_four[i] - smallest_four[i])

        return min_diff
